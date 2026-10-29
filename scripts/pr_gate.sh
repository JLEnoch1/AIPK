#!/usr/bin/env bash
# PR 门禁（Step4 抽查制度化）—— 本地与 CI 共用的权威检查序列。
#
#   1. 大 blob 体积门（被跟踪文件 >10MiB 拒入；「只提交账单不提交商品」）
#   2. 全量测试（含 IT-16 pack↔doc 一致性必跑集 + 夹具 A 再生成守护）
#   3. IT-11 只读库 diff 断言（baseline commit range 相对 fork point）
#   4. R1 裸工具链路径 grep（DEC-032，范围含 baseline 源码 + 测试 + 夹具脚本）
#   5. E2E-09 golden 字节比对（C4；golden 入库 + 工具齐即硬 fail）
#   6. C3 来源断言（单样本过拟合兜底，detector/surface 不得写死包名/hash）
#
# 步骤 1 排最前 = 最便宜且最快失败（扫一遍索引 <1s）。不该先花十几秒跑完全量测试，
# 才发现有人把 500MB 的 jar 塞进了索引。
#
# 用法：scripts/pr_gate.sh   （BASELINE_FORK_REF 可覆盖 fork 点）
set -euo pipefail
cd "$(dirname "$0")/.."

FORK_REF="${BASELINE_FORK_REF:-a8df4421}"

echo "== [1/6] 大 blob 体积门（>10MiB 拒入；依赖实体是「商品」，只提交「账单」）=="
# 单一事实源 = scripts/gate_blob_size.sh（与 ci.yml 共用）。阈值零误伤依据、白名单
# 为何刻意留空、以及 .git 1.4GB 历史债的成因见该脚本头注。
bash scripts/gate_blob_size.sh

echo "== [2/6] 全量测试（IT-16 / 夹具A守护 / 三条核心语义回归均在必跑集）=="
python3 -m pytest tests/ -q

echo "== [3/6] IT-11 只读库 diff 断言（fork: ${FORK_REF}）=="
# 断言逻辑单一事实源 = scripts/gate_it11.sh（与 ci.yml 共用，杜绝两份拷贝漂移）。
# 豁免清单与「pipeline.py 基准点钉死」口径见该脚本头注。
BASELINE_FORK_REF="${FORK_REF}" bash scripts/gate_it11.sh

echo "== [4/6] R1：无裸工具链路径（DEC-032）=="
# 范围与断言单一事实源 = scripts/gate_r1.sh（与 ci.yml 共用）。
bash scripts/gate_r1.sh

echo "== [5/6] E2E-09 golden 字节比对（C4 主功能零变化，硬 fail）=="
# golden 已入库（tests/fixtures/scan-golden-normalized.json）。本机工具不全时
# 由 e2e09_golden.py 自身报错退出（jadx→unavailable / aapt2→None 均会产生与
# golden 不一致的产出 → 退出码 1）。不再 warn-skip。
python3 scripts/e2e09_golden.py --compare

echo "== [6/6] C3 来源断言（单样本过拟合兜底）=="
# detector/surface 不得把政采云系样本特征（包名/版本/sha256）写死进可执行字符串，
# 不得读 ctx.apk.stem/.name 作 verdict 输入（身份只走 ctx.apk_sha256）。
# 守的是代码层独立性与作者纪律（docs/findings/_truth-authoring-protocol.md §5）的人侧兜底。
python3 -m pytest tests/test_baseline_provenance_assertion.py -q

echo ""
echo "PR gate: PASS"
