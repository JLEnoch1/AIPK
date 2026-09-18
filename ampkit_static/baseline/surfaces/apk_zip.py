"""`apk_zip` surface — APK entry enumeration, pure Python (no external tools).

Implements two of the eight deterministic actions from
`docs/findings/2026-09-15-gpcclient-4.80.1-verification.md` §5:

  * **动作1** — non-code asset credential enumeration. This is what caught V1:
    10+ plaintext third-party appSecrets in `assets/appBuildConfig_android.json`,
    the only finding in that audit with *no precondition* (解包即得). 默安
    searched Java/smali only and reported 3.3.1 as 安全 — a false negative.
  * **动作5** — certificate extension full-set enumeration. 默安 reported 3.5.6
    as 安全 with the evidence "搜索 crt, 不存在" while
    `assets/ag_sdk_cbg_root.cer` sat in the APK. It searched 1 of 12 extensions.

Also feeds 3.7.3 (URL hardcoding) and 3.7.4 (test information leakage).

Design rules:

  * **Read in memory, never extract to disk.** No temp-dir cleanup, no unsafe
    path traversal, no symlink risk.
  * **Never emit a plaintext credential value.** Findings doc convention: record
    *location + field path + format*, not the value. The remediation is key
    rotation, which does not require the report to hold the secret. `redact()`
    emits a format label, a length and a sha256 prefix (enough to dedup and to
    re-locate, not enough to use).
  * **Never truncate silently.** Every cap that fires sets `truncated=True` and
    is recorded in `scope`, because a truncated search cannot support a negative
    conclusion (§6.7).
"""
from __future__ import annotations

import hashlib
import json
import re
import zipfile
from dataclasses import dataclass
from pathlib import Path, PurePosixPath
from typing import Any, Iterator

from ampkit_static.baseline.surfaces import FAILED, SUCCESS, SurfaceResult

__all__ = ["scan_apk_zip", "redact", "Limits", "CERT_EXTENSIONS"]

SURFACE_ID = "apk_zip"


# ── Caps ────────────────────────────────────────────────────────────────────

@dataclass(frozen=True)
class Limits:
    """Bounds on how much of the APK we are willing to read.

    Any cap that fires is reported via `SurfaceResult.truncated` and `scope`,
    never applied silently.
    """

    max_entry_bytes: int = 5 * 1024 * 1024        # per file
    max_total_bytes: int = 256 * 1024 * 1024      # aggregate decompressed
    max_hits_per_kind: int = 200                  # per finding kind
    max_ratio: int = 400                          # zip-bomb guard
    max_binary_scan_bytes: int = 8 * 1024 * 1024  # .so strings-style scan


DEFAULT_LIMITS = Limits()


# ── 动作5: certificate / key material ────────────────────────────────────────

#: The full set. Searching only ``.crt`` is the 默安 3.5.6 false negative.
CERT_EXTENSIONS: frozenset[str] = frozenset({
    ".cer", ".crt", ".pem", ".key", ".p12", ".pfx",
    ".bks", ".jks", ".der", ".p8", ".csr", ".p7b",
})

_PRIVATE_KEY_EXTS = frozenset({".key", ".p8", ".p12", ".pfx"})
_KEYSTORE_EXTS = frozenset({".bks", ".jks"})

PEM_MARKERS: tuple[tuple[bytes, str], ...] = (
    (b"-----BEGIN PRIVATE KEY-----", "pkcs8_private_key"),
    (b"-----BEGIN RSA PRIVATE KEY-----", "rsa_private_key"),
    (b"-----BEGIN EC PRIVATE KEY-----", "ec_private_key"),
    (b"-----BEGIN ENCRYPTED PRIVATE KEY-----", "encrypted_private_key"),
    (b"-----BEGIN DSA PRIVATE KEY-----", "dsa_private_key"),
    (b"-----BEGIN CERTIFICATE-----", "certificate"),
    (b"-----BEGIN PUBLIC KEY-----", "public_key"),
)


# ── 动作1: credentials ───────────────────────────────────────────────────────

