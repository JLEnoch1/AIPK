package dev.ampkit.baseline.fixture_b

import android.os.Bundle
import com.thirdparty.sdk.demo.SdkWebViewClient
import io.flutter.embedding.android.FlutterActivity

class MainActivity : FlutterActivity() {
    // 夹具 B 种料（3.5.5 dead_code_rule_required）：SdkWebViewClient 必须被
    // new-instance 实例化为活代码（默安 HXWebViewClient 同形态），否则命中
    // 被标注死代码、本项不成立。
    private val sslHandler = SdkWebViewClient()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "fixture_b#${sslHandler.hashCode()}"
    }
}
