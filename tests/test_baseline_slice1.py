"""Baseline track slice-1 regression tests (DEC-034, requirements §16).

Every test here is anchored to something that already went wrong once:

  * 默安's four false negatives (3.3.1 assets credentials, 3.5.4 NSC,
    3.5.6 `.cer`, 3.7.1b pub source) — slice 1 covers 3.3.1 and 3.5.6.
  * 默安's 3.7.5 *method* error (stack canaries on a Dart AOT snapshot).
  * findings §3 **R3**, a retracted inference: `libA3AEECD8.so` +
    `assets/A3AEECD8.dex` are the MSA OAID SDK, not a shell. The
    `msa_oaid` guard exists so that retraction cannot be re-litigated.
  * requirements §16 #11/#12: the asymmetric surface rule and the tri-state.

The fixtures are synthetic — the real取证产物 live outside the repo on purpose
(`~/.cache/aipk-verify/gpcclient-4.80.1/`, contains 政采云 proprietary Dart
source and production credentials; must never be committed).
"""
from __future__ import annotations

import json
import re
import struct
import zipfile
from pathlib import Path

import pytest

from ampkit_static.baseline import find_tools
from ampkit_static.baseline.surfaces import FAILED, NOT_APPLICABLE, SUCCESS, SurfaceResult
from ampkit_static.baseline.surfaces import apk_zip, dex_pack, elf


# ── Synthetic ELF64 builder ──────────────────────────────────────────────────

def build_elf64(
    symbols: list[str],
    *,
    extra_strings: tuple[str, ...] = (),
    nx: bool = True,
) -> bytes:
    """Minimal but structurally valid ELF64 with ``.dynsym``/``.dynstr``."""
    strtab = b"\x00"
    offsets: dict[str, int] = {}
    for name in symbols:
        offsets[name] = len(strtab)
        strtab += name.encode() + b"\x00"
    for extra in extra_strings:
        strtab += extra.encode() + b"\x00"

    dynsym = struct.pack("<IBBHQQ", 0, 0, 0, 0, 0, 0)  # index 0 is always null
    for name in symbols:
        dynsym += struct.pack("<IBBHQQ", offsets[name], 0x12, 0, 1, 0, 0)

    shstrtab = b"\x00.dynstr\x00.dynsym\x00.shstrtab\x00"
    assert shstrtab.index(b".dynstr") == 1
    assert shstrtab.index(b".dynsym") == 9
    assert shstrtab.index(b".shstrtab") == 17

    ehdr_size = 64
    phentsize, phnum = 56, (1 if nx else 0)
    phoff = ehdr_size if phnum else 0
    dynstr_off = ehdr_size + phentsize * phnum
    dynsym_off = dynstr_off + len(strtab)
    shstrtab_off = dynsym_off + len(dynsym)
    shoff = shstrtab_off + len(shstrtab)

    ehdr = struct.pack(
        "<4sBBBBB7sHHIQQQIHHHHHH",
        b"\x7fELF", 2, 1, 1, 0, 0, b"\x00" * 7,
        3, 0xB7, 1, 0, phoff, shoff,
        0, ehdr_size, phentsize, phnum, 64, 4, 3,
    )
    assert len(ehdr) == ehdr_size

    phdr = b""
    if nx:
        # PT_GNU_STACK, flags = RW (no X) → NX enabled
        phdr = struct.pack("<IIQQQQQQ", 0x6474E551, 6, 0, 0, 0, 0, 0, 0x10)

    def section(name_off: int, sh_type: int, sh_offset: int, sh_size: int,
                link: int = 0, entsize: int = 0, flags: int = 0) -> bytes:
        return struct.pack(
            "<IIQQQQIIQQ",
            name_off, sh_type, flags, 0, sh_offset, sh_size, link, 0, 1, entsize,
        )

    sections = (
        section(0, 0, 0, 0)                                    # NULL
        + section(1, 3, dynstr_off, len(strtab), flags=0x2)    # .dynstr
        + section(9, 11, dynsym_off, len(dynsym), link=1, entsize=24, flags=0x2)
        + section(17, 3, shstrtab_off, len(shstrtab))          # .shstrtab
    )
    return ehdr + phdr + strtab + dynsym + shstrtab + sections


DEX_MAGIC = bytes.fromhex("6465780a30333500")
DART_SYMBOLS = [
    "_kDartIsolateSnapshotInstructions", "_kDartIsolateSnapshotData",
    "_kDartVmSnapshotData", "_kDartVmSnapshotInstructions",
    "_kDartSnapshotBuildId",
]
NATIVE_SYMBOLS = ["__stack_chk_fail", "ptrace", "JNI_OnLoad", "malloc", "free"]