#: Asset/res text formats worth parsing. Non-code files are exactly where 默安
#: did not look.
TEXT_EXTENSIONS: frozenset[str] = frozenset({
    ".json", ".js", ".xml", ".properties", ".yml", ".yaml",
    ".txt", ".conf", ".cfg", ".ini", ".env", ".html", ".csv", ".tsv",
})

CREDENTIAL_FIELD_KEYS: frozenset[str] = frozenset({
    "appsecret", "app_secret", "appkey", "app_key",
    "clientsecret", "client_secret", "client_id", "clientid",
    "apisecret", "api_secret", "apikey", "api_key",
    "accesstoken", "access_token", "refreshtoken", "refresh_token",
    "secretkey", "secret_key", "privatekey", "private_key",
    "password", "passwd", "pwd", "secret", "token",
    "authorization", "credentials", "credential",
    "accesskeyid", "accesskeysecret", "dsn",
    "appsecretkey", "masterkey", "signingkey",
})

#: Substring tokens for **vendor-prefixed** keys. Exact matching alone misses
#: the whole V1 shape — `huaweiAppSecret`, `xiaomiSecret`, `oppoAppSecret`,
#: `vivoAppSecret`, `meizuAppSecret`, `mobDingdingAppSecret`, `mobShareSecret`
#: all have a prefix before the secret-ish token. 默安's 3.3.1 false negative
#: was about *which layer* it searched; this list is about *which key names*
#: we recognise once we are in the right layer. Both are needed.
CREDENTIAL_KEY_TOKENS: tuple[str, ...] = (
    "secret", "password", "passwd", "privatekey", "private_key",
    "appkey", "app_key", "apikey", "api_key", "accesskey", "access_key",
    "credential", "masterkey", "signingkey", "authorization",
)

#: Keys that merely *describe* a secret rather than hold one.
CREDENTIAL_KEY_SUFFIX_DENYLIST: tuple[str, ...] = (
    "type", "url", "uri", "hint", "label", "name", "placeholder",
    "visible", "visibility", "enabled", "length", "policy", "title",
    "description", "prompt", "text", "id", "ids", "path", "endpoint",
    "algorithm", "mode", "version", "count", "flag", "flags",
)

#: Keys that are structural noise, not secrets.
CREDENTIAL_FIELD_DENYLIST: frozenset[str] = frozenset({
    "token_type", "tokentype", "tokenurl", "token_endpoint",
    "password_hint", "passwordhint", "password_visibility",
    "secret_key_id_placeholder",
})

CREDENTIAL_VALUE_PATTERNS: tuple[tuple[str, re.Pattern[str]], ...] = (
    ("aws_access_key_id", re.compile(r"\bAKIA[0-9A-Z]{16}\b")),
    ("aliyun_access_key_id", re.compile(r"\bLTAI[A-Za-z0-9]{12,24}\b")),
    ("github_token", re.compile(r"\bgh[pousr]_[A-Za-z0-9]{36}\b")),
    ("slack_token", re.compile(r"\bxox[baprs]-[A-Za-z0-9-]{10,}\b")),
    ("openai_key", re.compile(r"\bsk-[A-Za-z0-9]{20,}\b")),
    ("google_api_key", re.compile(r"\bAIza[0-9A-Za-z_-]{35}\b")),
    ("google_oauth_token", re.compile(r"\bya29\.[0-9A-Za-z_-]{10,}\b")),
    ("http_basic", re.compile(r"\bBasic\s+[A-Za-z0-9+/=]{8,}")),
    ("http_bearer", re.compile(r"\bBearer\s+[A-Za-z0-9._~+/-]{10,}=*")),
    ("sentry_dsn", re.compile(r"\bhttps?://[0-9a-f]{16,32}@[A-Za-z0-9.-]+/\d+\b")),
    ("jwt", re.compile(r"\beyJ[A-Za-z0-9_-]{8,}\.[A-Za-z0-9_-]{8,}\.[A-Za-z0-9_-]{8,}\b")),
    ("hex64", re.compile(r"\b[0-9a-f]{64}\b")),
    ("hex32", re.compile(r"\b[0-9a-f]{32}\b")),
    ("uuid", re.compile(r"\b[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}\b")),
)

