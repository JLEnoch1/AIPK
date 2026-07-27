package com.netease.nimlib.net.b.a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected g f15772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile d f15773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile d f15774c;
    private boolean d;
    private boolean e;

    public d(g gVar, String str, boolean z, boolean z2) {
        this.f15772a = gVar;
        this.d = z;
        this.e = z2;
    }

    public d a() {
        return this.f15773b;
    }

    public d b() {
        return this.f15774c;
    }

    public d c() {
        for (d dVarB = b(); dVarB != null; dVarB = dVarB.b()) {
            if (dVarB.g()) {
                return dVarB;
            }
        }
        return null;
    }

    public d d() {
        for (d dVarA = a(); dVarA != null; dVarA = dVarA.a()) {
            if (dVarA.h()) {
                return dVarA;
            }
        }
        return null;
    }

    public com.netease.nimlib.net.b.c.d e() {
        d dVarC = c();
        if (dVarC == null) {
            return null;
        }
        return (com.netease.nimlib.net.b.c.d) dVarC.j();
    }

    public com.netease.nimlib.net.b.c.g f() {
        d dVarD = d();
        if (dVarD == null) {
            return null;
        }
        return (com.netease.nimlib.net.b.c.g) dVarD.j();
    }

    public boolean g() {
        return this.d;
    }

    public boolean h() {
        return this.e;
    }

    public a i() {
        return this.f15772a.a();
    }

    public abstract com.netease.nimlib.net.b.c.c j();
}
