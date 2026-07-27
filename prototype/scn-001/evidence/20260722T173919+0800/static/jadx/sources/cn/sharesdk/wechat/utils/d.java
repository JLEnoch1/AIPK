package cn.sharesdk.wechat.utils;

import android.os.Bundle;
import androidx.core.view.PointerIconCompat;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.wechat.utils.WXMediaMessage;

/* JADX INFO: loaded from: classes.dex */
public class d extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WXMediaMessage f3093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3095c;

    @Override // cn.sharesdk.wechat.utils.m
    public int a() {
        return 2;
    }

    @Override // cn.sharesdk.wechat.utils.m
    public void a(Bundle bundle) {
        super.a(bundle);
        bundle.putAll(WXMediaMessage.a.a(this.f3093a));
        bundle.putInt("_wxapi_sendmessagetowx_req_scene", this.f3094b);
        bundle.putInt("_wxapi_sendmessagetowx_req_media_type", this.f3093a.getType());
        bundle.putString("_wxapi_sendmessagetowx_req_use_open_id", this.f3095c);
    }

    @Override // cn.sharesdk.wechat.utils.m
    public boolean a(boolean z) {
        byte[] bArr;
        if (this.f3093a.getType() == 8 && ((bArr = this.f3093a.thumbData) == null || bArr.length <= 0)) {
            SSDKLog.b().d("checkArgs fail, thumbData should not be null when send emoji", new Object[0]);
            return false;
        }
        if (z) {
            byte[] bArr2 = this.f3093a.thumbData;
            if (bArr2 != null && bArr2.length > 131072) {
                SSDKLog.b().d("checkArgs fail, thumbData is invalid", new Object[0]);
                return false;
            }
        } else {
            byte[] bArr3 = this.f3093a.thumbData;
            if (bArr3 != null && bArr3.length > 32768) {
                SSDKLog.b().d("checkArgs fail, thumbData is invalid", new Object[0]);
                return false;
            }
        }
        String str = this.f3093a.title;
        if (str != null && str.length() > 512) {
            SSDKLog.b().d("checkArgs fail, title is invalid", new Object[0]);
            return false;
        }
        String str2 = this.f3093a.description;
        if (str2 != null && str2.length() > 1024) {
            this.f3093a.description = this.f3093a.description.substring(0, PointerIconCompat.TYPE_GRABBING) + "...";
        }
        WXMediaMessage.IMediaObject iMediaObject = this.f3093a.mediaObject;
        if (iMediaObject == null) {
            SSDKLog.b().d("checkArgs fail, mediaObject is null", new Object[0]);
            return false;
        }
        int i = this.f3094b;
        if (i == 3 && this.f3095c == null) {
            SSDKLog.b().d("Send specifiedContact userOpenId can not be null.", new Object[0]);
            return false;
        }
        if (i == 3 && this.f == null) {
            SSDKLog.b().d("Send specifiedContact openid can not be null.", new Object[0]);
            return false;
        }
        return iMediaObject.checkArgs();
    }
}