#: Minimum length for a bare value to be worth reporting under a secret-ish key.
_MIN_VALUE_LEN = 8


# ── 3.7.3 URLs / 3.7.4 test info ─────────────────────────────────────────────

URL_RE = re.compile(r"\b(?:https?|wss?|ftp|mqtt)://[^\s\"'<>\\)\]}]{4,300}", re.I)
IP_RE = re.compile(
    r"\b(?:(?:25[0-5]|2[0-4]\d|[01]?\d\d?)\.){3}(?:25[0-5]|2[0-4]\d|[01]?\d\d?)\b"
)

#: XML namespaces, licence URLs and spec hosts are not endpoints.
URL_EXCLUDE_SUBSTRINGS: tuple[str, ...] = (
    "schemas.android.com", "www.w3.org", "apache.org/licenses",
    "ns.adobe.com", "xmlpull.org", "json-schema.org", "purl.org",
    "xml.org", "schemas.microsoft.com", "java.sun.com", "example.com",
    "example.org", "googleapis.com/auth", "opensource.org",
    "creativecommons.org", "gnu.org", "mozilla.org/MPL",
)

_PRIVATE_IP_RE = re.compile(
    r"\b(?:10\.\d{1,3}\.\d{1,3}\.\d{1,3}"
    r"|192\.168\.\d{1,3}\.\d{1,3}"
    r"|172\.(?:1[6-9]|2\d|3[01])\.\d{1,3}\.\d{1,3}"
    r"|127\.\d{1,3}\.\d{1,3}\.\d{1,3})\b"
)

TEST_KEYWORDS: tuple[str, ...] = (
    "staging", "sandbox", "preprod", "pre-prod", "mock", "uat",
    "internal", "testkey", "test_key", "testaccount", "test_account",
    "demo_", "_demo", "debug_", "sit_", ".sit", ".uat", ".dev",
    ".test", ".local", ".internal", ".lan",
)

TEST_FILE_HINTS: tuple[str, ...] = (
    "mock_build_data", "mockdata", "testdata", "test_", "_test.",
    "fake", "stub", "sample", "demo", "debug.", ".debug",
)

#: Intranet-style host suffixes (3.7.3 / 3.5.4 corroborating evidence).
INTERNAL_HOST_SUFFIXES: tuple[str, ...] = (
    ".local", ".internal", ".lan", ".intranet", ".corp", ".test",
    ".dev", ".sit", ".uat", ".staging", ".pre", ".localdomain",
)


# ── Redaction ────────────────────────────────────────────────────────────────

def _format_label(value: str) -> str:
    """Describe a secret's *shape* without revealing it."""
    if re.fullmatch(r"[0-9a-f]{64}", value):
        return "64-hex"
    if re.fullmatch(r"[0-9a-f]{32}", value):
        return "32-hex"
    if re.fullmatch(r"[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}", value):
        return "uuid"
    if value.startswith("Basic "):
        return "http_basic_base64"
    if value.startswith("Bearer "):
        return "http_bearer"
    if value.startswith("eyJ"):
        return "jwt"
    if "@" in value and value.startswith(("http://", "https://")):
        return "url_with_embedded_key"
    if re.fullmatch(r"[A-Za-z0-9+/=]+", value) and len(value) % 4 == 0:
        return "base64"
    if re.fullmatch(r"[0-9]+", value):
        return "numeric"
    if re.fullmatch(r"[A-Za-z0-9]+", value):
        return "alphanumeric"
    return "opaque"


def redact(value: str) -> dict[str, Any]:
    """Fingerprint a secret: enough to dedup and re-locate, not enough to use.

    ⚠️ Never put the raw value in a report. The remediation for a leaked
    credential is rotation, which does not require the report to hold it.
    """
    text = value.strip()
    return {
        "format": _format_label(text),
        "length": len(text),
        "sha256_12": hashlib.sha256(text.encode("utf-8", "replace")).hexdigest()[:12],
    }


# ── JSON walking ─────────────────────────────────────────────────────────────

