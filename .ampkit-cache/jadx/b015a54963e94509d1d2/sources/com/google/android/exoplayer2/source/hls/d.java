package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.hls.b;
import com.google.android.exoplayer2.source.hls.playlist.d;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import defpackage.a80;
import defpackage.cq2;
import defpackage.g22;
import defpackage.ih1;
import defpackage.lf;
import defpackage.mf;
import defpackage.os0;
import defpackage.q44;
import defpackage.qd1;
import defpackage.qx2;
import defpackage.rd1;
import defpackage.te0;
import defpackage.wx3;
import defpackage.x70;
import defpackage.xx3;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
final class d extends g22 {
    private static final AtomicInteger M = new AtomicInteger();
    private final boolean A;
    private final boolean B;
    private final qx2 C;
    private rd1 D;
    private i E;
    private int F;
    private boolean G;
    private volatile boolean H;
    private boolean I;
    private ImmutableList<Integer> J;
    private boolean K;
    private boolean L;
    public final int k;
    public final int l;
    public final Uri m;
    public final boolean n;
    public final int o;

    @Nullable
    private final x70 p;

    @Nullable
    private final com.google.android.exoplayer2.upstream.a q;

    @Nullable
    private final rd1 r;
    private final boolean s;
    private final boolean t;
    private final wx3 u;
    private final qd1 v;

    @Nullable
    private final List<v0> w;

    @Nullable
    private final DrmInitData x;
    private final ih1 y;
    private final cq2 z;

    private d(qd1 qd1Var, x70 x70Var, com.google.android.exoplayer2.upstream.a aVar, v0 v0Var, boolean z, @Nullable x70 x70Var2, @Nullable com.google.android.exoplayer2.upstream.a aVar2, boolean z2, Uri uri, @Nullable List<v0> list, int i, @Nullable Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, wx3 wx3Var, @Nullable DrmInitData drmInitData, @Nullable rd1 rd1Var, ih1 ih1Var, cq2 cq2Var, boolean z6, qx2 qx2Var) {
        super(x70Var, aVar, v0Var, i, obj, j, j2, j3);
        this.A = z;
        this.o = i2;
        this.L = z3;
        this.l = i3;
        this.q = aVar2;
        this.p = x70Var2;
        this.G = aVar2 != null;
        this.B = z2;
        this.m = uri;
        this.s = z5;
        this.u = wx3Var;
        this.t = z4;
        this.v = qd1Var;
        this.w = list;
        this.x = drmInitData;
        this.r = rd1Var;
        this.y = ih1Var;
        this.z = cq2Var;
        this.n = z6;
        this.C = qx2Var;
        this.J = ImmutableList.of();
        this.k = M.getAndIncrement();
    }

    private static x70 i(x70 x70Var, @Nullable byte[] bArr, @Nullable byte[] bArr2) {
        if (bArr == null) {
            return x70Var;
        }
        mf.e(bArr2);
        return new a(x70Var, bArr, bArr2);
    }

    public static d j(qd1 qd1Var, x70 x70Var, v0 v0Var, long j, com.google.android.exoplayer2.source.hls.playlist.d dVar, b.e eVar, Uri uri, @Nullable List<v0> list, int i, @Nullable Object obj, boolean z, xx3 xx3Var, @Nullable d dVar2, @Nullable byte[] bArr, @Nullable byte[] bArr2, boolean z2, qx2 qx2Var) {
        boolean z3;
        x70 x70VarI;
        com.google.android.exoplayer2.upstream.a aVar;
        boolean z4;
        ih1 ih1Var;
        cq2 cq2Var;
        rd1 rd1Var;
        d.e eVar2 = eVar.f9781a;
        com.google.android.exoplayer2.upstream.a aVarA = new a.b().i(q44.e(dVar.f26154a, eVar2.f9820a)).h(eVar2.i).g(eVar2.j).b(eVar.d ? 8 : 0).a();
        boolean z5 = bArr != null;
        x70 x70VarI2 = i(x70Var, bArr, z5 ? l((String) mf.e(eVar2.h)) : null);
        d.C0431d c0431d = eVar2.f9821b;
        if (c0431d != null) {
            boolean z6 = bArr2 != null;
            byte[] bArrL = z6 ? l((String) mf.e(c0431d.h)) : null;
            z3 = z5;
            aVar = new com.google.android.exoplayer2.upstream.a(q44.e(dVar.f26154a, c0431d.f9820a), c0431d.i, c0431d.j);
            x70VarI = i(x70Var, bArr2, bArrL);
            z4 = z6;
        } else {
            z3 = z5;
            x70VarI = null;
            aVar = null;
            z4 = false;
        }
        long j2 = j + eVar2.e;
        long j3 = j2 + eVar2.f9822c;
        int i2 = dVar.j + eVar2.d;
        if (dVar2 != null) {
            com.google.android.exoplayer2.upstream.a aVar2 = dVar2.q;
            boolean z7 = aVar == aVar2 || (aVar != null && aVar2 != null && aVar.f10131a.equals(aVar2.f10131a) && aVar.g == dVar2.q.g);
            boolean z8 = uri.equals(dVar2.m) && dVar2.I;
            ih1Var = dVar2.y;
            cq2Var = dVar2.z;
            rd1Var = (z7 && z8 && !dVar2.K && dVar2.l == i2) ? dVar2.D : null;
        } else {
            ih1Var = new ih1();
            cq2Var = new cq2(10);
            rd1Var = null;
        }
        return new d(qd1Var, x70VarI2, aVarA, v0Var, z3, x70VarI, aVar, z4, uri, list, i, obj, j2, j3, eVar.f9782b, eVar.f9783c, !eVar.d, i2, eVar2.k, z, xx3Var.a(i2), eVar2.f, rd1Var, ih1Var, cq2Var, z2, qx2Var);
    }

