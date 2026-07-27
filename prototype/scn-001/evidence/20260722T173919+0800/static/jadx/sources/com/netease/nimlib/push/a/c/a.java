package com.netease.nimlib.push.a.c;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {1}, b = {"1"})
public class a extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15918c;
    private byte[] d;
    private long e;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f15918c = fVar.f();
        this.d = fVar.d();
        this.e = fVar.h();
        return null;
    }

    public byte[] b() {
        return this.d;
    }

    public long c() {
        return this.e;
    }

    public int a() {
        return this.f15918c;
    }
}
