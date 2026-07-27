package cn.gov.zcy.gpcclient.views;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import cn.gov.zcy.gpcclient.views.ZcyWebView;
import com.umeng.analytics.pro.f;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.d40;
import defpackage.pn1;
import defpackage.sc4;
import defpackage.xc4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.p;

/* JADX INFO: loaded from: classes.dex */
public final class ZcyWebView extends WebView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<Integer, View> f2585a;

    public static final class a extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (webView == null || !(webView.getContext() instanceof sc4)) {
                return;
            }
            Object context = webView.getContext();
            pn1.d(context, "null cannot be cast to non-null type cn.gov.zcy.gpcclient.ui.activity.WebViewEvent");
            ((sc4) context).l(webView.getTitle());
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (sslErrorHandler != null) {
                sslErrorHandler.proceed();
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            pn1.c(str);
            if (!p.z(str, "tel:", false, 2, null)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    return false;
                }
                if (webView != null) {
                    webView.loadUrl(str);
                }
                return true;
            }
            String strSubstring = str.substring(StringsKt__StringsKt.R(str, Constants.COLON_SEPARATOR, 0, false, 6, null) + 1);
            pn1.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.setData(Uri.parse("tel:" + strSubstring));
            Activity activity = d40.f20014a.getActivity();
            if (activity != null) {
                if (ContextCompat.checkSelfPermission(activity, "android.permission.CALL_PHONE") == 0) {
                    activity.startActivity(intent);
                } else {
                    ActivityCompat.requestPermissions(activity, new String[]{"android.permission.CALL_PHONE"}, 1);
                }
            }
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZcyWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        pn1.f(context, f.X);
        this.f2585a = new LinkedHashMap();
        WebView.setWebContentsDebuggingEnabled(true);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setUseWideViewPort(true);
        getSettings().setLoadWithOverviewMode(true);
        getSettings().setSupportZoom(false);
        getSettings().setBuiltInZoomControls(false);
        getSettings().setDisplayZoomControls(true);
        getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        getSettings().setAllowFileAccess(true);
        getSettings().setAllowFileAccessFromFileURLs(true);
        getSettings().setAllowUniversalAccessFromFileURLs(true);
        getSettings().setAllowContentAccess(true);
        getSettings().setCacheMode(-1);
        getSettings().setDomStorageEnabled(true);
        getSettings().setDatabaseEnabled(true);
        getSettings().setMixedContentMode(0);
        String userAgentString = getSettings().getUserAgentString();
        WebSettings settings = getSettings();
        xc4.a aVar = xc4.f27723a;
        Context context2 = getContext();
        pn1.e(context2, "this.context");
        pn1.e(userAgentString, "userAgent");
        settings.setUserAgentString(aVar.a(context2, userAgentString));
        Log.i("userAgent", getSettings().getUserAgentString());
        setOnLongClickListener(new View.OnLongClickListener() { // from class: ji4
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return ZcyWebView.b(view);
            }
        });
        setWebViewClient(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(View view) {
        return false;
    }

    private final void c(String str, ArrayList<String> arrayList) {
        CookieSyncManager.createInstance(getContext());
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        if (arrayList != null && (true ^ arrayList.isEmpty())) {
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                cookieManager.setCookie(str, it.next());
            }
        }
        cookieManager.flush();
    }

    @Override // android.webkit.WebView
    public void destroy() {
        clearAnimation();
        clearMatches();
        removeAllViews();
        clearDisappearingChildren();
        super.destroy();
    }

    public final void setCookies(String str) {
        pn1.f(str, "url");
        c(str, xc4.f27723a.b(getContext(), str));
    }
}
