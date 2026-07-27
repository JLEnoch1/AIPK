package com.netease.nimlib.biz.e.m;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {3, 34}, b = {"103"})
public class c extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14718c;
    private boolean d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14718c = fVar.e();
        this.d = fVar.k();
        return null;
    }

    public boolean b() {
        return this.d;
    }

    public String a() {
        return this.f14718c;
    }
}
