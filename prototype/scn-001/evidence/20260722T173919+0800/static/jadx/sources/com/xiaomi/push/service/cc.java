package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.fm;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
class cc extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f19807a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f1090a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ byte[] f1091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f19808b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cc(XMPushService xMPushService, int i, int i2, byte[] bArr, String str) {
        super(i);
        this.f19807a = xMPushService;
        this.f19808b = i2;
        this.f1091a = bArr;
        this.f1090a = str;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "clear account cache.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        m.m769a((Context) this.f19807a);
        av.a().m742a("5");
        com.xiaomi.push.ab.a(this.f19808b);
        this.f19807a.f987a.c(fm.a());
        this.f19807a.a(this.f1091a, this.f1090a);
    }
}
