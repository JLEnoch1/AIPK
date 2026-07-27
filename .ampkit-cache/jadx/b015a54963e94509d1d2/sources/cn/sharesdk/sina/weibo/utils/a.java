package cn.sharesdk.sina.weibo.utils;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.authorize.WebAuthorizeActivity;
import cn.sharesdk.framework.utils.SSDKLog;
import com.baidu.mapapi.SDKInitializer;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class a extends cn.sharesdk.framework.authorize.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2986a;

    public a(WebAuthorizeActivity webAuthorizeActivity) {
        super(webAuthorizeActivity);
    }

    protected void onComplete(String str) {
        int i;
        if (this.f2986a) {
            return;
        }
        this.f2986a = true;
        Bundle bundleUrlToBundle = ResHelper.urlToBundle(str);
        String string = bundleUrlToBundle.getString("error");
        String string2 = bundleUrlToBundle.getString(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
        if (this.listener != null) {
            if (string == null && string2 == null) {
                String string3 = bundleUrlToBundle.getString("code");
                if (TextUtils.isEmpty(string3)) {
                    this.listener.onError(new Throwable("Authorize code is empty"));
                }
                a(this.activity.getHelper().getPlatform(), string3);
                return;
            }
            if (string.equals("access_denied")) {
                this.listener.onCancel();
                return;
            }
            try {
                i = ResHelper.parseInt(string2);
            } catch (Throwable th) {
                SSDKLog.b().a(th);
                i = 0;
            }
            this.listener.onError(new Throwable(string + " (" + i + ")"));
        }
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (!TextUtils.isEmpty(this.redirectUri) && str.startsWith(this.redirectUri)) {
            webView.stopLoading();
            this.activity.finish();
            onComplete(str);
            return;
        }
        if (!str.startsWith("sms:")) {
            super.onPageStarted(webView, str, bitmap);
            return;
        }
        String strSubstring = str.substring(4);
        try {
            try {
                Intent intentA = a(strSubstring);
                intentA.setPackage("com.android.mms");
                webView.getContext().startActivity(intentA);
            } catch (Throwable th) {
                if (this.listener != null) {
                    this.listener.onError(th);
                }
            }
        } catch (Throwable unused) {
            webView.getContext().startActivity(a(strSubstring));
        }
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!TextUtils.isEmpty(this.redirectUri) && str.startsWith(this.redirectUri)) {
            webView.stopLoading();
            this.activity.finish();
            onComplete(str);
            return true;
        }
        if (!str.startsWith("sms:")) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        String strSubstring = str.substring(4);
        try {
            try {
                Intent intentA = a(strSubstring);
                intentA.setPackage("com.android.mms");
                webView.getContext().startActivity(intentA);
            } catch (Throwable th) {
                if (this.listener != null) {
                    this.listener.onError(th);
                }
            }
        } catch (Throwable unused) {
            webView.getContext().startActivity(a(strSubstring));
        }
        return true;
    }

    private void a(final Platform platform, final String str) {
        new Thread() { // from class: cn.sharesdk.sina.weibo.utils.a.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                String strB;
                try {
                    try {
                        strB = cn.sharesdk.sina.weibo.a.a(platform).b(str);
                    } catch (Throwable th) {
                        a.this.listener.onError(th);
                        strB = null;
                    }
                    if (strB == null) {
                        a.this.listener.onError(new Throwable("Authorize token is empty"));
                        return;
                    }
                    HashMap mapFromJson = new Hashon().fromJson(strB);
                    Bundle bundle = new Bundle();
                    bundle.putString("uid", String.valueOf(mapFromJson.get("uid")));
                    bundle.putString("remind_in", String.valueOf(mapFromJson.get("remind_in")));
                    bundle.putString("expires_in", String.valueOf(mapFromJson.get("expires_in")));
                    bundle.putString("access_token", String.valueOf(mapFromJson.get("access_token")));
                    a.this.listener.onComplete(bundle);
                } catch (Throwable th2) {
                    SSDKLog.b().a(th2);
                }
            }
        }.start();
    }

    private Intent a(String str) {
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + str));
        intent.putExtra("sms_body", "");
        intent.setFlags(268435456);
        return intent;
    }
}
