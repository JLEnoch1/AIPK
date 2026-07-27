package cn.sharesdk.wechat.utils;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class b extends WechatResp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3091c;
    public String d;
    public String e;
    public boolean f;

    public b(Bundle bundle) {
        super(bundle);
        this.f = false;
    }

    @Override // cn.sharesdk.wechat.utils.WechatResp
    public int a() {
        return 1;
    }

    @Override // cn.sharesdk.wechat.utils.WechatResp
    public void a(Bundle bundle) {
        super.a(bundle);
        this.f3089a = bundle.getString("_wxapi_sendauth_resp_token");
        this.f3090b = bundle.getString("_wxapi_sendauth_resp_state");
        this.f3091c = bundle.getString("_wxapi_sendauth_resp_url");
        this.d = bundle.getString("_wxapi_sendauth_resp_lang");
        this.e = bundle.getString("_wxapi_sendauth_resp_country");
        this.f = bundle.getBoolean("_wxapi_sendauth_resp_auth_result");
    }

    @Override // cn.sharesdk.wechat.utils.WechatResp
    public void b(Bundle bundle) {
        super.b(bundle);
        bundle.putString("_wxapi_sendauth_resp_token", this.f3089a);
        bundle.putString("_wxapi_sendauth_resp_state", this.f3090b);
        bundle.putString("_wxapi_sendauth_resp_url", this.f3091c);
        bundle.putString("_wxapi_sendauth_resp_lang", this.d);
        bundle.putString("_wxapi_sendauth_resp_country", this.e);
        bundle.putBoolean("_wxapi_sendauth_resp_auth_result", this.f);
    }
}
