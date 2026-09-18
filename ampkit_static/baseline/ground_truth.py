"""夹具 A 生成器 — 从 pack 真值账本生成指针式夹具（A17/D22）。

⚠️ 唯一合法生成路径：`baseline-pack.json` 的逐记录 `ground_truth` +
`counts.ground_truth_ledger` + `ground_truth_fixture`。**禁止从 findings
裸观察反向回填**（A17：初版直接搬裸观察，3.3.1/3.3.2/3.5.5/3.7.1/3.5.6
五条真值与口径决策打架——真值 = 裸观察 × A1 scope × §6.6 归属 × §6.7 合成，
这个合成已经在 pack revision 2 里完成，夹具只做搬运）。

指针式（§10.2 夹具 A）：只存判定 + 证据指针 + apk hash，**不存取证内容**
（48 MB 产物含专有源码与生产凭据，不得入库）。

再生成：`python3 scripts/gen_baseline_fixture_a.py`；
`tests/test_baseline_e2e.py::test_fixture_a_is_regenerable` 守护入库文件
与 pack 账本零漂移（R11 精神在夹具侧的镜像）。
"""
from __future__ import annotations

from typing import TYPE_CHECKING, Any

if TYPE_CHECKING:
    from ampkit_static.baseline.pack import BaselinePack

__all__ = ["build_fixture_a", "FIXTURE_SCHEMA"]

FIXTURE_SCHEMA = "baseline-fixture-a/v1"


def build_fixture_a(pack: "BaselinePack") -> dict[str, Any]:
    """pack → 夹具 A JSON（确定性：记录序=pack 序，无时间戳）。"""
    cfg = pack.config
    fixture_cfg = cfg.get("ground_truth_fixture", {})
    primary = fixture_cfg.get("primary_sample", {})

    entries: list[dict[str, Any]] = []
    for record in pack.records:
        for gt in record.ground_truth:
            entries.append({
                "item": record.item_id,
                "name": record.name,
                "kind": gt.get("kind"),
                "expected": gt.get("expected"),
                # A1 口径标注随账本搬运（3.3.1 = 加密密钥 caliber，UT-01c）
                **({"caliber": gt["caliber"]} if "caliber" in gt else {}),
                "evidence_ref": gt.get("evidence_ref", ""),
                "note": gt.get("note", ""),
                "apk_sha256": gt.get("apk_sha256", ""),
            })

    kinds = {
        "verdict": [e for e in entries if e["kind"] == "verdict"],
        "open": [e for e in entries if e["kind"] == "open"],
        "negative_assertion": [e for e in entries if e["kind"] == "negative_assertion"],
        "methodology_reference": [e for e in entries if e["kind"] == "methodology_reference"],
    }
    ledger = pack.ground_truth_ledger
    counts = {
        "records_with_ground_truth": len({e["item"] for e in entries}),
        "total_entries": len(entries),
        **{f"{kind}_entries": len(items) for kind, items in kinds.items()},
    }
    # 生成即校验：与 pack 账本计数一致（不一致 = pack 内部漂移，PackError 已拦一层，
    # 这里拦「账本 vs 逐记录真值」的二层漂移）
    for key, value in counts.items():
        if ledger.get(key) != value:
            raise ValueError(
                f"ground_truth_ledger.{key}={ledger.get(key)} != fixture recomputed {value} — "
                f"regen pack (A17) before generating fixture A"
            )

    return {
        "schema": FIXTURE_SCHEMA,
        "generated_from": {
            "pack_id": pack.pack_id,
            "pack_revision": pack.revision,
            "policy": "A17：本文件由 baseline-pack.json ground_truth_ledger 生成，"
                      "禁止从 findings 裸观察反向回填；改真值 → 改 pack → regen 本夹具",
            "requirements_doc": cfg.get("governance", {}).get("requirements_doc", ""),
            "ground_truth_source": cfg.get("governance", {}).get("ground_truth_source", ""),
        },
        "primary_sample": {
            "package": primary.get("package"),
            "versionName": primary.get("versionName"),
            "sha256": primary.get("sha256"),
            "size_bytes": primary.get("size_bytes"),
        },
        "ledger_counts": counts,
        "entries": entries,
        # 完成标准 5：3 条撤回推断（R1/R2/R3）+ U3/U5 作为负向断言随夹具入库
        "negative_assertions_required": list(fixture_cfg.get("negative_assertions_required", [])),
        "diff_rules": {
            "verdict": "matrix.items[item].result == expected（安全/风险/不适用），不一致即失败（D22）",
            "open": "result ∉ {安全, 风险} 且带缺口声明（3.5.6：未定 + 私钥面 binary_content 缺口）",
            "negative_assertion": "result == 安全 时必须带 absence_witness（不得『默认判安全』）",
            "methodology_reference": "不参与 diff（3.5.2 期3），只验出表与档位合法性",
        },
    }
