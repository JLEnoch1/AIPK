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
import defpackage.sk1;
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
    @RequiresNonNull({"extractorOutput"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean k(os0 os0Var) throws IOException {
        boolean zA;
        boolean z;
        long jG = g();
        int i = this.k;
        if (i == 8 && this.o != null) {
            f();
            zA = this.o.a(i(os0Var), jG);
        } else if (i == 9 && this.p != null) {
            f();
            zA = this.p.a(i(os0Var), jG);
        } else {
            if (i != 18 || this.n) {
                os0Var.m(this.l);
                zA = false;
                z = false;
                if (!this.h && zA) {
                    this.h = true;
                    this.i = this.e.d() != -9223372036854775807L ? -this.m : 0L;
                }
                this.j = 4;
                this.g = 2;
                return z;
            }
            zA = this.e.a(i(os0Var), jG);
            long jD = this.e.d();
            if (jD != -9223372036854775807L) {
                this.f.p(new sk1(this.e.e(), this.e.f(), jD));
                this.n = true;
            }
        }
        z = true;
        if (!this.h) {
            this.h = true;
            this.i = this.e.d() != -9223372036854775807L ? -this.m : 0L;
        }
        this.j = 4;
        this.g = 2;
        return z;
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