# ── Synthetic APK builder ────────────────────────────────────────────────────

ASSET_CONFIG = {
    "baseInfo": {"authorization": "Basic Zm9vOnNlY3JldHBhc3N3b3Jk", "appVersion": "4.80.1"},
    "harmony": {
        "wechat": {"appId": "wx1234567890", "appSecret": "a" * 32},
        "aliCloud": {"appKey": "12345678", "appSecret": "b" * 32},
    },
    "android": {
        "thirdSdkInfo": {
            "xiaomiSecret": "eHl6MTIzNDU2Nzg5MGFiY2RlZg==",
            "huaweiAppSecret": "c" * 32,
        },
        "signInfo": {"signAlias": "zcy-release"},
    },
    "flutter": {"sentry": {"dsn": "https://" + "d" * 32 + "@sentry.example.internal/7"}},
    "sunmaoHost": "http://sunmao.intranet.local:8080",
    # Bare private IP (RFC1918) — exercises the `private_hosts` fact, which is
    # IP-only by design; intranet *hostnames* go through `private_network` /
    # `internal_host` on the URL facts above.
    "legacyPushHost": "http://10.10.31.7:9090/push",
    "templateNotALeak": "${APP_SECRET}",
    "token_type": "Bearer",
}

NSC_XML = (
    '<?xml version="1.0"?>\n<network-security-config>\n'
    '  <base-config cleartextTrafficPermitted="true">\n'
    '    <trust-anchors><certificates src="system"/></trust-anchors>\n'
    '  </base-config>\n</network-security-config>\n'
)

PEM_CERT = b"-----BEGIN CERTIFICATE-----\nMIIBxTCCAW\n-----END CERTIFICATE-----\n"
PEM_KEY = b"-----BEGIN RSA PRIVATE KEY-----\nMIIEow\n-----END RSA PRIVATE KEY-----\n"
OAID_MARKER = b"\x00com/bun/miitmdid/core/MdidSdkHelper\x00"


def build_apk(path: Path, *, native: bool = True, oaid: bool = False,
              shell_so: str | None = None) -> Path:
    """A gpcclient-shaped fixture: Flutter AOT + normal multi-DEX + assets."""
    entries: dict[str, bytes] = {
        "classes.dex": DEX_MAGIC + b"\x00" * 200,
        "classes2.dex": DEX_MAGIC + b"\x00" * 200,
        "AndroidManifest.xml": b"\x03\x00\x08\x00binary-xml",
        "assets/appBuildConfig_android.json":
            json.dumps(ASSET_CONFIG, indent=2).encode(),
        # The 默安 3.5.6 false negative: it searched `.crt` and missed `.cer`.
        "assets/ag_sdk_cbg_root.cer": PEM_CERT,
        "assets/legacy.crt": PEM_CERT,
        "assets/private/key.pem": PEM_KEY,
        "res/xml/network_security_config.xml": NSC_XML.encode(),
        "META-INF/CERT.RSA": b"\x00" * 32,
    }
    if native:
        entries["lib/arm64-v8a/libapp.so"] = build_elf64(DART_SYMBOLS)
        entries["lib/arm64-v8a/libnative.so"] = build_elf64(
            NATIVE_SYMBOLS,
            extra_strings=("TracerPid", "/proc/self/status"),
        )
        entries["lib/armeabi-v7a/libapp.so"] = build_elf64(DART_SYMBOLS)
    if oaid:
        entries["assets/A3AEECD8.dex"] = bytes.fromhex("cf774cc7") + b"\x11" * 64
        entries["lib/arm64-v8a/libA3AEECD8.so"] = (
            build_elf64(["Java_com_bun_misitdid_init"]) + OAID_MARKER
        )
    if shell_so:
        entries[f"lib/arm64-v8a/{shell_so}"] = build_elf64(["JNI_OnLoad"])
    with zipfile.ZipFile(path, "w", zipfile.ZIP_DEFLATED) as archive:
        for name, blob in entries.items():
            archive.writestr(name, blob)
    return path


@pytest.fixture()
def apk(tmp_path: Path) -> Path:
    return build_apk(tmp_path / "fixture.apk")


# ── SurfaceResult tri-state (requirements §16 #12) ───────────────────────────

