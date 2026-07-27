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
        To view partially-correct add '--show-bad-code' argument
    */
    com.google.zxing.pdf417.decoder.c a(int r13, int r14, boolean r15) throws com.google.zxing.NotFoundException {
        /*
            r12 = this;
            q83 r0 = r12.f11868b
            q83 r1 = r12.f11869c
            q83 r2 = r12.d
            q83 r3 = r12.e
            if (r13 <= 0) goto L29
            if (r15 == 0) goto Le
            r4 = r0
            goto Lf
        Le:
            r4 = r2
        Lf:
            float r5 = r4.d()
            int r5 = (int) r5
            int r5 = r5 - r13
            if (r5 >= 0) goto L18
            r5 = 0
        L18:
            q83 r13 = new q83
            float r4 = r4.c()
            float r5 = (float) r5
            r13.<init>(r4, r5)
            if (r15 == 0) goto L26
            r8 = r13
            goto L2a
        L26:
            r10 = r13
            r8 = r0
            goto L2b
        L29:
            r8 = r0
        L2a:
            r10 = r2
        L2b:
            if (r14 <= 0) goto L5b
            if (r15 == 0) goto L32
            q83 r13 = r12.f11869c
            goto L34
        L32:
            q83 r13 = r12.e
        L34:
            float r0 = r13.d()
            int r0 = (int) r0
            int r0 = r0 + r14
            qm r14 = r12.f11867a
            int r14 = r14.g()
            if (r0 < r14) goto L4a
            qm r14 = r12.f11867a
            int r14 = r14.g()
            int r0 = r14 + (-1)
        L4a:
            q83 r14 = new q83
            float r13 = r13.c()
            float r0 = (float) r0
            r14.<init>(r13, r0)
            if (r15 == 0) goto L58
            r9 = r14
            goto L5c
        L58:
            r11 = r14
            r9 = r1
            goto L5d
        L5b:
            r9 = r1
        L5c:
            r11 = r3
        L5d:
            r12.b()
            com.google.zxing.pdf417.decoder.c r13 = new com.google.zxing.pdf417.decoder.c
            qm r7 = r12.f11867a
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.c.a(int, int, boolean):com.google.zxing.pdf417.decoder.c");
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
