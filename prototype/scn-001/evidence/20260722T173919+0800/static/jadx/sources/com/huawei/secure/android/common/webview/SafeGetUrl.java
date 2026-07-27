package com.huawei.secure.android.common.webview;

import android.util.Log;
import android.webkit.WebView;
import com.huawei.secure.android.common.util.b;
import com.huawei.secure.android.common.util.c;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes4.dex */
public class SafeGetUrl {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f12742c = "SafeGetUrl";
    private static final long d = 200;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WebView f12744b;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f12745a;

        a(CountDownLatch countDownLatch) {
            this.f12745a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            SafeGetUrl safeGetUrl = SafeGetUrl.this;
            safeGetUrl.setUrl(safeGetUrl.f12744b.getUrl());
            this.f12745a.countDown();
        }
    }

    public SafeGetUrl() {
    }

    public String getUrlMethod() {
        if (this.f12744b == null) {
            return "";
        }
        if (b.a()) {
            return this.f12744b.getUrl();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        c.a(new a(countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            Log.e(f12742c, "getUrlMethod: InterruptedException " + e.getMessage(), e);
        }
        return this.f12743a;
    }

    public WebView getWebView() {
        return this.f12744b;
    }

    public void setUrl(String str) {
        this.f12743a = str;
    }

    public void setWebView(WebView webView) {
        this.f12744b = webView;
    }

    public SafeGetUrl(WebView webView) {
        this.f12744b = webView;
    }
}