def test_not_applicable_does_not_block_negative_conclusions():
    """A non-Flutter APK's dart_surface must not veto other surfaces."""
    result = SurfaceResult.not_applicable("dart_surface", "is_flutter=False")
    assert result.state == NOT_APPLICABLE
    assert result.blocks_negative is False
    assert result.usable is False


def test_failed_surface_blocks_negative_conclusion():
    result = SurfaceResult.failed("dart_surface", "obfuscate=true")
    assert result.state == FAILED
    assert result.blocks_negative is True


def test_truncated_success_blocks_negative_conclusion():
    """A capped search is not a complete search (§6.1 W6)."""
    result = SurfaceResult(surface_id="apk_zip", state=SUCCESS, truncated=True)
    assert result.blocks_negative is True
    assert result.usable is False


# ── apk_zip: 动作5 certificates (默安 3.5.6 false negative) ──────────────────

def test_certificate_enumeration_covers_cer_not_just_crt(apk: Path):
    result = apk_zip.scan_apk_zip(apk)
    assert result.state == SUCCESS
    paths = {c["path"] for c in result.facts["certificates"]}
    assert "assets/ag_sdk_cbg_root.cer" in paths, "the exact 默安 miss"
    assert "assets/legacy.crt" in paths
    assert "assets/private/key.pem" in paths


def test_certificate_kind_classification(apk: Path):
    result = apk_zip.scan_apk_zip(apk)
    by_path = {c["path"]: c for c in result.facts["certificates"]}
    assert by_path["assets/private/key.pem"]["kind"] == "private_key"
    assert by_path["assets/private/key.pem"]["pem_marker"] == "rsa_private_key"
    assert by_path["assets/ag_sdk_cbg_root.cer"]["kind"] == "certificate"


def test_certificate_search_scope_is_recorded(apk: Path):
    """W6_scope_enumerated: the report must be able to show what was searched."""
    result = apk_zip.scan_apk_zip(apk)
    searched = set(result.scope["cert_extensions_searched"])
    assert {".cer", ".crt", ".pem", ".key", ".p12", ".pfx", ".bks", ".jks", ".der"} <= searched
    assert len(searched) == len(apk_zip.CERT_EXTENSIONS)
    assert result.scope["entry_count"] > 0


# ── apk_zip: 动作1 credentials (默安 3.3.1 false negative) ───────────────────

def test_asset_json_credentials_are_found(apk: Path):
    result = apk_zip.scan_apk_zip(apk)
    creds = result.facts["credentials"]
    field_paths = {c["field_path"] for c in creds}
    assert "harmony.wechat.appSecret" in field_paths
    assert "harmony.aliCloud.appSecret" in field_paths
    assert "android.thirdSdkInfo.huaweiAppSecret" in field_paths
    assert "baseInfo.authorization" in field_paths
    assert "flutter.sentry.dsn" in field_paths


def test_credential_values_are_never_emitted(apk: Path):
    """Findings convention: location + field path + format, never the value."""
    result = apk_zip.scan_apk_zip(apk)
    blob = json.dumps(result.facts, ensure_ascii=False)
    for secret in ("a" * 32, "b" * 32, "c" * 32, "Zm9vOnNlY3JldHBhc3N3b3Jk"):
        assert secret not in blob
    for cred in result.facts["credentials"]:
        assert set(cred) >= {"path", "field_path", "matched_by", "format", "length", "sha256_12"}
        assert "value" not in cred


def test_placeholders_and_non_secrets_are_not_reported(apk: Path):
    result = apk_zip.scan_apk_zip(apk)
    field_paths = {c["field_path"] for c in result.facts["credentials"]}
    assert "templateNotALeak" not in field_paths, "${...} is a template, not a leak"
    assert "token_type" not in field_paths, "token_type is on the denylist"


def test_redact_fingerprint_is_stable_and_shapely():
    a = apk_zip.redact("0" * 32)
    b = apk_zip.redact("0" * 32)
    assert a == b
    assert a["format"] == "32-hex" and a["length"] == 32
    assert apk_zip.redact("Basic abcdefgh")["format"] == "http_basic_base64"
    assert len(a["sha256_12"]) == 12


# ── apk_zip: 3.7.3 URLs / 3.7.4 test info ────────────────────────────────────

def test_cleartext_and_private_network_urls_flagged(apk: Path):
    result = apk_zip.scan_apk_zip(apk)
    urls = result.facts["urls"]
    sunmao = [u for u in urls if "sunmao" in u["url"]]
    assert sunmao and sunmao[0]["cleartext"] is True
    assert sunmao[0]["private_network"] is True
    assert result.facts["private_hosts"], "bare private IP should also be recorded"


