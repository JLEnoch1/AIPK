package com.vivo.push.d;

import android.content.Context;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ InsideNotificationItem f19070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.q f19071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ r f19072c;

    s(r rVar, InsideNotificationItem insideNotificationItem, com.vivo.push.b.q qVar) {
        this.f19072c = rVar;
        this.f19070a = insideNotificationItem;
        this.f19071b = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c2;
        r rVar = this.f19072c;
        if (((z) rVar).f19081b.onNotificationMessageArrived(((com.vivo.push.l) rVar).f19104a, com.vivo.push.util.q.a(this.f19070a))) {
            com.vivo.push.util.p.b("OnNotificationArrivedTask", "pkg name : " + ((com.vivo.push.l) this.f19072c).f19104a.getPackageName() + " 应用主动拦截通知");
            com.vivo.push.util.p.b(((com.vivo.push.l) this.f19072c).f19104a, "应用主动拦截通知，导致通知无法展示，如需打开请在onNotificationMessageArrived中返回false");
            HashMap map = new HashMap();
            map.put("messageID", String.valueOf(this.f19071b.f()));
            String strB = com.vivo.push.util.z.b(((com.vivo.push.l) this.f19072c).f19104a, ((com.vivo.push.l) this.f19072c).f19104a.getPackageName());
            if (!TextUtils.isEmpty(strB)) {
                map.put("remoteAppId", strB);
            }
            com.vivo.push.util.e.a(2120L, map);
            return;
        }
        int iB = this.f19072c.b();
        if (iB > 0) {
            com.vivo.push.util.p.b("OnNotificationArrivedTask", "pkg name : " + ((com.vivo.push.l) this.f19072c).f19104a.getPackageName() + " notify channel switch is " + iB);
            com.vivo.push.util.p.b(((com.vivo.push.l) this.f19072c).f19104a, "允许通知开关或者推送通知渠道开关关闭，导致通知无法展示，请到设置页打开应用通知开关 ".concat(String.valueOf(iB)));
            HashMap map2 = new HashMap();
            map2.put("messageID", String.valueOf(this.f19071b.f()));
            String strB2 = com.vivo.push.util.z.b(((com.vivo.push.l) this.f19072c).f19104a, ((com.vivo.push.l) this.f19072c).f19104a.getPackageName());
            if (!TextUtils.isEmpty(strB2)) {
                map2.put("remoteAppId", strB2);
            }
            com.vivo.push.util.e.a(iB, map2);
            return;
        }
        Context context = ((com.vivo.push.l) this.f19072c).f19104a;
        InsideNotificationItem insideNotificationItem = this.f19070a;
        long jF = this.f19071b.f();
        r rVar2 = this.f19072c;
        com.vivo.push.util.k kVar = new com.vivo.push.util.k(context, insideNotificationItem, jF, ((z) rVar2).f19081b.isAllowNet(((com.vivo.push.l) rVar2).f19104a), new t(this));
        boolean zIsShowBigPicOnMobileNet = this.f19070a.isShowBigPicOnMobileNet();
        String purePicUrl = this.f19070a.getPurePicUrl();
        if (TextUtils.isEmpty(purePicUrl)) {
            purePicUrl = this.f19070a.getCoverUrl();
        }
        if (!TextUtils.isEmpty(purePicUrl)) {
            com.vivo.push.util.p.c("OnNotificationArrivedTask", "showCode=".concat(String.valueOf(zIsShowBigPicOnMobileNet)));
            if (zIsShowBigPicOnMobileNet) {
                com.vivo.push.util.p.a(((com.vivo.push.l) this.f19072c).f19104a, "mobile net show");
            } else {
                com.vivo.push.util.p.a(((com.vivo.push.l) this.f19072c).f19104a, "mobile net unshow");
                NetworkInfo networkInfoA = com.vivo.push.util.r.a(((com.vivo.push.l) this.f19072c).f19104a);
                if (networkInfoA != null && networkInfoA.getState() == NetworkInfo.State.CONNECTED) {
                    int type = networkInfoA.getType();
                    c2 = type == 1 ? (char) 2 : type == 0 ? (char) 1 : (char) 3;
                } else {
                    c2 = 0;
                }
                if (c2 == 1) {
                    this.f19070a.clearCoverUrl();
                    this.f19070a.clearPurePicUrl();
                    purePicUrl = null;
                }
            }
        }
        kVar.execute(this.f19070a.getIconUrl(), purePicUrl);
    }
}
