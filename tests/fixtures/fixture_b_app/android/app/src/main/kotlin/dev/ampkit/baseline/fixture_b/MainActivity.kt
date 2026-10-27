package dev.ampkit.baseline.fixture_b

import android.os.Bundle
import com.github.synthetic.sdk.demo.DesCipherHelper
import com.thirdparty.sdk.demo.SdkWebViewClient
import io.flutter.embedding.android.FlutterActivity

class MainActivity : FlutterActivity() {
    // 夹具 B 种料（3.5.5 dead_code_rule_required）：SdkWebViewClient 必须被
    // new-instance 实例化为活代码（默安 HXWebViewClient 同形态），否则命中
    // 被标注死代码、本项不成立。
    private val sslHandler = SdkWebViewClient()

    // 夹具 B 种料（3.3.2 dead_code_rule_required，2026-10-15 补）：
    // DesCipherHelper 此前无任何引用 → R8 整类剥除，入库 APK 里不存在真 DES
    // 字面量；B1 路径 3.3.2 的「风险」全靠 A 域子串假阳性（DESTROYED⊃DES）
    // 撑起，B3 词边界改造出清假阳性后 CI 红（A 路径真命中仍绿 → 双源盲区，
    // 2026-09-23..10-13 连续 24 run 失败实证）。修法与 sslHandler 同款：
    // new-instance 进动作3引用图（活代码）+ 实调 encryptData（防 R8 剥未用
    // 方法带走 DES/ECB const-string）；包名/类名 keep 见 proguard-rules.pro
    // （R8 重命名会让动作2归属判定失明——E2E-03 归属标注断言）。
    // runCatching 兜底：夹具只被静态分析，启动期真跑一次 DES 仅为保住字节码形态。
    private val desHelper = DesCipherHelper()
    private val desProbe: Int = runCatching {
        DesCipherHelper.encryptData(ByteArray(8), ByteArray(8)).size
    }.getOrDefault(-1)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "fixture_b#${sslHandler.hashCode() + desHelper.hashCode() + desProbe}"
    }
}
