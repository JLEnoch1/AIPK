package com.netease.nimlib.biz.d.d;

import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class m extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f14462c;

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        return new com.netease.nimlib.push.packet.c.b().a(this.f14461b);
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 6;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return ei.m;
    }

    public int d() {
        return this.f14462c;
    }
}
