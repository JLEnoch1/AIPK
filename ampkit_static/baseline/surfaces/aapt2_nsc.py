"""aapt2 surface — manifest / badging / NSC-by-resource-id (动作4, W5).

FACTS CONTRACT (design §3.3 — detectors/matrix may consume only these keys):
    min_sdk: int | None               badging sdkVersion
    target_sdk: int | None
    package: str | None
    version_name: str | None          badging package 行 versionName（2.1.8 应用字段）
    app_label: str | None             badging application-label 默认标签（2.1.8 应用字段）
    debuggable: bool                  xmltree android:debuggable
    test_only: bool                   xmltree android:testOnly
    allow_backup: bool | None         None = 属性未声明（平台默认 true）
    uses_cleartext_traffic: bool | None   None = 未声明
    exported_providers: [{name, authorities, permission, read_permission,
                          write_permission, exported, has_intent_filter}]
    exported_receivers: [{name, permission, exported, has_intent_filter}]
    nsc: {absent, declared_ref, resolved_by_resource_id, resolved_path,
          cleartext_global, cleartext_domains, parse_error}
    resource_names_obfuscated: bool   G5 检出（AndResGuard 随机名）

W5 (R2, 默安 3.5.4 假阴性的复现防线): NSC 必须经 **资源 ID** 解析 ——
manifest 里 `android:networkSecurityConfig=@0x7f150008`，AndResGuard 会把
目标文件改名成 `res/4u.xml`；按固定文件名找 = 找不到 = 静默「安全」。
解析链: dump resources 建 id→path 映射 → dump xmltree --file <path>。

Tool missing / any parse failure → `failed`（错误即数据，永不静默）。
exec 与 parse 分离：parse_* 是纯函数，golden 文本可单测（UT-02）。
"""
from __future__ import annotations

import re
from pathlib import Path
from typing import TYPE_CHECKING, Any

from ampkit_static.baseline.surfaces import SurfaceResult
from ampkit_static.stages.infra import run_process

if TYPE_CHECKING:  # runtime import 会成环（context → surfaces → 本模块），见 context.py 纪律
    from ampkit_static.baseline.context import SampleContext

SURFACE_ID = "aapt2"

__all__ = ["scan_aapt2", "parse_badging", "parse_xmltree", "extract_manifest_facts",
           "parse_resource_paths", "parse_nsc_xmltree", "SURFACE_ID"]


# ── parse: badging ───────────────────────────────────────────────────────────

def parse_badging(text: str) -> dict[str, Any]:
    """`aapt2 dump badging` → package / min_sdk / target_sdk / version_name / app_label。

    双格式兼容（真机取证教训，aapt2 版本差异）：
    旧版 `sdkVersion:'21'` / 新版（build-tools 37）`minSdkVersion:'21'`。

    version_name / app_label（2.1.8 报告「应用」字段数据源）：取默认
    `application-label:'…'`，本地化变体（-zh 等）不取——报告显示名用默认
    标签即够；缺行 → None（不臆造，面 failed 时报告侧诚实落 "—"）。
    """
    out: dict[str, Any] = {
        "package": None, "min_sdk": None, "target_sdk": None,
        "version_name": None, "app_label": None,
    }
    m = re.search(r"^package:\s+name='([^']+)'", text, re.M)
    if m:
        out["package"] = m.group(1)
    m = re.search(r"^package:.*?versionName='([^']*)'", text, re.M)
    if m:
        out["version_name"] = m.group(1)
    m = re.search(r"^application-label:'([^']*)'", text, re.M)
    if m:
        out["app_label"] = m.group(1)
    m = re.search(r"^(?:sdkVersion|minSdkVersion):'(\d+)'", text, re.M)
    if m:
        out["min_sdk"] = int(m.group(1))
    m = re.search(r"^targetSdkVersion:'(\d+)'", text, re.M)
    if m:
        out["target_sdk"] = int(m.group(1))
    return out


# ── parse: xmltree（manifest 与 NSC 共用同一格式）────────────────────────────

_ATTR_RE = re.compile(
    r"^\s*A:\s+(?P<name>[^\s(]+)(?:\(0x[0-9a-f]+\))?\s*=\s*(?P<value>.+?)\s*$"
)
_ELEM_RE = re.compile(r"^(?P<indent>\s*)E:\s+(?P<tag>[^\s(]+)")


