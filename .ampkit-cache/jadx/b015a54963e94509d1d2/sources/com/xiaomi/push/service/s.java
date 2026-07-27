package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.fw;
import com.xiaomi.push.ib;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
final class s extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ib f19843a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f1118a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    s(int i, XMPushService xMPushService, ib ibVar) {
        super(i);
        this.f1118a = xMPushService;
        this.f19843a = ibVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send ack message for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        try {
            y.a(this.f1118a, q.a((Context) this.f1118a, this.f19843a));
        } catch (fw e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f1118a.a(10, e);
        }
    }
}
