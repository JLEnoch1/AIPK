package com.xiaomi.push.service;

import android.content.Context;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.xiaomi.push.fw;
import com.xiaomi.push.ib;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
final class w extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ib f19847a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f1123a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f1124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f19848b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    w(int i, XMPushService xMPushService, ib ibVar, String str, String str2) {
        super(i);
        this.f1123a = xMPushService;
        this.f19847a = ibVar;
        this.f1124a = str;
        this.f19848b = str2;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send wrong message ack for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        try {
            ib ibVarA = q.a((Context) this.f1123a, this.f19847a);
            ibVarA.f775a.a("error", this.f1124a);
            ibVarA.f775a.a(MediationConstant.KEY_REASON, this.f19848b);
            y.a(this.f1123a, ibVarA);
        } catch (fw e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f1123a.a(10, e);
        }
    }
}