def _parse_attr_value(raw: str) -> Any:
    """xmltree 属性值：字符串 / 布尔 / 整数 / 资源引用(@0x…)。

    双格式兼容（真机取证教训）：旧版布尔 `(type 0x12)0x0|0xffffffff`；
    build-tools 37 直接渲染 `=false` / `=true` 字面量。
    """
    raw = raw.strip()
    if raw.startswith("@0x") or raw.startswith("@"):
        return raw.lstrip("@")                      # 资源引用 "0x7f150008"
    m = re.match(r'\(type 0x12\)(0x[0-9a-fA-F]+)', raw)
    if m:                                           # 布尔（旧渲染）
        return int(m.group(1), 16) != 0
    if raw == "true":
        return True
    if raw == "false":
        return False
    m = re.match(r'\(type 0x1[01]\)(-?0x[0-9a-fA-F]+|\d+)', raw)
    if m:                                           # 整数
        return int(m.group(1), 0)
    m = re.match(r'"([^"]*)"', raw)
    if m:
        return m.group(1)
    return raw


def parse_xmltree(text: str) -> list[dict[str, Any]]:
    """`aapt2 dump xmltree` → 扁平元素表 [{tag, depth, attrs}]（保序）。"""
    elements: list[dict[str, Any]] = []
    current: dict[str, Any] | None = None
    for line in text.splitlines():
        elem_match = _ELEM_RE.match(line)
        if elem_match:
            current = {
                "tag": elem_match.group("tag"),
                "depth": len(elem_match.group("indent")),
                "attrs": {},
            }
            elements.append(current)
            continue
        attr_match = _ATTR_RE.match(line)
        if attr_match and current is not None:
            name = attr_match.group("name")
            current["attrs"][name] = _parse_attr_value(attr_match.group("value"))
    return elements


def _attr(attrs: dict[str, Any], name: str) -> Any:
    """按 **local name** 读取属性 —— 三代渲染格式兼容（真机取证教训）：
    `allowBackup` / `android:allowBackup` / `http://schemas.android.com/apk/res/android:allowBackup`
    （build-tools 37 输出完整命名空间 URI 前缀，精确键匹配会全体漏读——
    gpcclient 首跑 allowBackup=false 被读成「未声明」，3.7.2 假风险）。
    """
    for key, value in attrs.items():
        if key == name or key.rsplit(":", 1)[-1] == name:
            return value
    return None


def extract_manifest_facts(elements: list[dict[str, Any]]) -> dict[str, Any]:
    """从 manifest xmltree 元素表提取 baseline 所需 config 事实。"""
    facts: dict[str, Any] = {
        "debuggable": False,
        "test_only": False,
        "allow_backup": None,
        "uses_cleartext_traffic": None,
        "nsc_ref": None,
        "manifest_min_sdk": None,
    }
    for element in elements:
        tag, attrs = element["tag"], element["attrs"]
        if tag == "uses-sdk":
            sdk = _attr(attrs, "minSdkVersion")
            if isinstance(sdk, int):
                facts["manifest_min_sdk"] = sdk
        elif tag == "application":
            facts["debuggable"] = bool(_attr(attrs, "debuggable"))
            facts["test_only"] = bool(_attr(attrs, "testOnly"))
            allow_backup = _attr(attrs, "allowBackup")
            facts["allow_backup"] = None if allow_backup is None else bool(allow_backup)
            cleartext = _attr(attrs, "usesCleartextTraffic")
            facts["uses_cleartext_traffic"] = None if cleartext is None else bool(cleartext)
            facts["nsc_ref"] = _attr(attrs, "networkSecurityConfig")
            break  # 只有一个 application 元素
    # exported 判定（与 stages/manifest._component_exported 同规则）：
    # 显式属性优先；未声明时有 intent-filter → 默认导出。
    providers: list[dict[str, Any]] = []
    receivers: list[dict[str, Any]] = []
    for component in _collect_components(elements):
        exported = component.pop("exported_attr")
        if exported is None:
            exported = component["has_intent_filter"]
        component["exported"] = bool(exported)
        (providers if component.pop("type") == "provider" else receivers).append(component)
    facts["exported_providers"] = [p for p in providers if p["exported"]]
    facts["exported_receivers"] = [r for r in receivers if r["exported"]]
    facts["all_providers"] = providers
    facts["all_receivers"] = receivers
    return facts