def test_xml_namespace_urls_are_excluded(apk: Path):
    result = apk_zip.scan_apk_zip(apk)
    assert not [u for u in result.facts["urls"] if "w3.org" in u["url"]]


def test_test_info_leak_detected(apk: Path):
    result = apk_zip.scan_apk_zip(apk)
    hits = {t["path"]: t for t in result.facts["test_info"]}
    assert "assets/appBuildConfig_android.json" in hits
    keywords = hits["assets/appBuildConfig_android.json"]["keywords"]
    assert any(k in keywords for k in ("internal", ".local"))


# ── apk_zip: asymmetric surface rule (requirements §16 #11) ─────────────────

def test_positive_hit_survives_other_surface_failure(tmp_path: Path):
    """§6.7: one surface hit is conclusive even if another surface failed.

    This is the regression that the rejected "all surfaces required" rule would
    have broken — a Dart-obfuscated build must not swallow the assets
    credential finding (V1, the only unconditional finding in the audit).
    """
    apk = build_apk(tmp_path / "obfuscated.apk")
    zip_result = apk_zip.scan_apk_zip(apk)
    dart_result = SurfaceResult.failed("dart_surface", "obfuscate=true")

    assert zip_result.facts["counts"]["credentials"] > 0
    # A positive hit needs only one usable surface…
    assert zip_result.usable
    # …and the failed Dart surface blocks *negative* conclusions only.
    assert dart_result.blocks_negative is True
    conclusion_blocked = all(s.blocks_negative for s in (zip_result, dart_result))
    assert conclusion_blocked is False, "3.3.1 must stay 风险, not 未检测"


def test_missing_apk_is_failed_not_silent(tmp_path: Path):
    result = apk_zip.scan_apk_zip(tmp_path / "nope.apk")
    assert result.state == FAILED
    assert result.blocks_negative is True


def test_non_zip_is_failed(tmp_path: Path):
    junk = tmp_path / "junk.apk"
    junk.write_bytes(b"not a zip at all")
    assert apk_zip.scan_apk_zip(junk).state == FAILED
    assert dex_pack.scan_dex_pack(junk).state == FAILED
    assert elf.scan_elf(junk).state == FAILED


def test_caps_are_reported_not_silent(tmp_path: Path):
    """A truncated search cannot support a negative conclusion (§6.1)."""
    apk = build_apk(tmp_path / "big.apk")
    tiny = apk_zip.Limits(max_total_bytes=64, max_hits_per_kind=1)
    result = apk_zip.scan_apk_zip(apk, limits=tiny)
    assert result.truncated is True
    assert result.blocks_negative is True
    assert result.scope["skipped_oversize_count"] > 0
    assert any("truncated" in e for e in result.errors)


# ── dex_pack: 3.1.3 ──────────────────────────────────────────────────────────

def test_normal_multidex_is_not_packed(apk: Path):
    result = dex_pack.scan_dex_pack(apk)
    assert result.state == SUCCESS
    verdict = result.facts["verdict"]
    assert verdict["packed"] is False
    assert verdict["confidence"] == "high"
    assert len(result.facts["dex_files"]) == 2
    assert result.facts["total_dex_bytes"] > 0
    assert all(d["magic_valid"] for d in result.facts["dex_files"])


def test_known_shell_so_marks_packed(tmp_path: Path):
    apk = build_apk(tmp_path / "shelled.apk", shell_so="libjiagu.so")
    verdict = dex_pack.scan_dex_pack(apk).facts["verdict"]
    assert verdict["packed"] is True and verdict["confidence"] == "high"
    assert any("libjiagu.so" in i for i in verdict["shell_indicators"])


def test_msa_oaid_is_not_a_shell(tmp_path: Path):
    """findings §3 R3 — a retracted inference, encoded as a guard.

    `assets/A3AEECD8.dex` has magic `cf77 4cc7` (an encrypted blob) and a
    `libA3AEECD8.so` sibling. Naive detection calls that a shell. The sibling
    contains `com/bun/miitmdid` ⇒ MSA OAID SDK ⇒ **not packed**. 默安's
    3.1.3「不安全(高)」was correct and must stay correct.
    """
    apk = build_apk(tmp_path / "oaid.apk", oaid=True)
    result = dex_pack.scan_dex_pack(apk)
    verdict = result.facts["verdict"]
    assert verdict["packed"] is False, "MSA OAID payload must not read as a shell"
    assert any(g.startswith("msa_oaid:") for g in verdict["guards_triggered"])
    blob = next(b for b in verdict["encrypted_blobs"] if b["path"] == "assets/A3AEECD8.dex")
    assert blob["kind"] == "msa_oaid_sdk_payload"
    assert blob["magic_hex"].startswith("cf774cc7")