def _walk_json(node: Any, prefix: str) -> Iterator[tuple[str, Any]]:
    """Yield ``(dotted_field_path, leaf_value)`` for every scalar leaf."""
    if isinstance(node, dict):
        for key, value in node.items():
            path = f"{prefix}.{key}" if prefix else str(key)
            yield from _walk_json(value, path)
    elif isinstance(node, list):
        for index, value in enumerate(node):
            yield from _walk_json(value, f"{prefix}[{index}]")
    else:
        if prefix and isinstance(node, (str, int, float)) and not isinstance(node, bool):
            yield prefix, node


def _leaf_key(field_path: str) -> str:
    return re.sub(r"\[\d+\]$", "", field_path.rsplit(".", 1)[-1]).lower()


def match_credential_key(leaf: str) -> str | None:
    """Classify a JSON/text key as secret-bearing.

    Returns ``"exact"``, ``"substring"`` or ``None``. Substring matching is what
    catches vendor-prefixed keys (``huaweiAppSecret``, ``xiaomiSecret``); the
    suffix denylist is what keeps ``token_type`` / ``password_hint`` /
    ``secretName`` out.
    """
    key = leaf.lower().strip("_-")
    if not key or key in CREDENTIAL_FIELD_DENYLIST:
        return None
    if key.endswith(CREDENTIAL_KEY_SUFFIX_DENYLIST):
        return None
    if key in CREDENTIAL_FIELD_KEYS:
        return "exact"
    for token in CREDENTIAL_KEY_TOKENS:
        if token in key:
            return "substring"
    return None


# ── Scanning ─────────────────────────────────────────────────────────────────

def _is_zip_bomb(info: zipfile.ZipInfo, limits: Limits) -> bool:
    if info.compress_size <= 0:
        return info.file_size > limits.max_entry_bytes
    return (info.file_size / max(1, info.compress_size)) > limits.max_ratio


def _read_entry(
    archive: zipfile.ZipFile, info: zipfile.ZipInfo, limits: Limits
) -> tuple[bytes | None, bool]:
    """Return ``(blob, oversized)``. ``blob`` is None when skipped."""
    if _is_zip_bomb(info, limits):
        return None, True
    if info.file_size > limits.max_entry_bytes:
        return None, True
    try:
        with archive.open(info, "r") as handle:
            blob = handle.read(limits.max_entry_bytes + 1)
    except (zipfile.BadZipFile, OSError, RuntimeError) as exc:
        return None, False
    if len(blob) > limits.max_entry_bytes:
        return blob[: limits.max_entry_bytes], True
    return blob, False


def _classify_certificate(path: str, blob: bytes | None) -> dict[str, Any]:
    ext = PurePosixPath(path).suffix.lower()
    kind = "certificate"
    if ext in _PRIVATE_KEY_EXTS:
        kind = "private_key"
    elif ext in _KEYSTORE_EXTS:
        kind = "keystore"
    marker = ""
    if blob:
        for needle, label in PEM_MARKERS:
            if needle in blob[:65536]:
                marker = label
                break
        if marker in {
            "pkcs8_private_key", "rsa_private_key", "ec_private_key",
            "encrypted_private_key", "dsa_private_key",
        }:
            kind = "private_key"
    return {
        "path": path,
        "ext": ext,
        "kind": kind,
        "pem_marker": marker,
        "size": len(blob) if blob else 0,
    }


def _is_internal_host(url: str) -> bool:
    """True for RFC-6762 / intranet-style hostnames.

    gpcclient's V4 corroboration was `.sunmaoHost = http://<intranet host>` — a
    *hostname*, not a private IP. Flagging only private IP ranges would have
    missed it, so 3.7.3/3.5.4 need both signals.
    """
    match = re.match(r"^[a-z][a-z0-9+.-]*://([^/:?#]+)", url, re.I)
    if not match:
        return False
    host = match.group(1).lower()
    if _PRIVATE_IP_RE.match(host):
        return True
    return host.endswith(INTERNAL_HOST_SUFFIXES) or "intranet" in host


