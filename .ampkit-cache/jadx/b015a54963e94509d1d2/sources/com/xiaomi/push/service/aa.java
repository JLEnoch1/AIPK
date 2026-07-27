package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.push.hf;
import com.xiaomi.push.hp;
import com.xiaomi.push.ie;
import com.xiaomi.push.ip;
import com.xiaomi.push.service.bk;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
final class aa extends bk.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f19727a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ l f1014a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aa(String str, long j, XMPushService xMPushService, l lVar) {
        super(str, j);
        this.f19727a = xMPushService;
        this.f1014a = lVar;
    }

    @Override // com.xiaomi.push.service.bk.a
    void a(bk bkVar) {
        com.xiaomi.push.ax axVarA = com.xiaomi.push.ax.a(this.f19727a);
        String strA = bkVar.a("MSAID", "msaid");
        String str = axVarA.mo227a() + axVarA.mo229b() + axVarA.c() + axVarA.d();
        if (TextUtils.isEmpty(str) || TextUtils.equals(strA, str)) {
            return;
        }
        bkVar.a("MSAID", "msaid", str);
        ie ieVar = new ie();
        ieVar.b(this.f1014a.d);
        ieVar.c(hp.ClientInfoUpdate.f652a);
        ieVar.a(at.a());
        ieVar.a(new HashMap());
        axVarA.a(ieVar.m604a());
        byte[] bArrA = ip.a(y.a(this.f19727a.getPackageName(), this.f1014a.d, ieVar, hf.Notification));
        XMPushService xMPushService = this.f19727a;
        xMPushService.a(xMPushService.getPackageName(), bArrA, true);
    }
}
