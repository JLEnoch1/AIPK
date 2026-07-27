package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.ClippingMediaSource;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.v0;
import defpackage.bs0;
import defpackage.eb2;
import defpackage.mf;
import defpackage.nb3;
import defpackage.p54;
import defpackage.td3;
import defpackage.w11;
import defpackage.zy3;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements n, n.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f9691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private n.a f9692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a[] f9693c = new a[0];
    private long d;
    long e;
    long f;

    @Nullable
    private ClippingMediaSource.IllegalClippingException g;

    private final class a implements nb3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final nb3 f9694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f9695b;

        public a(nb3 nb3Var) {
            this.f9694a = nb3Var;
        }

        @Override // defpackage.nb3
        public void a() throws IOException {
            this.f9694a.a();
        }

        public void b() {
            this.f9695b = false;
        }

        @Override // defpackage.nb3
        public int f(w11 w11Var, DecoderInputBuffer decoderInputBuffer, int i) {
            if (b.this.o()) {
                return -3;
            }
            if (this.f9695b) {
                decoderInputBuffer.o(4);
                return -4;
            }
            int iF = this.f9694a.f(w11Var, decoderInputBuffer, i);
            if (iF == -5) {
                v0 v0Var = (v0) mf.e(w11Var.f27270b);
                int i2 = v0Var.B;
                if (i2 != 0 || v0Var.C != 0) {
                    b bVar = b.this;
                    if (bVar.e != 0) {
                        i2 = 0;
                    }
                    w11Var.f27270b = v0Var.b().P(i2).Q(bVar.f == Long.MIN_VALUE ? v0Var.C : 0).G();
                }
                return -5;
            }
            b bVar2 = b.this;
            long j = bVar2.f;
            if (j == Long.MIN_VALUE || ((iF != -4 || decoderInputBuffer.e < j) && !(iF == -3 && bVar2.g() == Long.MIN_VALUE && !decoderInputBuffer.d))) {
                return iF;
            }
            decoderInputBuffer.g();
            decoderInputBuffer.o(4);
            this.f9695b = true;
            return -4;
        }

        @Override // defpackage.nb3
        public boolean isReady() {
            return !b.this.o() && this.f9694a.isReady();
        }

        @Override // defpackage.nb3
        public int p(long j) {
            if (b.this.o()) {
                return -3;
            }
            return this.f9694a.p(j);
        }
    }

    public b(n nVar, boolean z, long j, long j2) {
        this.f9691a = nVar;
        this.d = z ? j : -9223372036854775807L;
        this.e = j;
        this.f = j2;
    }

    private td3 a(long j, td3 td3Var) {
        long jR = p54.r(td3Var.f26468a, 0L, j - this.e);
        long j2 = td3Var.f26469b;
        long j3 = this.f;
        long jR2 = p54.r(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (jR == td3Var.f26468a && jR2 == td3Var.f26469b) ? td3Var : new td3(jR, jR2);
    }

    private static boolean s(long j, bs0[] bs0VarArr) {
        if (j != 0) {
            for (bs0 bs0Var : bs0VarArr) {
                if (bs0Var != null) {
                    v0 v0VarS = bs0Var.s();
                    if (!eb2.a(v0VarS.l, v0VarS.i)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean b() {
        return this.f9691a.b();
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long c() {
        long jC = this.f9691a.c();
        if (jC != Long.MIN_VALUE) {
            long j = this.f;
            if (j == Long.MIN_VALUE || jC < j) {
                return jC;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long d(long j, td3 td3Var) {
        long j2 = this.e;
        if (j == j2) {
            return j2;
        }
        return this.f9691a.d(j, a(j, td3Var));
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean e(long j) {
        return this.f9691a.e(j);
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long g() {
        long jG = this.f9691a.g();
        if (jG != Long.MIN_VALUE) {
            long j = this.f;
            if (j == Long.MIN_VALUE || jG < j) {
                return jG;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public void h(long j) {
        this.f9691a.h(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    @Override // com.google.android.exoplayer2.source.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long j(defpackage.bs0[] r13, boolean[] r14, defpackage.nb3[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            com.google.android.exoplayer2.source.b$a[] r2 = new com.google.android.exoplayer2.source.b.a[r2]
            r0.f9693c = r2
            int r2 = r1.length
            nb3[] r9 = new defpackage.nb3[r2]
            r10 = 0
            r2 = 0
        Lc:
            int r3 = r1.length
            r11 = 0
            if (r2 >= r3) goto L21
            com.google.android.exoplayer2.source.b$a[] r3 = r0.f9693c
            r4 = r1[r2]
            com.google.android.exoplayer2.source.b$a r4 = (com.google.android.exoplayer2.source.b.a) r4
            r3[r2] = r4
            if (r4 == 0) goto L1c
            nb3 r11 = r4.f9694a
        L1c:
            r9[r2] = r11
            int r2 = r2 + 1
            goto Lc
        L21:
            com.google.android.exoplayer2.source.n r2 = r0.f9691a
            r3 = r13
            r4 = r14
            r5 = r9
            r6 = r16
            r7 = r17
            long r2 = r2.j(r3, r4, r5, r6, r7)
            boolean r4 = r12.o()
            if (r4 == 0) goto L43
            long r4 = r0.e
            int r6 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r6 != 0) goto L43
            r6 = r13
            boolean r4 = s(r4, r13)
            if (r4 == 0) goto L43
            r4 = r2
            goto L48
        L43:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L48:
            r0.d = r4
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 == 0) goto L63
            long r4 = r0.e
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L61
            long r4 = r0.f
            r6 = -9223372036854775808
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 == 0) goto L63
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L61
            goto L63
        L61:
            r4 = 0
            goto L64
        L63:
            r4 = 1
        L64:
            defpackage.mf.g(r4)
        L67:
            int r4 = r1.length
            if (r10 >= r4) goto L8d
            r4 = r9[r10]
            if (r4 != 0) goto L73
            com.google.android.exoplayer2.source.b$a[] r4 = r0.f9693c
            r4[r10] = r11
            goto L84
        L73:
            com.google.android.exoplayer2.source.b$a[] r5 = r0.f9693c
            r6 = r5[r10]
            if (r6 == 0) goto L7d
            nb3 r6 = r6.f9694a
            if (r6 == r4) goto L84
        L7d:
            com.google.android.exoplayer2.source.b$a r6 = new com.google.android.exoplayer2.source.b$a
            r6.<init>(r4)
            r5[r10] = r6
        L84:
            com.google.android.exoplayer2.source.b$a[] r4 = r0.f9693c
            r4 = r4[r10]
            r1[r10] = r4
            int r10 = r10 + 1
            goto L67
        L8d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.b.j(bs0[], boolean[], nb3[], boolean[], long):long");
    }

    @Override // com.google.android.exoplayer2.source.n.a
    public void k(n nVar) {
        if (this.g != null) {
            return;
        }
        ((n.a) mf.e(this.f9692b)).k(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // com.google.android.exoplayer2.source.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long l(long r7) {
        /*
            r6 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.d = r0
            com.google.android.exoplayer2.source.b$a[] r0 = r6.f9693c
            int r1 = r0.length
            r2 = 0
            r3 = 0
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.b()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            com.google.android.exoplayer2.source.n r0 = r6.f9691a
            long r0 = r0.l(r7)
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 == 0) goto L34
            long r7 = r6.e
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 < 0) goto L35
            long r7 = r6.f
            r3 = -9223372036854775808
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L34
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 > 0) goto L35
        L34:
            r2 = 1
        L35:
            defpackage.mf.g(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.b.l(long):long");
    }

    @Override // com.google.android.exoplayer2.source.n
    public long m() {
        if (o()) {
            long j = this.d;
            this.d = -9223372036854775807L;
            long jM = m();
            return jM != -9223372036854775807L ? jM : j;
        }
        long jM2 = this.f9691a.m();
        if (jM2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z = true;
        mf.g(jM2 >= this.e);
        long j2 = this.f;
        if (j2 != Long.MIN_VALUE && jM2 > j2) {
            z = false;
        }
        mf.g(z);
        return jM2;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void n(n.a aVar, long j) {
        this.f9692b = aVar;
        this.f9691a.n(this, j);
    }

    boolean o() {
        return this.d != -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.b0.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void f(n nVar) {
        ((n.a) mf.e(this.f9692b)).f(this);
    }

    public void q(ClippingMediaSource.IllegalClippingException illegalClippingException) {
        this.g = illegalClippingException;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void r() throws IOException {
        ClippingMediaSource.IllegalClippingException illegalClippingException = this.g;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        this.f9691a.r();
    }

    @Override // com.google.android.exoplayer2.source.n
    public zy3 t() {
        return this.f9691a.t();
    }

    @Override // com.google.android.exoplayer2.source.n
    public void u(long j, boolean z) {
        this.f9691a.u(j, z);
    }

    public void v(long j, long j2) {
        this.e = j;
        this.f = j2;
    }
}
