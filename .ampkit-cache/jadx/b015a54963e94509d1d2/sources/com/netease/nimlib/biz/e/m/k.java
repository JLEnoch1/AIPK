package com.netease.nimlib.biz.e.m;

import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {3, 34}, b = {AgooConstants.ACK_REMOVE_PACKAGE})
public class k extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14726c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14726c = fVar.h();
        return null;
    }

    public long a() {
        return this.f14726c;
    }
}