def _scan_text(
    path: str, text: str, hits: dict[str, list[dict[str, Any]]], limits: Limits,
    *, skip_credentials: bool = False,
) -> None:
    """One pass over a text asset for credentials, URLs and test info."""
    # ── credentials: key/value pairs in any text format ──
    if not skip_credentials and len(hits["credentials"]) < limits.max_hits_per_kind:
        pair_re = re.compile(
            r"""["']?([A-Za-z_][A-Za-z0-9_.\-]{2,40})["']?\s*[:=]\s*"""
            r"""["']([^"'\n\r]{6,300})["']"""
        )
        for match in pair_re.finditer(text):
            key, value = match.group(1), match.group(2).strip()
            leaf = key.rsplit(".", 1)[-1]
            if match_credential_key(leaf) is None:
                continue
            if len(value) < _MIN_VALUE_LEN:
                continue
            if value.lower() in {"null", "none", "true", "false", "undefined", "", "changeme"}:
                continue
            # A placeholder template (`${APP_SECRET}`) is not a leak.
            if value.startswith("${") or value.startswith("{{"):
                continue
            hits["credentials"].append({
                "path": path,
                "field_path": key,
                "matched_by": "field_key",
                **redact(value),
            })
            if len(hits["credentials"]) >= limits.max_hits_per_kind:
                break

    # ── credentials: value-shaped secrets regardless of key name ──
    if not skip_credentials and len(hits["credentials"]) < limits.max_hits_per_kind:
        for label, pattern in CREDENTIAL_VALUE_PATTERNS:
            for match in pattern.finditer(text):
                value = match.group(0).strip()
                # hex32/hex64/uuid are noisy on their own; only report them
                # when they sit next to a secret-ish key on the same line.
                if label in {"hex32", "hex64", "uuid"}:
                    line_start = text.rfind("\n", 0, match.start()) + 1
                    line_end = text.find("\n", match.end())
                    line = text[line_start:line_end if line_end != -1 else len(text)].lower()
                    if not any(key in line for key in (
                        "secret", "key", "token", "password", "passwd",
                        "credential", "auth", "appid", "app_id",
                    )):
                        continue
                hits["credentials"].append({
                    "path": path,
                    "field_path": "",
                    "matched_by": f"value_pattern:{label}",
                    **redact(value),
                })
                if len(hits["credentials"]) >= limits.max_hits_per_kind:
                    break
            if len(hits["credentials"]) >= limits.max_hits_per_kind:
                break

    # ── 3.7.3 URLs ──
    if len(hits["urls"]) < limits.max_hits_per_kind:
        for match in URL_RE.finditer(text):
            url = match.group(0).rstrip(".,;:")
            if any(skip in url.lower() for skip in URL_EXCLUDE_SUBSTRINGS):
                continue
            internal_host = _is_internal_host(url)
            hits["urls"].append({
                "path": path,
                "url": url,
                "cleartext": url.lower().startswith(("http://", "ws://", "ftp://")),
                # gpcclient V4: the intranet endpoint was a *hostname*
                # (`.sunmaoHost=http://<intranet host>`), not a private IP —
                # "private network addressing" must cover both signals.
                "private_network": bool(_PRIVATE_IP_RE.search(url)) or internal_host,
                "internal_host": internal_host,
            })
            if len(hits["urls"]) >= limits.max_hits_per_kind:
                break

    # ── bare private IPs (3.7.3 / 3.7.4 corroborating evidence) ──
    if len(hits["private_hosts"]) < limits.max_hits_per_kind:
        for match in _PRIVATE_IP_RE.finditer(text):
            hits["private_hosts"].append({"path": path, "ip": match.group(0)})
            if len(hits["private_hosts"]) >= limits.max_hits_per_kind:
                break

    # ── 3.7.4 test information ──
    if len(hits["test_info"]) < limits.max_hits_per_kind:
        lowered = text.lower()
        found = sorted({kw for kw in TEST_KEYWORDS if kw in lowered})
        if found:
            hits["test_info"].append({
                "path": path,
                "keywords": found[:20],
                "matched_by": "content_keyword",
            })


