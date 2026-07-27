package com.google.android.exoplayer2.extractor.flv;

import android.net.Uri;
import com.google.android.exoplayer2.extractor.flv.b;
import defpackage.cq2;
import defpackage.mf;
import defpackage.my2;
import defpackage.ns0;
import defpackage.os0;
import defpackage.ps0;
import defpackage.sd3;
import defpackage.ts0;
import java.io.IOException;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements ns0 {
    public static final ts0 q = new ts0() { // from class: m11
        @Override // defpackage.ts0
        public /* synthetic */ ns0[] a(Uri uri, Map map) {
            return ss0.a(this, uri, map);
        }

        @Override // defpackage.ts0
        public final ns0[] b() {
            return b.h();
        }
    };
    private ps0 f;
    private boolean h;
    private long i;
    private int j;
    private int k;
    private int l;
    private long m;
    private boolean n;
    private a o;
    private d p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cq2 f9428a = new cq2(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cq2 f9429b = new cq2(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cq2 f9430c = new cq2(11);
    private final cq2 d = new cq2();
    private final c e = new c();
    private int g = 1;

    @RequiresNonNull({"extractorOutput"})
    private void f() {
        if (this.n) {
            return;
        }
        this.f.p(new sd3.b(-9223372036854775807L));
        this.n = true;
    }

    private long g() {
        if (this.h) {
            return this.i + this.m;
        }
        if (this.e.d() == -9223372036854775807L) {
            return 0L;
        }
        return this.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ns0[] h() {
        return new ns0[]{new b()};
    }

    private cq2 i(os0 os0Var) throws IOException {
        if (this.l > this.d.b()) {
            cq2 cq2Var = this.d;
            cq2Var.Q(new byte[Math.max(cq2Var.b() * 2, this.l)], 0);
        } else {
            this.d.S(0);
        }
        this.d.R(this.l);
        os0Var.readFully(this.d.e(), 0, this.l);
        return this.d;
    }

    @RequiresNonNull({"extractorOutput"})
    private boolean j(os0 os0Var) throws IOException {
        if (!os0Var.f(this.f9429b.e(), 0, 9, true)) {
            return false;
        }
        this.f9429b.S(0);
        this.f9429b.T(4);
        int iF = this.f9429b.F();
        boolean z = (iF & 4) != 0;
        boolean z2 = (iF & 1) != 0;
        if (z && this.o == null) {
            this.o = new a(this.f.f(8, 1));
        }
        if (z2 && this.p == null) {
            this.p = new d(this.f.f(9, 2));
        }
        this.f.s();
        this.j = (this.f9429b.o() - 9) + 4;
        this.g = 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    @org.checkerframework.checker.nullness.qual.RequiresNonNull({"extractorOutput"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean k(defpackage.os0 r10) throws java.io.IOException {
        /*
            r9 = this;
            long r0 = r9.g()
            int r2 = r9.k
            r3 = 8
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = 1
            if (r2 != r3) goto L23
            com.google.android.exoplayer2.extractor.flv.a r3 = r9.o
            if (r3 == 0) goto L23
            r9.f()
            com.google.android.exoplayer2.extractor.flv.a r2 = r9.o
            cq2 r10 = r9.i(r10)
            boolean r10 = r2.a(r10, r0)
        L21:
            r0 = 1
            goto L75
        L23:
            r3 = 9
            if (r2 != r3) goto L39
            com.google.android.exoplayer2.extractor.flv.d r3 = r9.p
            if (r3 == 0) goto L39
            r9.f()
            com.google.android.exoplayer2.extractor.flv.d r2 = r9.p
            cq2 r10 = r9.i(r10)
            boolean r10 = r2.a(r10, r0)
            goto L21
        L39:
            r3 = 18
            if (r2 != r3) goto L6e
            boolean r2 = r9.n
            if (r2 != 0) goto L6e
            com.google.android.exoplayer2.extractor.flv.c r2 = r9.e
            cq2 r10 = r9.i(r10)
            boolean r10 = r2.a(r10, r0)
            com.google.android.exoplayer2.extractor.flv.c r0 = r9.e
            long r0 = r0.d()
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L21
            ps0 r2 = r9.f
            sk1 r3 = new sk1
            com.google.android.exoplayer2.extractor.flv.c r7 = r9.e
            long[] r7 = r7.e()
            com.google.android.exoplayer2.extractor.flv.c r8 = r9.e
            long[] r8 = r8.f()
            r3.<init>(r7, r8, r0)
            r2.p(r3)
            r9.n = r6
            goto L21
        L6e:
            int r0 = r9.l
            r10.m(r0)
            r10 = 0
            r0 = 0
        L75:
            boolean r1 = r9.h
            if (r1 != 0) goto L8f
            if (r10 == 0) goto L8f
            r9.h = r6
            com.google.android.exoplayer2.extractor.flv.c r10 = r9.e
            long r1 = r10.d()
            int r10 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r10 != 0) goto L8b
            long r1 = r9.m
            long r1 = -r1
            goto L8d
        L8b:
            r1 = 0
        L8d:
            r9.i = r1
        L8f:
            r10 = 4
            r9.j = r10
            r10 = 2
            r9.g = r10
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.flv.b.k(os0):boolean");
    }

    private boolean l(os0 os0Var) throws IOException {
        if (!os0Var.f(this.f9430c.e(), 0, 11, true)) {
            return false;
        }
        this.f9430c.S(0);
        this.k = this.f9430c.F();
        this.l = this.f9430c.I();
        this.m = this.f9430c.I();
        this.m = (((long) (this.f9430c.F() << 24)) | this.m) * 1000;
        this.f9430c.T(3);
        this.g = 4;
        return true;
    }

    private void m(os0 os0Var) throws IOException {
        os0Var.m(this.j);
        this.j = 0;
        this.g = 3;
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        if (j == 0) {
            this.g = 1;
            this.h = false;
        } else {
            this.g = 3;
        }
        this.j = 0;
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.f = ps0Var;
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        mf.i(this.f);
        while (true) {
            int i = this.g;
            if (i != 1) {
                if (i == 2) {
                    m(os0Var);
                } else if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                    if (k(os0Var)) {
                        return 0;
                    }
                } else if (!l(os0Var)) {
                    return -1;
                }
            } else if (!j(os0Var)) {
                return -1;
            }
        }
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) throws IOException {
        os0Var.o(this.f9428a.e(), 0, 3);
        this.f9428a.S(0);
        if (this.f9428a.I() != 4607062) {
            return false;
        }
        os0Var.o(this.f9428a.e(), 0, 2);
        this.f9428a.S(0);
        if ((this.f9428a.L() & 250) != 0) {
            return false;
        }
        os0Var.o(this.f9428a.e(), 0, 4);
        this.f9428a.S(0);
        int iO = this.f9428a.o();
        os0Var.e();
        os0Var.k(iO);
        os0Var.o(this.f9428a.e(), 0, 4);
        this.f9428a.S(0);
        return this.f9428a.o() == 0;
    }

    @Override // defpackage.ns0
    public void release() {
    }
}
