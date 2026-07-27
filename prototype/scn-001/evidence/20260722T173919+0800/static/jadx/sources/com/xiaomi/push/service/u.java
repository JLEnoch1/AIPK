package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.fw;
import com.xiaomi.push.ib;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
final class u extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ib f19845a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f1120a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    u(int i, XMPushService xMPushService, ib ibVar) {
        super(i);
        this.f1120a = xMPushService;
        this.f19845a = ibVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send ack message for unrecognized new miui message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        try {
            ib ibVarA = q.a((Context) this.f1120a, this.f19845a);
            ibVarA.m588a().a("miui_message_unrecognized", "1");
            y.a(this.f1120a, ibVarA);
        } catch (fw e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f1120a.a(10, e);
        }
    }
}
