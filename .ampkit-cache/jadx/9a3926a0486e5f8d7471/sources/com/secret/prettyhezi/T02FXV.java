package com.secret.prettyhezi;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public class T02FXV extends QxCkV {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static String f7340s = "测试";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static String f7341t = "test.html";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7342r;

    public static void T0(Context context, String str, String str2) {
        f7340s = str;
        f7341t = str2;
        context.startActivity(new Intent(context, (Class<?>) T02FXV.class));
    }

    public static void U0(Context context, String str, String str2) {
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str2)));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7342r = linearLayoutD0;
        N(linearLayoutD0, f7340s);
        WebView webView = new WebView(this);
        if (f7341t.startsWith("http")) {
            str = f7341t;
        } else {
            str = "file:///android_asset/html/" + f7341t;
        }
        webView.loadUrl(str);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setAppCacheEnabled(false);
        webView.getSettings().setCacheMode(2);
        this.f7342r.addView(webView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
    }
}
