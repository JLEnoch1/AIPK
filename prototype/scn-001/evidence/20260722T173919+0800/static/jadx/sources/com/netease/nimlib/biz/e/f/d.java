package com.netease.nimlib.biz.e.f;

import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {4}, b = {AgooConstants.ACK_FLAG_NULL})
public class d extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    com.netease.nimlib.push.packet.b.c f14636c;
    long d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14636c = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.d = fVar.h();
        return null;
    }

    public long b() {
        return this.d;
    }

    public com.netease.nimlib.push.packet.b.c a() {
        return this.f14636c;
    }
}
