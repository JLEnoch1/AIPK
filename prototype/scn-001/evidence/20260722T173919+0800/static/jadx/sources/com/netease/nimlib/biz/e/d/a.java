package com.netease.nimlib.biz.e.d;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {6}, b = {"18"})
public class a extends com.netease.nimlib.biz.e.a implements j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14618c;
    private String d;
    private long e;
    private byte[] f;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f = Arrays.copyOfRange(fVar.b().array(), fVar.b().position(), fVar.b().limit());
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.f14618c = cVarA.c(1);
        this.d = cVarA.c(2);
        this.e = cVarA.e(4);
        return null;
    }

    @Override // com.netease.nimlib.biz.e.d.j
    public long b() {
        return this.e;
    }

    @Override // com.netease.nimlib.biz.e.d.j
    public byte[] c() {
        return this.f;
    }

    @Override // com.netease.nimlib.biz.e.d.j
    public String a() {
        return this.d;
    }
}
