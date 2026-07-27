package com.netease.nimlib.biz.e.m;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {3, 34}, b = {"105"})
public class d extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14719c;
    private boolean d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14719c = fVar.e();
        this.d = fVar.k();
        return null;
    }

    public boolean b() {
        return this.d;
    }

    public String a() {
        return this.f14719c;
    }
}
