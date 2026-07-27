package com.netease.nimlib.biz.e.d;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {6}, b = {"30"})
public class c extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f14620c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14620c = Arrays.copyOfRange(fVar.b().array(), fVar.b().position(), fVar.b().limit());
        return null;
    }

    public byte[] a() {
        return this.f14620c;
    }
}
