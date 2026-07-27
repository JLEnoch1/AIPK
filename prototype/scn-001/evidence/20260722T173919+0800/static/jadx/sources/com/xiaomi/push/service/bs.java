package com.xiaomi.push.service;

import com.xiaomi.push.fw;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
class bs extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f19796a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f1086a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ byte[] f1087a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bs(XMPushService xMPushService, int i, String str, byte[] bArr) {
        super(i);
        this.f19796a = xMPushService;
        this.f1086a = str;
        this.f1087a = bArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send mi push message";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        try {
            y.a(this.f19796a, this.f1086a, this.f1087a);
        } catch (fw e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f19796a.a(10, e);
        }
    }
}
