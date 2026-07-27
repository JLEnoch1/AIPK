package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import b2.f;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.k0;
import com.google.android.exoplayer2.util.m0;
import com.google.common.collect.y;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import n1.a;

/* JADX INFO: loaded from: classes.dex */
final class j extends y1.m {
    private static final AtomicInteger J = new AtomicInteger();
    private final boolean A;
    private k B;
    private q C;
    private int D;
    private boolean E;
    private volatile boolean F;
    private boolean G;
    private y H;
    private boolean I;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4421k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4422l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f4423m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f4424n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final q2.l f4425o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final q2.o f4426p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final k f4427q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f4428r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f4429s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final k0 f4430t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final h f4431u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List f4432v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.k f4433w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final s1.h f4434x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f4435y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final boolean f4436z;

    private j(h hVar, q2.l lVar, q2.o oVar, s0 s0Var, boolean z5, q2.l lVar2, q2.o oVar2, boolean z6, Uri uri, List list, int i6, Object obj, long j6, long j7, long j8, int i7, boolean z7, boolean z8, k0 k0Var, com.google.android.exoplayer2.drm.k kVar, k kVar2, s1.h hVar2, com.google.android.exoplayer2.util.y yVar, boolean z9) {
        super(lVar, oVar, s0Var, i6, obj, j6, j7, j8);
        this.f4436z = z5;
        this.f4422l = i7;
        this.f4426p = oVar2;
        this.f4425o = lVar2;
        this.E = oVar2 != null;
        this.A = z6;
        this.f4423m = uri;
        this.f4428r = z8;
        this.f4430t = k0Var;
        this.f4429s = z7;
        this.f4431u = hVar;
        this.f4432v = list;
        this.f4433w = kVar;
        this.f4427q = kVar2;
        this.f4434x = hVar2;
        this.f4435y = yVar;
        this.f4424n = z9;
        this.H = y.of();
        this.f4421k = J.getAndIncrement();
    }

