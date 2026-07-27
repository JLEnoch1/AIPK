package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;
import defpackage.mf;
import defpackage.p54;
import defpackage.u5;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class ClippingMediaSource extends f0 {
    private final long m;
    private final long n;
    private final boolean o;
    private final boolean p;
    private final boolean q;
    private final ArrayList<b> r;
    private final h2.d s;

    @Nullable
    private a t;

    @Nullable
    private IllegalClippingException u;
    private long v;
    private long w;

    public static final class IllegalClippingException extends IOException {
        public static final int REASON_INVALID_PERIOD_COUNT = 0;
        public static final int REASON_NOT_SEEKABLE_TO_START = 1;
        public static final int REASON_START_EXCEEDS_END = 2;
        public final int reason;

        public IllegalClippingException(int i) {
            super("Illegal clipping: " + getReasonDescription(i));
            this.reason = i;
        }

        private static String getReasonDescription(int i) {
            return i != 0 ? i != 1 ? i != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
        }
    }

    private static final class a extends j {
        private final long g;
        private final long h;
        private final long i;
        private final boolean j;

        public a(h2 h2Var, long j, long j2) throws IllegalClippingException {
            super(h2Var);
            boolean z = false;
            if (h2Var.m() != 1) {
                throw new IllegalClippingException(0);
            }
            h2.d dVarR = h2Var.r(0, new h2.d());
            long jMax = Math.max(0L, j);
            if (!dVarR.l && jMax != 0 && !dVarR.h) {
                throw new IllegalClippingException(1);
            }
            long jMax2 = j2 == Long.MIN_VALUE ? dVarR.n : Math.max(0L, j2);
            long j3 = dVarR.n;
            if (j3 != -9223372036854775807L) {
                jMax2 = jMax2 > j3 ? j3 : jMax2;
                if (jMax > jMax2) {
                    throw new IllegalClippingException(2);
                }
            }
            this.g = jMax;
            this.h = jMax2;
            this.i = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (dVarR.i && (jMax2 == -9223372036854775807L || (j3 != -9223372036854775807L && jMax2 == j3))) {
                z = true;
            }
            this.j = z;
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.h2
        public h2.b k(int i, h2.b bVar, boolean z) {
            this.f.k(0, bVar, z);
            long jQ = bVar.q() - this.g;
            long j = this.i;
            return bVar.u(bVar.f9458a, bVar.f9459b, 0, j == -9223372036854775807L ? -9223372036854775807L : j - jQ, jQ);
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.h2
        public h2.d s(int i, h2.d dVar, long j) {
            this.f.s(0, dVar, 0L);
            long j2 = dVar.q;
            long j3 = this.g;
            dVar.q = j2 + j3;
            dVar.n = this.i;
            dVar.i = this.j;
            long j4 = dVar.m;
            if (j4 != -9223372036854775807L) {
                long jMax = Math.max(j4, j3);
                dVar.m = jMax;
                long j5 = this.h;
                if (j5 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j5);
                }
                dVar.m = jMax - this.g;
            }
            long jI1 = p54.i1(this.g);
            long j6 = dVar.e;
            if (j6 != -9223372036854775807L) {
                dVar.e = j6 + jI1;
            }
            long j7 = dVar.f;
            if (j7 != -9223372036854775807L) {
                dVar.f = j7 + jI1;
            }
            return dVar;
        }
    }

    public ClippingMediaSource(o oVar, long j, long j2, boolean z, boolean z2, boolean z3) {
        super((o) mf.e(oVar));
        mf.a(j >= 0);
        this.m = j;
        this.n = j2;
        this.o = z;
        this.p = z2;
        this.q = z3;
        this.r = new ArrayList<>();
        this.s = new h2.d();
    }

    private void V(h2 h2Var) {
        long j;
        long j2;
        h2Var.r(0, this.s);
        long jG = this.s.g();
        if (this.t == null || this.r.isEmpty() || this.p) {
            long j3 = this.m;
            long j4 = this.n;
            if (this.q) {
                long jE = this.s.e();
                j3 += jE;
                j4 += jE;
            }
            this.v = jG + j3;
            this.w = this.n != Long.MIN_VALUE ? jG + j4 : Long.MIN_VALUE;
            int size = this.r.size();
            for (int i = 0; i < size; i++) {
                this.r.get(i).v(this.v, this.w);
            }
            j = j3;
            j2 = j4;
        } else {
            long j5 = this.v - jG;
            j2 = this.n != Long.MIN_VALUE ? this.w - jG : Long.MIN_VALUE;
            j = j5;
        }
        try {
            a aVar = new a(h2Var, j, j2);
            this.t = aVar;
            C(aVar);
        } catch (IllegalClippingException e) {
            this.u = e;
            for (int i2 = 0; i2 < this.r.size(); i2++) {
                this.r.get(i2).q(this.u);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    protected void D() {
        super.D();
        this.u = null;
        this.t = null;
    }

    @Override // com.google.android.exoplayer2.source.f0
    protected void R(h2 h2Var) {
        if (this.u != null) {
            return;
        }
        V(h2Var);
    }

    @Override // com.google.android.exoplayer2.source.o
    public n e(o.b bVar, u5 u5Var, long j) {
        b bVar2 = new b(this.k.e(bVar, u5Var, j), this.o, this.v, this.w);
        this.r.add(bVar2);
        return bVar2;
    }

    @Override // com.google.android.exoplayer2.source.o
    public void f(n nVar) {
        mf.g(this.r.remove(nVar));
        this.k.f(((b) nVar).f9691a);
        if (!this.r.isEmpty() || this.p) {
            return;
        }
        V(((a) mf.e(this.t)).f);
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.o
    public void n() throws IOException {
        IllegalClippingException illegalClippingException = this.u;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.n();
    }
}