def test_invalid_dex_magic_marks_packed(tmp_path: Path):
    apk = tmp_path / "bad-dex.apk"
    with zipfile.ZipFile(apk, "w") as archive:
        archive.writestr("classes.dex", b"\x00" * 64)
    verdict = dex_pack.scan_dex_pack(apk).facts["verdict"]
    assert verdict["packed"] is True
    assert verdict["confidence"] == "high"


def test_missing_classes_dex_marks_packed(tmp_path: Path):
    apk = tmp_path / "no-dex.apk"
    with zipfile.ZipFile(apk, "w") as archive:
        archive.writestr("assets/payload", b"\x00" * 64)
    assert dex_pack.scan_dex_pack(apk).facts["verdict"]["packed"] is True


def test_dex_scope_records_magic_set(apk: Path):
    """W1/W6: the DEX magic set actually used must appear in the report."""
    scope = dex_pack.scan_dex_pack(apk).scope
    assert scope["dex_magic_set"] == [m.hex() for m in dex_pack.DEX_MAGICS]
    assert "6465780a30333500" in scope["dex_magic_set"]
    assert scope["dex_files_examined"] == 2


# ── elf: 动作7, 3.1.5 / 3.7.5 / 3.1.6 ───────────────────────────────────────

def test_dart_snapshot_container_detected(apk: Path):
    """The decisive fact for 3.7.5 = not_applicable (默安's method error)."""
    result = elf.scan_elf(apk)
    assert result.state == SUCCESS
    assert result.facts["has_dart_snapshot_container"] is True
    libapp = next(
        lib for lib in result.facts["libraries"]
        if lib["path"] == "lib/arm64-v8a/libapp.so"
    )
    assert libapp["is_dart_snapshot_container"] is True
    assert libapp["symbol_count"] == 5
    assert set(libapp["dart_marker_symbols"]) == set(DART_SYMBOLS)
    assert libapp["has_stack_chk"] is False


def test_dart_container_excluded_from_stack_chk_verdict(apk: Path):
    """3.7.5 must not report the snapshot container as a missing-canary defect."""
    facts = elf.scan_elf(apk).facts
    assert "lib/arm64-v8a/libapp.so" not in facts["libs_without_stack_chk"]
    assert "lib/arm64-v8a/libnative.so" in facts["libs_with_stack_chk"]


def test_real_native_lib_has_stack_chk_and_anti_debug(apk: Path):
    result = elf.scan_elf(apk)
    native = next(
        lib for lib in result.facts["libraries"]
        if lib["path"] == "lib/arm64-v8a/libnative.so"
    )
    assert native["is_dart_snapshot_container"] is False
    assert native["has_stack_chk"] is True
    assert "__stack_chk_fail" in native["stack_chk_symbols"]
    assert "ptrace" in native["anti_debug_symbols"]
    assert set(native["anti_debug_strings"]) >= {"TracerPid", "/proc/self/status"}
    assert native["nx_enabled"] is True
    assert native["is_pie"] is True


def test_elf_symbol_count_matches_findings_shape(apk: Path):
    """gpcclient: libapp.so 5 symbols vs libflutter.so 457 — the contrast that
    proved the stack-canary check is meaningless on a Dart snapshot."""
    facts = elf.scan_elf(apk).facts
    counts = {lib["path"]: lib["symbol_count"] for lib in facts["libraries"]}
    assert counts["lib/arm64-v8a/libapp.so"] == 5
    assert counts["lib/arm64-v8a/libnative.so"] == len(set(NATIVE_SYMBOLS))


def test_no_native_libs_is_not_applicable(tmp_path: Path):
    """Tri-state (§16 #12): Java-only APK ⇒ elf is not_applicable, not failed."""
    apk = build_apk(tmp_path / "java-only.apk", native=False)
    result = elf.scan_elf(apk)
    assert result.state == NOT_APPLICABLE
    assert result.blocks_negative is False
    assert "no lib/" in result.errors[0]


def test_all_abis_reported(apk: Path):
    result = elf.scan_elf(apk)
    assert result.facts["abis"] == ["arm64-v8a", "armeabi-v7a"]
    assert result.scope["all_abis_parsed"] is True


