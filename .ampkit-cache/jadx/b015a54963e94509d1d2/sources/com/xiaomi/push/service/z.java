package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.hf;
import com.xiaomi.push.hp;
import com.xiaomi.push.ie;
import com.xiaomi.push.ip;
import com.xiaomi.push.service.bk;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
final class z extends bk.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f19850a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ l f1127a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    z(String str, long j, XMPushService xMPushService, l lVar) {
        super(str, j);
        this.f19850a = xMPushService;
        this.f1127a = lVar;
    }

    @Override // com.xiaomi.push.service.bk.a
    void a(bk bkVar) {
        String strA = bkVar.a("GAID", "gaid");
        String strA2 = com.xiaomi.push.i.a((Context) this.f19850a);
        com.xiaomi.channel.commonutils.logger.b.c("gaid :" + strA2);
        if (TextUtils.isEmpty(strA2) || TextUtils.equals(strA, strA2)) {
            return;
        }
        bkVar.a("GAID", "gaid", strA2);
        ie ieVar = new ie();
        ieVar.b(this.f1127a.d);
        ieVar.c(hp.ClientInfoUpdate.f652a);
        ieVar.a(at.a());
        ieVar.a(new HashMap());
        ieVar.m604a().put("gaid", strA2);
        byte[] bArrA = ip.a(y.a(this.f19850a.getPackageName(), this.f1127a.d, ieVar, hf.Notification));
        XMPushService xMPushService = this.f19850a;
        xMPushService.a(xMPushService.getPackageName(), bArrA, true);
    }
}
