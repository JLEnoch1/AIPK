package com.google.zxing.pdf417.decoder;

import com.google.zxing.NotFoundException;
import defpackage.q83;
import defpackage.qm;

/* JADX INFO: loaded from: classes4.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private qm f11867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q83 f11868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q83 f11869c;
    private q83 d;
    private q83 e;
    private int f;
    private int g;
    private int h;
    private int i;

    c(qm qmVar, q83 q83Var, q83 q83Var2, q83 q83Var3, q83 q83Var4) throws NotFoundException {
        if ((q83Var == null && q83Var3 == null) || ((q83Var2 == null && q83Var4 == null) || ((q83Var != null && q83Var2 == null) || (q83Var3 != null && q83Var4 == null)))) {
            throw NotFoundException.getNotFoundInstance();
        }
        k(qmVar, q83Var, q83Var2, q83Var3, q83Var4);
    }

    private void b() {
        if (this.f11868b == null) {
            this.f11868b = new q83(0.0f, this.d.d());
            this.f11869c = new q83(0.0f, this.e.d());
        } else if (this.d == null) {
            this.d = new q83(this.f11867a.k() - 1, this.f11868b.d());
            this.e = new q83(this.f11867a.k() - 1, this.f11869c.d());
        }
        this.f = (int) Math.min(this.f11868b.c(), this.f11869c.c());
        this.g = (int) Math.max(this.d.c(), this.e.c());
        this.h = (int) Math.min(this.f11868b.d(), this.d.d());
        this.i = (int) Math.max(this.f11869c.d(), this.e.d());
    }

    private void k(qm qmVar, q83 q83Var, q83 q83Var2, q83 q83Var3, q83 q83Var4) {
        this.f11867a = qmVar;
        this.f11868b = q83Var;
        this.f11869c = q83Var2;
        this.d = q83Var3;
        this.e = q83Var4;
        b();
    }

    static c l(c cVar, c cVar2) throws NotFoundException {
        return cVar == null ? cVar2 : cVar2 == null ? cVar : new c(cVar.f11867a, cVar.f11868b, cVar.f11869c, cVar2.d, cVar2.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    c a(int i, int i2, boolean z) throws NotFoundException {
        q83 q83Var;
        q83 q83Var2;
        q83 q83Var3;
        q83 q83Var4;
        q83 q83Var5 = this.f11868b;
        q83 q83Var6 = this.f11869c;
        q83 q83Var7 = this.d;
        q83 q83Var8 = this.e;
        if (i > 0) {
            q83 q83Var9 = z ? q83Var5 : q83Var7;
            int iD = ((int) q83Var9.d()) - i;
            if (iD < 0) {
                iD = 0;
            }
            q83 q83Var10 = new q83(q83Var9.c(), iD);
            if (!z) {
                q83Var2 = q83Var10;
                q83Var = q83Var5;
                if (i2 <= 0) {
                    q83 q83Var11 = z ? this.f11869c : this.e;
                    int iD2 = ((int) q83Var11.d()) + i2;
                    if (iD2 >= this.f11867a.g()) {
                        iD2 = this.f11867a.g() - 1;
                    }
                    q83 q83Var12 = new q83(q83Var11.c(), iD2);
                    if (!z) {
                        q83Var4 = q83Var12;
                        q83Var3 = q83Var6;
                        b();
                        return new c(this.f11867a, q83Var, q83Var3, q83Var2, q83Var4);
                    }
                    q83Var3 = q83Var12;
                } else {
                    q83Var3 = q83Var6;
                }
                q83Var4 = q83Var8;
                b();
                return new c(this.f11867a, q83Var, q83Var3, q83Var2, q83Var4);
            }
            q83Var = q83Var10;
        } else {
            q83Var = q83Var5;
        }
        q83Var2 = q83Var7;
        if (i2 <= 0) {
        }
        q83Var4 = q83Var8;
        b();
        return new c(this.f11867a, q83Var, q83Var3, q83Var2, q83Var4);
    }

    q83 c() {
        return this.f11869c;
    }

    q83 d() {
        return this.e;
    }

    int e() {
        return this.g;
    }

    int f() {
        return this.i;
    }

    int g() {
        return this.f;
    }

    int h() {
        return this.h;
    }

    q83 i() {
        return this.f11868b;
    }

    q83 j() {
        return this.d;
    }

    c(c cVar) {
        k(cVar.f11867a, cVar.f11868b, cVar.f11869c, cVar.d, cVar.e);
    }
}