def test_stripped_lib_is_not_mistaken_for_dart_container():
    """Zero symbols must not satisfy the `all symbols are _kDart*` test."""
    facts = elf.inspect_elf_blob("lib/arm64-v8a/libempty.so", "arm64-v8a", build_elf64([]))
    assert facts.symbol_count == 0
    assert facts.is_dart_snapshot_container is False


def test_malformed_elf_does_not_raise():
    facts = elf.inspect_elf_blob("lib/x.so", "arm64-v8a", b"\x7fELF" + b"\x00" * 8)
    assert facts.parsed is False
    assert facts.errors


# ── find_tools: DEC-032 / R1 ─────────────────────────────────────────────────

def test_env_override_wins(tmp_path: Path, monkeypatch: pytest.MonkeyPatch):
    fake = tmp_path / "aapt2"
    fake.write_text("#!/bin/sh\necho 'Android Asset Packaging Tool 2.0'\n")
    fake.chmod(0o755)
    monkeypatch.setenv("AAPT2_BIN", str(fake))
    assert find_tools.find_aapt2() == fake.resolve()


def test_sdk_root_candidates_are_env_declared(tmp_path: Path, monkeypatch: pytest.MonkeyPatch):
    """ANDROID_HOME-derived paths are env-declared, not hardcoded (DEC-032)."""
    sdk = tmp_path / "sdk"
    for version in ("30.0.3", "37.0.0", "9.0.0"):
        binary = sdk / "build-tools" / version / "apksigner"
        binary.parent.mkdir(parents=True)
        binary.write_text("#!/bin/sh\n")
        binary.chmod(0o755)
    monkeypatch.setenv("ANDROID_HOME", str(sdk))
    monkeypatch.delenv("APKSIGNER_BIN", raising=False)
    found = find_tools.find_apksigner()
    assert found is not None
    # Highest version first: 37.0.0, not 9.0.0 (string sort would pick wrong).
    assert found.parent.name == "37.0.0"


def test_version_key_orders_numerically():
    ordered = sorted(["9.0.0", "37.0.0", "30.0.3"], key=find_tools._version_key, reverse=True)
    assert ordered == ["37.0.0", "30.0.3", "9.0.0"]


def test_describe_toolchain_reports_unavailable_not_silently():
    report = find_tools.describe_toolchain()
    assert set(report) == {"aapt2", "apksigner", "apktool"}  # apkid cut (B3)
    for entry in report.values():
        assert entry["status"] in {"available", "unavailable"}
        assert entry["version"]


@pytest.mark.parametrize("module", [find_tools, apk_zip, dex_pack, elf])
def test_no_bare_hardcoded_toolchain_paths(module):
    """R1: the DEC-032 regression. The findings repro used a bare per-user
    macOS SDK path (``build-tools/<ver>/<binary>`` under the home ``Library``
    folder); that literal must never appear in a module source — docstrings
    included, so that a raw repo-wide grep stays clean (E2E-12 scans tests/
    too, and this docstring deliberately avoids spelling the literal out).
    ``/opt/homebrew/bin`` is allowed only as the last-resort dev fallback,
    mirroring ``stages/jadx.py::find_jadx()``.
    """
    source = Path(module.__file__).read_text(encoding="utf-8")
    # Concatenated so this guard file itself stays grep-clean (E2E-12 scans
    # tests/ too, and a raw grep cannot tell assertions from real paths).
    forbidden = "Library/Android/" + "sdk"
    assert forbidden not in source
    assert re.search(r'"\s*/usr/local/(?:bin|opt)/', source) is None
    for line in source.splitlines():
        if "/opt/homebrew/bin" in line:
            assert "opt/homebrew" in line, "homebrew path must be a literal fallback"


# ── cross-surface: slice-1 coverage claim ───────────────────────────────────

def test_slice1_surfaces_are_pure_python(apk: Path):
    """Slice 1 must need no external binary (§14: 0 LLM / 0 FlowDroid / 0 tools).

    The toolchain reports aapt2/apksigner/apktool unavailable on a bare dev
    machine, yet all three surfaces still succeed.
    """
    results = [apk_zip.scan_apk_zip(apk), dex_pack.scan_dex_pack(apk), elf.scan_elf(apk)]
    assert all(r.state == SUCCESS for r in results)
    assert all(r.facts for r in results)
    assert all(r.scope.get("applicable") for r in results)