    private static q2.l i(q2.l lVar, byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return lVar;
        }
        com.google.android.exoplayer2.util.a.e(bArr2);
        return new a(lVar, bArr, bArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static j j(h hVar, q2.l lVar, s0 s0Var, long j6, b2.f fVar, int i6, Uri uri, List list, int i7, Object obj, boolean z5, t tVar, j jVar, byte[] bArr, byte[] bArr2) {
        boolean z6;
        q2.l lVarI;
        boolean z7;
        q2.o oVar;
        s1.h hVar2;
        com.google.android.exoplayer2.util.y yVar;
        k kVar;
        boolean z8;
        s1.h hVar3;
        com.google.android.exoplayer2.util.y yVar2;
        boolean z9;
        f.a aVar = (f.a) fVar.f3099o.get(i6);
        q2.o oVar2 = new q2.o(m0.d(fVar.f3113a, aVar.f3101a), aVar.f3110l, aVar.f3111m);
        boolean z10 = bArr != null;
        q2.l lVarI2 = i(lVar, bArr, z10 ? l((String) com.google.android.exoplayer2.util.a.e(aVar.f3109k)) : null);
        f.a aVar2 = aVar.f3102b;
        if (aVar2 != null) {
            boolean z11 = bArr2 != null;
            byte[] bArrL = z11 ? l((String) com.google.android.exoplayer2.util.a.e(aVar2.f3109k)) : null;
            z6 = z10;
            q2.o oVar3 = new q2.o(m0.d(fVar.f3113a, aVar2.f3101a), aVar2.f3110l, aVar2.f3111m);
            lVarI = i(lVar, bArr2, bArrL);
            z7 = z11;
            oVar = oVar3;
        } else {
            z6 = z10;
            lVarI = null;
            z7 = false;
            oVar = null;
        }
        long j7 = j6 + aVar.f3106f;
        long j8 = j7 + aVar.f3103c;
        int i8 = fVar.f3092h + aVar.f3105e;
        if (jVar != null) {
            boolean z12 = uri.equals(jVar.f4423m) && jVar.G;
            s1.h hVar4 = jVar.f4434x;
            com.google.android.exoplayer2.util.y yVar3 = jVar.f4435y;
            if (z12) {
                hVar3 = hVar4;
                yVar2 = yVar3;
            } else {
                if (fVar.f3115c) {
                    hVar3 = hVar4;
                    yVar2 = yVar3;
                    if (j7 >= jVar.f14700h) {
                    }
                    boolean z13 = !z9;
                    kVar = (z12 && !jVar.I && jVar.f4422l == i8) ? jVar.B : null;
                    hVar2 = hVar3;
                    z8 = z13;
                    yVar = yVar2;
                } else {
                    hVar3 = hVar4;
                    yVar2 = yVar3;
                }
                z9 = false;
                boolean z132 = !z9;
                if (z12) {
                    hVar2 = hVar3;
                    z8 = z132;
                    yVar = yVar2;
                }
            }
            z9 = true;
            boolean z1322 = !z9;
            if (z12) {
            }
        } else {
            hVar2 = new s1.h();
            yVar = new com.google.android.exoplayer2.util.y(10);
            kVar = null;
            z8 = false;
        }
        return new j(hVar, lVarI2, oVar2, s0Var, z6, lVarI, oVar, z7, uri, list, i7, obj, j7, j8, fVar.f3093i + ((long) i6), i8, aVar.f3112n, z5, tVar.a(i8), aVar.f3107g, kVar, hVar2, yVar, z8);
    }

    private void k(q2.l lVar, q2.o oVar, boolean z5) {
        q2.o oVarE;
        if (z5) {
            z = this.D != 0;
            oVarE = oVar;
        } else {
            oVarE = oVar.e(this.D);
        }
        try {
            c1.f fVarS = s(lVar, oVarE);
            if (z) {
                fVarS.h(this.D);
            }
            while (!this.F && this.B.b(fVarS)) {
                try {
                } finally {
                    this.D = (int) (fVarS.p() - oVar.f13028g);
                }
            }
        } finally {
            com.google.android.exoplayer2.util.s0.o(lVar);
        }
    }

    private static byte[] l(String str) {
        if (com.google.android.exoplayer2.util.s0.S0(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    private void p() throws InterruptedIOException {
        if (!this.f4428r) {
            try {
                this.f4430t.k();
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            }
        } else if (this.f4430t.c() == Long.MAX_VALUE) {
            this.f4430t.h(this.f14699g);
        }
        k(this.f14701i, this.f14694b, this.f4436z);
    }

    private void q() {
        if (this.E) {
            com.google.android.exoplayer2.util.a.e(this.f4425o);
            com.google.android.exoplayer2.util.a.e(this.f4426p);
            k(this.f4425o, this.f4426p, this.A);
            this.D = 0;
            this.E = false;
        }
    }

    private long r(c1.j jVar) {
        jVar.g();
        try {
            jVar.n(this.f4435y.c(), 0, 10);
            this.f4435y.I(10);
        } catch (EOFException unused) {
        }
        if (this.f4435y.D() != 4801587) {
            return -9223372036854775807L;
        }
        this.f4435y.N(3);
        int iZ = this.f4435y.z();
        int i6 = iZ + 10;
        if (i6 > this.f4435y.b()) {
            byte[] bArrC = this.f4435y.c();
            this.f4435y.I(i6);
            System.arraycopy(bArrC, 0, this.f4435y.c(), 0, 10);
        }
        jVar.n(this.f4435y.c(), 10, iZ);
        n1.a aVarE = this.f4434x.e(this.f4435y.c(), iZ);
        if (aVarE == null) {
            return -9223372036854775807L;
        }
        int iH = aVarE.h();
        for (int i7 = 0; i7 < iH; i7++) {
            a.b bVarG = aVarE.g(i7);
            if (bVarG instanceof s1.l) {
                s1.l lVar = (s1.l) bVarG;
                if ("com.apple.streaming.transportStreamTimestamp".equals(lVar.f13428b)) {
                    System.arraycopy(lVar.f13429c, 0, this.f4435y.c(), 0, 8);
                    this.f4435y.I(8);
                    return this.f4435y.t() & 8589934591L;
                }
            }
        }
        return -9223372036854775807L;
    }

    private c1.f s(q2.l lVar, q2.o oVar) {
        q qVar;
        long jB;
        c1.f fVar = new c1.f(lVar, oVar.f13028g, lVar.b(oVar));
        if (this.B == null) {
            long jR = r(fVar);
            fVar.g();
            k kVar = this.f4427q;
            k kVarF = kVar != null ? kVar.f() : this.f4431u.a(oVar.f13022a, this.f14696d, this.f4432v, this.f4430t, lVar.f(), fVar);
            this.B = kVarF;
            if (kVarF.d()) {
                qVar = this.C;
                jB = jR != -9223372036854775807L ? this.f4430t.b(jR) : this.f14699g;
            } else {
                qVar = this.C;
                jB = 0;
            }
            qVar.l0(jB);
            this.C.Y();
            this.B.c(this.C);
        }
        this.C.i0(this.f4433w);
        return fVar;
    }

    @Override // q2.d0.e
    public void a() throws InterruptedIOException {
        k kVar;
        com.google.android.exoplayer2.util.a.e(this.C);
        if (this.B == null && (kVar = this.f4427q) != null && kVar.e()) {
            this.B = this.f4427q;
            this.E = false;
        }
        q();
        if (this.F) {
            return;
        }
        if (!this.f4429s) {
            p();
        }
        this.G = !this.F;
    }

    @Override // q2.d0.e
    public void c() {
        this.F = true;
    }

    @Override // y1.m
    public boolean h() {
        return this.G;
    }

    public int m(int i6) {
        com.google.android.exoplayer2.util.a.g(!this.f4424n);
        if (i6 >= this.H.size()) {
            return 0;
        }
        return ((Integer) this.H.get(i6)).intValue();
    }

    public void n(q qVar, y yVar) {
        this.C = qVar;
        this.H = yVar;
    }

    public void o() {
        this.I = true;
    }
}