    @RequiresNonNull({"output"})
    private void k(x70 x70Var, com.google.android.exoplayer2.upstream.a aVar, boolean z, boolean z2) throws IOException {
        com.google.android.exoplayer2.upstream.a aVarE;
        long position;
        long j;
        if (z) {
            z = this.F != 0;
            aVarE = aVar;
        } else {
            aVarE = aVar.e(this.F);
        }
        try {
            te0 te0VarU = u(x70Var, aVarE, z2);
            if (z) {
                te0VarU.m(this.F);
            }
            while (!this.H && this.D.a(te0VarU)) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.e & 16384) == 0) {
                            throw e;
                        }
                        this.D.b();
                        position = te0VarU.getPosition();
                        j = aVar.g;
                    }
                } catch (Throwable th) {
                    this.F = (int) (te0VarU.getPosition() - aVar.g);
                    throw th;
                }
            }
            position = te0VarU.getPosition();
            j = aVar.g;
            this.F = (int) (position - j);
        } finally {
            a80.a(x70Var);
        }
    }

    private static byte[] l(String str) {
        if (lf.e(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    private static boolean p(b.e eVar, com.google.android.exoplayer2.source.hls.playlist.d dVar) {
        d.e eVar2 = eVar.f9781a;
        return eVar2 instanceof d.b ? ((d.b) eVar2).l || (eVar.f9783c == 0 && dVar.f26156c) : dVar.f26156c;
    }

    @RequiresNonNull({"output"})
    private void r() throws IOException {
        k(this.i, this.f25727b, this.A, true);
    }

    @RequiresNonNull({"output"})
    private void s() throws IOException {
        if (this.G) {
            mf.e(this.p);
            mf.e(this.q);
            k(this.p, this.q, this.B, false);
            this.F = 0;
            this.G = false;
        }
    }

    private long t(os0 os0Var) throws IOException {
        os0Var.e();
        try {
            this.z.O(10);
            os0Var.o(this.z.e(), 0, 10);
        } catch (EOFException unused) {
        }
        if (this.z.I() != 4801587) {
            return -9223372036854775807L;
        }
        this.z.T(3);
        int iE = this.z.E();
        int i = iE + 10;
        if (i > this.z.b()) {
            byte[] bArrE = this.z.e();
            this.z.O(i);
            System.arraycopy(bArrE, 0, this.z.e(), 0, 10);
        }
        os0Var.o(this.z.e(), 10, iE);
        Metadata metadataE = this.y.e(this.z.e(), iE);
        if (metadataE == null) {
            return -9223372036854775807L;
        }
        int iE2 = metadataE.e();
        for (int i2 = 0; i2 < iE2; i2++) {
            Metadata.Entry entryD = metadataE.d(i2);
            if (entryD instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) entryD;
                if ("com.apple.streaming.transportStreamTimestamp".equals(privFrame.f9597b)) {
                    System.arraycopy(privFrame.f9598c, 0, this.z.e(), 0, 8);
                    this.z.S(0);
                    this.z.R(8);
                    return this.z.y() & 8589934591L;
                }
            }
        }
        return -9223372036854775807L;
    }

    @EnsuresNonNull({"extractor"})
    @RequiresNonNull({"output"})
    private te0 u(x70 x70Var, com.google.android.exoplayer2.upstream.a aVar, boolean z) throws IOException {
        long jA = x70Var.a(aVar);
        if (z) {
            try {
                this.u.h(this.s, this.g);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            }
        }
        te0 te0Var = new te0(x70Var, aVar.g, jA);
        if (this.D == null) {
            long jT = t(te0Var);
            te0Var.e();
            rd1 rd1Var = this.r;
            rd1 rd1VarF = rd1Var != null ? rd1Var.f() : this.v.a(aVar.f10131a, this.d, this.w, this.u, x70Var.d(), te0Var, this.C);
            this.D = rd1VarF;
            if (rd1VarF.e()) {
                this.E.n0(jT != -9223372036854775807L ? this.u.b(jT) : this.g);
            } else {
                this.E.n0(0L);
            }
            this.E.Z();
            this.D.c(this.E);
        }
        this.E.k0(this.x);
        return te0Var;
    }

    public static boolean w(@Nullable d dVar, Uri uri, com.google.android.exoplayer2.source.hls.playlist.d dVar2, b.e eVar, long j) {
        if (dVar == null) {
            return false;
        }
        if (uri.equals(dVar.m) && dVar.I) {
            return false;
        }
        return !p(eVar, dVar2) || j + eVar.f9781a.e < dVar.h;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void a() throws IOException {
        rd1 rd1Var;
        mf.e(this.E);
        if (this.D == null && (rd1Var = this.r) != null && rd1Var.d()) {
            this.D = this.r;
            this.G = false;
        }
        s();
        if (this.H) {
            return;
        }
        if (!this.t) {
            r();
        }
        this.I = !this.H;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void c() {
        this.H = true;
    }

    @Override // defpackage.g22
    public boolean h() {
        return this.I;
    }

    public int m(int i) {
        mf.g(!this.n);
        if (i >= this.J.size()) {
            return 0;
        }
        return this.J.get(i).intValue();
    }

    public void n(i iVar, ImmutableList<Integer> immutableList) {
        this.E = iVar;
        this.J = immutableList;
    }

    public void o() {
        this.K = true;
    }

    public boolean q() {
        return this.L;
    }

    public void v() {
        this.L = true;
    }
}