def _scan_json_credentials(
    path: str, blob: bytes, hits: dict[str, list[dict[str, Any]]], limits: Limits
) -> bool:
    """Parse a JSON asset and walk every leaf. Returns True when parsed."""
    try:
        document = json.loads(blob.decode("utf-8", "replace"))
    except (json.JSONDecodeError, UnicodeDecodeError):
        return False
    for field_path, value in _walk_json(document, ""):
        if len(hits["credentials"]) >= limits.max_hits_per_kind:
            break
        leaf = _leaf_key(field_path)
        if match_credential_key(leaf) is None:
            continue
        text = str(value).strip()
        if len(text) < _MIN_VALUE_LEN:
            continue
        if text.lower() in {"null", "none", "true", "false", "undefined"}:
            continue
        if text.startswith("${") or text.startswith("{{"):
            continue
        hits["credentials"].append({
            "path": path,
            "field_path": field_path,
            "matched_by": "json_field_key",
            **redact(text),
        })
    return True


def _dedup_by(entries: list[dict[str, Any]], key: Any) -> list[dict[str, Any]]:
    seen: set[Any] = set()
    out: list[dict[str, Any]] = []
    for entry in entries:
        identity = key(entry)
        if identity in seen:
            continue
        seen.add(identity)
        out.append(entry)
    return out


def _dedup_credentials(entries: list[dict[str, Any]]) -> list[dict[str, Any]]:
    """Collapse the same secret reported by both the JSON walk and the text scan."""
    return _dedup_by(
        entries, lambda c: (c["path"], c.get("field_path", ""), c["sha256_12"]))