def _collect_components(elements: list[dict[str, Any]]) -> list[dict[str, Any]]:
    """收集 application 下的 provider/receiver（含 intent-filter 标记）。"""
    components: list[dict[str, Any]] = []
    app_depth: int | None = None
    current: dict[str, Any] | None = None
    current_depth = -1
    for element in elements:
        tag, depth, attrs = element["tag"], element["depth"], element["attrs"]
        if tag == "application":
            app_depth = depth
            continue
        if app_depth is None:
            continue
        if tag in ("provider", "receiver") and depth > app_depth:
            current = {
                "type": tag,
                "name": str(_attr(attrs, "name") or ""),
                "exported_attr": _attr(attrs, "exported"),
                "permission": _attr(attrs, "permission"),
                "has_intent_filter": False,
            }
            if tag == "provider":
                current["authorities"] = _attr(attrs, "authorities")
                current["read_permission"] = _attr(attrs, "readPermission")
                current["write_permission"] = _attr(attrs, "writePermission")
            components.append(current)
            current_depth = depth
        elif tag == "intent-filter" and current is not None and depth > current_depth:
            current["has_intent_filter"] = True
        elif depth <= app_depth and tag not in ("provider", "receiver"):
            current = None
    return components


# ── parse: dump resources（W5 资源 ID → 文件路径 映射；G5 检出）──────────────

# 资源行双格式（真机取证教训）：
#   旧渲染: `resource 0x7f150008 com.example.app:xml/name:`（包前缀+尾冒号）
#   build-tools 37: `resource 0x7f150008 xml/network_security_config`（裸 type/name）
_RESOURCE_RE = re.compile(
    r"^\s*resource 0x(?P<rid>[0-9a-f]+)\s+(?:\S+?:)?(?P<rtype>[a-z]+)/(?P<name>\S+?)\s*(?::\s*)?$"
)
_FILE_VALUE_RE = re.compile(r"\(file\)\s*(?P<path>\S+\.xml)")


def parse_resource_paths(text: str) -> tuple[dict[str, str], bool]:
    """`aapt2 dump resources` → ({'0x7f150008': 'res/xml/….xml'}, obfuscated)。

    obfuscated（G5 检出）：≥50% 的 xml 资源文件 stem 是 ≤4 字符短名。
    AndResGuard 会把 entry 名和文件名**一起**改短随机名（gpcclient 实测
    937 个 `res/*.xml`），所以比较 entry 名与文件名不灵，短名占比才是信号。
    """
    id_to_path: dict[str, str] = {}
    current_id: str | None = None
    mismatched = 0
    named = 0
    for line in text.splitlines():
        m = _RESOURCE_RE.match(line.rstrip())
        if m:
            current_id = "0x" + m.group("rid")
            continue
        fm = _FILE_VALUE_RE.search(line)
        if fm and current_id is not None:
            path = fm.group("path")
            id_to_path[current_id] = path
            named += 1
            if len(Path(path).stem) <= 4:
                mismatched += 1
            current_id = None
    obfuscated = named > 0 and mismatched / max(named, 1) >= 0.5
    return id_to_path, obfuscated


def parse_nsc_xmltree(elements: list[dict[str, Any]]) -> dict[str, Any]:
    """NSC xmltree → cleartextTrafficPermitted 全局/逐域（§5.1 3.5.4 三口径之一）。"""
    out: dict[str, Any] = {"cleartext_global": None, "cleartext_domains": []}
    for element in elements:
        if element["tag"] == "base-config":
            value = _attr(element["attrs"], "cleartextTrafficPermitted")
            out["cleartext_global"] = None if value is None else bool(value)
        elif element["tag"] == "domain-config":
            cleartext = _attr(element["attrs"], "cleartextTrafficPermitted")
            if cleartext:
                out["cleartext_domains"].append({"cleartext": True})
    return out


# ── exec + 编排 ──────────────────────────────────────────────────────────────

