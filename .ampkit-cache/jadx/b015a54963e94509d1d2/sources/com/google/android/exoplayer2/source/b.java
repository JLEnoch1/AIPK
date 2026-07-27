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
    */
    public long j(bs0[] bs0VarArr, boolean[] zArr, nb3[] nb3VarArr, boolean[] zArr2, long j) {
        long j2;
        boolean z;
        this.f9693c = new a[nb3VarArr.length];
        nb3[] nb3VarArr2 = new nb3[nb3VarArr.length];
        int i = 0;
        while (true) {
            nb3 nb3Var = null;
            if (i >= nb3VarArr.length) {
                break;
            }
            a[] aVarArr = this.f9693c;
            a aVar = (a) nb3VarArr[i];
            aVarArr[i] = aVar;
            if (aVar != null) {
                nb3Var = aVar.f9694a;
            }
            nb3VarArr2[i] = nb3Var;
            i++;
        }
        long j3 = this.f9691a.j(bs0VarArr, zArr, nb3VarArr2, zArr2, j);
        if (o()) {
            long j4 = this.e;
            j2 = (j == j4 && s(j4, bs0VarArr)) ? j3 : -9223372036854775807L;
        }
        this.d = j2;
        if (j3 == j) {
            z = true;
        } else {
            if (j3 >= this.e) {
                long j5 = this.f;
                if (j5 == Long.MIN_VALUE || j3 <= j5) {
                }
            }
            z = false;
        }
        mf.g(z);
        for (int i2 = 0; i2 < nb3VarArr.length; i2++) {
            nb3 nb3Var2 = nb3VarArr2[i2];
            if (nb3Var2 == null) {
                this.f9693c[i2] = null;
            } else {
                a[] aVarArr2 = this.f9693c;
                a aVar2 = aVarArr2[i2];
                if (aVar2 == null || aVar2.f9694a != nb3Var2) {
                    aVarArr2[i2] = new a(nb3Var2);
                }
            }
            nb3VarArr[i2] = this.f9693c[i2];
        }
        return j3;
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
    */
    public long l(long j) {
        this.d = -9223372036854775807L;
        boolean z = false;
        for (a aVar : this.f9693c) {
            if (aVar != null) {
                aVar.b();
            }
        }
        long jL = this.f9691a.l(j);
        if (jL == j) {
            z = true;
        } else if (jL >= this.e) {
            long j2 = this.f;
            if (j2 == Long.MIN_VALUE || jL <= j2) {
            }
        }
        mf.g(z);
        return jL;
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
