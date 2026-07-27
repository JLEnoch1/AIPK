package cn.sharesdk.wechat.utils;

import android.os.Bundle;
import cn.sharesdk.framework.utils.SSDKLog;

/* JADX INFO: loaded from: classes.dex */
public class a extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3088b;

    @Override // cn.sharesdk.wechat.utils.m
    public int a() {
        return 1;
    }

    @Override // cn.sharesdk.wechat.utils.m
    public void a(Bundle bundle) {
        super.a(bundle);
        bundle.putString("_wxapi_sendauth_req_scope", this.f3087a);
        bundle.putString("_wxapi_sendauth_req_state", this.f3088b);
    }

    @Override // cn.sharesdk.wechat.utils.m
    public boolean a(boolean z) {
        String str = this.f3087a;
        if (str != null && str.length() != 0 && this.f3087a.length() <= 1024) {
            String str2 = this.f3088b;
            if (str2 == null || str2.length() <= 1024) {
                return true;
            }
            SSDKLog.b().d("MicroMsg.SDK.SendAuth.Req", "checkArgs fail, state is invalid");
            return false;
        }
        SSDKLog.b().d("MicroMsg.SDK.SendAuth.Req", "checkArgs fail, scope is invalid");
        return false;
    }
}