def _run(aapt2: Path, args: list[str], apk: Path) -> tuple[str | None, str]:
    """Run aapt2; return (stdout, error)。超时/非零退出 → (None, reason)。"""
    result = run_process([str(aapt2), *args, str(apk)], timeout_seconds=120)
    if result.get("exit_code", 1) != 0:
        stderr = (result.get("stderr") or "").strip()[:300]
        return None, f"aapt2 {' '.join(args)} failed (rc={result.get('exit_code')}): {stderr}"
    return result.get("stdout", ""), ""


def scan_aapt2(ctx: "SampleContext") -> SurfaceResult:
    apk = ctx.apk
    aapt2 = ctx.tools.get("aapt2")
    if aapt2 is None:
        return SurfaceResult.failed(SURFACE_ID, ctx.tools.missing_reason("aapt2") or "aapt2 unavailable")
    if not apk.is_file():
        return SurfaceResult.failed(SURFACE_ID, f"APK not found: {apk}")

    facts: dict[str, Any] = {}
    scope: dict[str, Any] = {"applicable": True, "commands": []}
    errors: list[str] = []

    # 1) badging → package / sdk 版本（3.7.6 Janus、3.5.4 平台默认值规则依赖 minSdk）
    stdout, err = _run(aapt2, ["dump", "badging"], apk)
    scope["commands"].append("dump badging")
    if stdout is None:
        return SurfaceResult.failed(SURFACE_ID, err, **scope)
    facts.update(parse_badging(stdout))

    # 2) manifest xmltree → debuggable/allowBackup/exported/NSC 引用
    stdout, err = _run(aapt2, ["dump", "xmltree", "--file", "AndroidManifest.xml"], apk)
    scope["commands"].append("dump xmltree AndroidManifest.xml")
    if stdout is None:
        return SurfaceResult.failed(SURFACE_ID, err, **scope)
    manifest = extract_manifest_facts(parse_xmltree(stdout))
    facts.update({k: v for k, v in manifest.items() if k != "nsc_ref"})
    if facts.get("min_sdk") is None:
        facts["min_sdk"] = manifest.get("manifest_min_sdk")

    # 3) NSC：经资源 ID 解析（W5，绝不按固定文件名查找 —— R2）
    nsc_ref = manifest.get("nsc_ref")
    nsc: dict[str, Any] = {
        "absent": nsc_ref is None,
        "declared_ref": nsc_ref,
        "resolved_by_resource_id": False,
        "resolved_path": None,
        "cleartext_global": None,
        "cleartext_domains": [],
        "parse_error": None,
    }
    facts["resource_names_obfuscated"] = False
    if nsc_ref is not None:
        stdout, err = _run(aapt2, ["dump", "resources"], apk)
        scope["commands"].append("dump resources")
        if stdout is None:
            nsc["parse_error"] = err
            errors.append(f"NSC 资源表解析失败: {err}")
        else:
            id_to_path, obfuscated = parse_resource_paths(stdout)
            facts["resource_names_obfuscated"] = obfuscated
            path = id_to_path.get(str(nsc_ref))
            if path is None:
                nsc["parse_error"] = f"资源 ID {nsc_ref} 未在资源表中命中（W5 不满足）"
                errors.append(nsc["parse_error"])
            else:
                nsc["resolved_path"] = path
                nsc["resolved_by_resource_id"] = True
                stdout, err = _run(aapt2, ["dump", "xmltree", "--file", path], apk)
                scope["commands"].append(f"dump xmltree --file {path}")
                if stdout is None:
                    nsc["parse_error"] = err
                    nsc["resolved_by_resource_id"] = False
                    errors.append(f"NSC 内容解析失败: {err}")
                else:
                    nsc.update(parse_nsc_xmltree(parse_xmltree(stdout)))
    facts["nsc"] = nsc

    scope["dumps"] = list(scope["commands"])
    return SurfaceResult(
        surface_id=SURFACE_ID,
        facts=facts,
        scope=scope,
        errors=errors,
        # NSC 解析失败 ≠ 整面失败：manifest/badging 事实仍然成立（§6.7 正面
        # 命中不受阻），W5 不满足会单独挡住 3.5.4 的负面结论 —— 错误即数据。
    )
