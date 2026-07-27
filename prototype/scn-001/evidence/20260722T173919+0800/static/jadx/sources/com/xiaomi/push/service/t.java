package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.fw;
import com.xiaomi.push.ib;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
final class t extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ib f19844a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f1119a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    t(int i, XMPushService xMPushService, ib ibVar) {
        super(i);
        this.f1119a = xMPushService;
        this.f19844a = ibVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send ack message for obsleted message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        try {
            ib ibVarA = q.a((Context) this.f1119a, this.f19844a);
            ibVarA.m588a().a("message_obsleted", "1");
            y.a(this.f1119a, ibVarA);
        } catch (fw e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f1119a.a(10, e);
        }
    }
}