def scan_apk_zip(apk: Path, limits: Limits = DEFAULT_LIMITS) -> SurfaceResult:
    """Enumerate one APK for certificates, credentials, URLs and test info.

    Serves baseline records 3.3.1 (credentials, primary), 3.5.6 (certificates,
    primary), 3.7.3 (URLs) and 3.7.4 (test info).
    """
    apk = Path(apk)
    if not apk.is_file():
        return SurfaceResult.failed(SURFACE_ID, f"APK not found: {apk}", applicable=True)

    try:
        archive = zipfile.ZipFile(apk)
    except (zipfile.BadZipFile, OSError) as exc:
        return SurfaceResult.failed(SURFACE_ID, f"not a readable ZIP: {exc}")

    with archive:
        try:
            infos = list(archive.infolist())
        except (zipfile.BadZipFile, OSError) as exc:
            return SurfaceResult.failed(SURFACE_ID, f"central directory unreadable: {exc}")

        hits: dict[str, list[dict[str, Any]]] = {
            "certificates": [], "credentials": [], "urls": [],
            "private_hosts": [], "test_info": [],
        }
        skipped_oversize: list[str] = []
        skipped_bomb: list[str] = []
        unreadable: list[str] = []
        text_scanned = 0
        total_read = 0
        truncated = False
        # W6 内容类细分（design §3.3 facts 契约）：哪个观察类被 caps 截断。
        # 整面 truncated 会让 URL 命中上限挡住 3.3.1 的凭据负面结论——过度阻塞
        # 正是 §6.7 否决的「全部必需」的温和复现，故按类申报。
        truncated_classes: set[str] = set()
        abis: set[str] = set()
        ext_seen: dict[str, int] = {}

        for info in infos:
            name = info.filename
            if info.is_dir():
                continue

            suffix = PurePosixPath(name).suffix.lower()
            ext_seen[suffix or "(none)"] = ext_seen.get(suffix or "(none)", 0) + 1
            if name.startswith("lib/"):
                parts = name.split("/")
                if len(parts) >= 2:
                    abis.add(parts[1])

            # Filename-level test hints (3.7.4) — no read needed.
            lowered_name = name.lower()
            stem = PurePosixPath(name).name.lower()
            if len(hits["test_info"]) < limits.max_hits_per_kind:
                matched = [h for h in TEST_FILE_HINTS if h in stem]
                if matched:
                    hits["test_info"].append({
                        "path": name, "keywords": matched, "matched_by": "filename_hint",
                    })

            # 动作5: certificate / key material — extension full set.
            if suffix in CERT_EXTENSIONS:
                blob, oversized = _read_entry(archive, info, limits)
                if oversized:
                    skipped_oversize.append(name)
                    truncated_classes.add("cert_content")
                elif blob is None:
                    unreadable.append(name)
                    truncated_classes.add("cert_content")
                else:
                    hits["certificates"].append(_classify_certificate(name, blob))
                continue

            # Only text-shaped assets are worth decoding.
            if suffix not in TEXT_EXTENSIONS:
                continue
            if total_read >= limits.max_total_bytes:
                truncated = True
                truncated_classes.add("text_content")
                skipped_oversize.append(name)
                continue

            blob, oversized = _read_entry(archive, info, limits)
            if oversized:
                skipped_oversize.append(name)
                truncated = True
                truncated_classes.add("text_content")
                continue
            if blob is None:
                unreadable.append(name)
                truncated_classes.add("text_content")
                continue

            total_read += len(blob)
            text_scanned += 1
            json_parsed = (
                suffix == ".json" and _scan_json_credentials(name, blob, hits, limits)
            )
            text = blob.decode("utf-8", "replace")
            # A parsed JSON document already yielded full dotted field paths, so
            # the loose key=value / value-shape scans would only duplicate them
            # with less precise paths.
            _scan_text(name, text, hits, limits, skip_credentials=json_parsed)

        hits["credentials"] = _dedup_credentials(hits["credentials"])
        hits["urls"] = _dedup_by(hits["urls"], lambda u: (u["path"], u["url"]))
        hits["private_hosts"] = _dedup_by(
            hits["private_hosts"], lambda h: (h["path"], h["ip"]))
        hits["certificates"] = _dedup_by(hits["certificates"], lambda c: c["path"])
        hits["test_info"] = _dedup_by(
            hits["test_info"], lambda t: (t["path"], t["matched_by"]))

        for kind, entries in hits.items():
            if len(entries) >= limits.max_hits_per_kind:
                truncated = True
                truncated_classes.add("cert_content" if kind == "certificates" else "text_content")

        scope: dict[str, Any] = {
            "applicable": True,
            "apk_path": str(apk),
            "entry_count": len(infos),
            "text_files_scanned": text_scanned,
            "total_bytes_read": total_read,
            "abis_seen": sorted(abis),
            "cert_extensions_searched": sorted(CERT_EXTENSIONS),
            "text_extensions_searched": sorted(TEXT_EXTENSIONS),
            "layers_searched": ["assets", "res", "lib", "META-INF", "root"],
            # W6 内容类契约（design §3.3）：本面被截断的类按类申报。
            # ⚠️ 能力表（本面覆盖哪些类）单一事实源在 detectors.SURFACE_COVERS
            # ——此处不再自报 covers_classes（双写=漂移风险，审计已收敛）。
            # 原始二进制字节（.so/.dex blob）从不在本面能力内 —— 需要深检
            # binary_content 的记录（3.5.6 私钥面）必须另声明能覆盖它的面。
            "truncated_classes": sorted(truncated_classes),
            "limits": {
                "max_entry_bytes": limits.max_entry_bytes,
                "max_total_bytes": limits.max_total_bytes,
                "max_hits_per_kind": limits.max_hits_per_kind,
            },
            "skipped_oversize_count": len(skipped_oversize),
            "skipped_zip_bomb_count": len(skipped_bomb),
            "unreadable_count": len(unreadable),
        }
        if skipped_oversize:
            scope["skipped_oversize_sample"] = skipped_oversize[:20]
        if unreadable:
            scope["unreadable_sample"] = unreadable[:20]

        errors: list[str] = []
        if truncated:
            errors.append(
                "search truncated by caps — a negative conclusion is NOT supported "
                f"(skipped {len(skipped_oversize)} oversize entries)"
            )
        if unreadable:
            errors.append(f"{len(unreadable)} entries unreadable: {unreadable[:5]}")

        return SurfaceResult(
            surface_id=SURFACE_ID,
            state=SUCCESS,
            facts={
                "certificates": hits["certificates"],
                "credentials": hits["credentials"],
                "urls": hits["urls"],
                "private_hosts": hits["private_hosts"],
                "test_info": hits["test_info"],
                "counts": {k: len(v) for k, v in hits.items()},
            },
            scope=scope,
            errors=errors,
            truncated=truncated,
        )
