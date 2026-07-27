package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.fw;
import com.xiaomi.push.ib;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
final class v extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ib f19846a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f1121a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f1122a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v(int i, XMPushService xMPushService, ib ibVar, String str) {
        super(i);
        this.f1121a = xMPushService;
        this.f19846a = ibVar;
        this.f1122a = str;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send app absent ack message for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        try {
            ib ibVarA = q.a((Context) this.f1121a, this.f19846a);
            ibVarA.m588a().a("absent_target_package", this.f1122a);
            y.a(this.f1121a, ibVarA);
        } catch (fw e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f1121a.a(10, e);
        }
    }
}
