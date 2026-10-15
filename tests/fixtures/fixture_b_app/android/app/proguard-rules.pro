# 夹具种料 keep（2026-10-15）：R8 收缩曾把无引用的 DesCipherHelper 整类剥除
# （3.3.2 的 B1 对齐系 DESTROYED⊃DES 子串幻影，B3 词边界出清后 CI 红 3 周）；
# 且 R8 重命名会让动作2归属判定失明（包路径 → third_party 前缀匹配失效，
# j/a 形态实证 → E2E-03 归属标注断言落空）。故：种料类保名保包（归属依赖
# com.github. 前缀 ∈ report_admission.THIRD_PARTY_PREFIXES）+ MainActivity
# 活引用（dead_code_rule，动作3 引用图）。两者缺一不可。
# 改动本文件须重建 B1（build_synthetic_apk.sh --flutter）并重验账本 15/15。
-keep class com.github.synthetic.sdk.demo.** { *; }
