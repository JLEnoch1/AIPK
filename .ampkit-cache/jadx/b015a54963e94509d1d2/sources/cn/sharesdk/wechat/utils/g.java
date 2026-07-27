package cn.sharesdk.wechat.utils;

import android.os.Bundle;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.onekeyshare.OnekeyShare;

/* JADX INFO: loaded from: classes.dex */
public class g extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3099c;

    @Override // cn.sharesdk.wechat.utils.m
    public int a() {
        return 18;
    }

    @Override // cn.sharesdk.wechat.utils.m
    public void a(Bundle bundle) {
        super.a(bundle);
        bundle.putInt("_wxapi_subscribemessage_req_scene", this.f3097a);
        bundle.putString("_wxapi_subscribemessage_req_templateid", this.f3098b);
        bundle.putString("_wxapi_subscribemessage_req_reserved", this.f3099c);
    }

    @Override // cn.sharesdk.wechat.utils.m
    public boolean a(boolean z) {
        String str = this.f3098b;
        if (str != null && str.length() != 0) {
            if (this.f3098b.length() > 1024) {
                SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "MicroMsg.SDK.SubscribeMessage.ReqcheckArgs fail, templateID is too long");
                return false;
            }
            String str2 = this.f3099c;
            if (str2 == null || str2.length() <= 1024) {
                return true;
            }
            SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "MicroMsg.SDK.SubscribeMessage.ReqcheckArgs fail, reserved is too long");
            return false;
        }
        SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "MicroMsg.SDK.SubscribeMessage.ReqcheckArgs fail, templateID is null");
        return false;
    }
}
