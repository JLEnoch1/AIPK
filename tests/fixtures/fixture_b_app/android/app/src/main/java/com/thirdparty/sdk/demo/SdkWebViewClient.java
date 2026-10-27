package com.thirdparty.sdk.demo;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/**
 * 夹具 B 种料（3.5.5 expected=风险）：三方 WebView 子类无条件放行 SSL 错误。
 *
 * 判据形态（pack 3.5.5 patterns）：onReceivedSslError + handler.proceed()。
 * ⚠️ dead_code_rule_required：命中类必须被实例化（new-instance 引用图）才成立——
 * MainActivity 里有 `new SdkWebViewClient()` 活引用（复现默安 HXWebViewClient
 * 活代码形态）。
 */
public class SdkWebViewClient extends WebViewClient {

    @Override
    public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        handler.proceed();
    }
}
