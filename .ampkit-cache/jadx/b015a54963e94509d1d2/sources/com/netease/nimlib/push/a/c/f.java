package com.netease.nimlib.push.a.c;

import com.netease.nimlib.push.packet.asymmetric.AsymmetricType;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {1}, b = {"5"})
public class f extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15921c;
    private String d;
    private String e;
    private long f;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        return null;
    }

    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar, AsymmetricType asymmetricType) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.f15921c = cVarA.d(2);
        if (asymmetricType == AsymmetricType.RSA) {
            this.d = cVarA.c(101);
            this.e = cVarA.c(102);
        } else if (asymmetricType == AsymmetricType.SM2) {
            this.d = cVarA.c(103);
            this.e = cVarA.c(104);
        }
        this.f = cVarA.e(100);
        return null;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.e;
    }

    public long d() {
        return this.f;
    }

    public int a() {
        return this.f15921c;
    }
}
