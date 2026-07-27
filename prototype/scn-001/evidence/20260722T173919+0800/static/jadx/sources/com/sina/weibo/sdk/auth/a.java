package com.sina.weibo.sdk.auth;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.sina.weibo.BuildConfig;
import com.sina.weibo.sdk.b.a;
import com.sina.weibo.sdk.b.c;
import com.sina.weibo.sdk.common.UiError;
import com.sina.weibo.sdk.net.h;
import com.sina.weibo.sdk.web.WebActivity;
import com.taobao.accs.common.Constants;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public WbAuthListener d;

    public final void a(Activity activity) {
        c.a("WBSsoTag", "startClientAuth()");
        try {
            a.C0600a c0600aE = com.sina.weibo.sdk.b.a.e(activity);
            Intent intent = new Intent();
            if (c0600aE == null) {
                intent.setClassName(BuildConfig.APPLICATION_ID, "com.sina.weibo.SSOActivity");
            } else {
                intent.setClassName(c0600aE.packageName, c0600aE.ag);
            }
            AuthInfo authInfoA = com.sina.weibo.sdk.a.a();
            intent.putExtra(Constants.KEY_APP_KEY, authInfoA.getAppKey());
            intent.putExtra("redirectUri", authInfoA.getRedirectUrl());
            intent.putExtra("scope", authInfoA.getScope());
            intent.putExtra("packagename", authInfoA.getPackageName());
            intent.putExtra("key_hash", authInfoA.getHash());
            intent.putExtra("_weibo_command_type", 3);
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis());
            intent.putExtra("_weibo_transaction", sb.toString());
            if (activity == null) {
                this.d.onError(new UiError(-1, "activity is null", ""));
            } else if (!com.sina.weibo.sdk.b.a.a(activity, intent)) {
                this.d.onError(new UiError(-2, "your app is illegal", ""));
            } else {
                activity.startActivityForResult(intent, 32973);
                c.a("WBSsoTag", "start SsoActivity ");
            }
        } catch (Exception e) {
            e.printStackTrace();
            c.b("WBSsoTag", e.getMessage());
            this.d.onError(new UiError(-3, "occur exception", e.getMessage()));
        }
    }

    public final void b(Activity activity) {
        h hVar = new h();
        AuthInfo authInfoA = com.sina.weibo.sdk.a.a();
        if (authInfoA == null) {
            return;
        }
        hVar.put("client_id", authInfoA.getAppKey());
        hVar.put("redirect_uri", authInfoA.getRedirectUrl());
        hVar.put("scope", authInfoA.getScope());
        hVar.put("packagename", authInfoA.getPackageName());
        hVar.put("key_hash", authInfoA.getHash());
        hVar.put("response_type", "code");
        hVar.put("version", "0041005000");
        hVar.put("luicode", "10000360");
        hVar.put("lfid", "OP_" + authInfoA.getAppKey());
        Oauth2AccessToken accessToken = AccessTokenHelper.readAccessToken(activity);
        if (accessToken != null) {
            String accessToken2 = accessToken.getAccessToken();
            if (!TextUtils.isEmpty(accessToken.getAccessToken())) {
                hVar.put("trans_token", accessToken2);
                hVar.put("trans_access_token", accessToken2);
            }
        }
        String str = "https://open.weibo.cn/oauth2/authorize?" + hVar.g();
        if (this.d != null) {
            b bVarB = b.b();
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis());
            String string = sb.toString();
            bVarB.a(string, this.d);
            Intent intent = new Intent(activity, (Class<?>) WebActivity.class);
            com.sina.weibo.sdk.web.b.a aVar = new com.sina.weibo.sdk.web.b.a(authInfoA, str, string);
            Bundle bundle = new Bundle();
            aVar.writeToBundle(bundle);
            intent.putExtras(bundle);
            activity.startActivity(intent);
        }
    }
}
