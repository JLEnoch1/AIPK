package com.google.android.exoplayer2.source.dash;

import android.os.SystemClock;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.dash.a;
import com.google.android.exoplayer2.source.dash.e;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.v0;
import defpackage.al1;
import defpackage.bs0;
import defpackage.d5;
import defpackage.e70;
import defpackage.fm3;
import defpackage.g22;
import defpackage.h22;
import defpackage.i70;
import defpackage.j70;
import defpackage.k70;
import defpackage.kl;
import defpackage.l63;
import defpackage.ml;
import defpackage.p54;
import defpackage.qw;
import defpackage.qx2;
import defpackage.rq;
import defpackage.rw;
import defpackage.sw;
import defpackage.td3;
import defpackage.tw;
import defpackage.uv1;
import defpackage.w33;
import defpackage.x20;
import defpackage.x70;
import defpackage.xk;
import defpackage.xz3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class c implements com.google.android.exoplayer2.source.dash.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final uv1 f9732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ml f9733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f9734c;
    private final int d;
    private final x70 e;
    private final long f;
    private final int g;

    @Nullable
    private final e.c h;
    protected final b[] i;
    private bs0 j;
    private e70 k;
    private int l;

    @Nullable
    private IOException m;
    private boolean n;

    public static final class a implements a.InterfaceC0427a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x70.a f9735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final rw.a f9737c;

        public a(x70.a aVar) {
            this(aVar, 1);
        }

        @Override // com.google.android.exoplayer2.source.dash.a.InterfaceC0427a
        public com.google.android.exoplayer2.source.dash.a a(uv1 uv1Var, e70 e70Var, ml mlVar, int i, int[] iArr, bs0 bs0Var, int i2, long j, boolean z, List<v0> list, @Nullable e.c cVar, @Nullable xz3 xz3Var, qx2 qx2Var) {
            x70 x70VarA = this.f9735a.a();
            if (xz3Var != null) {
                x70VarA.g(xz3Var);
            }
            return new c(this.f9737c, uv1Var, e70Var, mlVar, i, iArr, bs0Var, i2, x70VarA, j, this.f9736b, z, list, cVar, qx2Var);
        }

        public a(x70.a aVar, int i) {
            this(rq.j, aVar, i);
        }

        public a(rw.a aVar, x70.a aVar2, int i) {
            this.f9737c = aVar;
            this.f9735a = aVar2;
            this.f9736b = i;
        }
    }

    protected static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        final rw f9738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l63 f9739b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final kl f9740c;

        @Nullable
        public final i70 d;
        private final long e;
        private final long f;

        b(long j, l63 l63Var, kl klVar, @Nullable rw rwVar, long j2, @Nullable i70 i70Var) {
            this.e = j;
            this.f9739b = l63Var;
            this.f9740c = klVar;
            this.f = j2;
            this.f9738a = rwVar;
            this.d = i70Var;
        }

        @CheckResult
        b b(long j, l63 l63Var) throws BehindLiveWindowException {
            long jG;
            long jG2;
            i70 i70VarL = this.f9739b.l();
            i70 i70VarL2 = l63Var.l();
            if (i70VarL == null) {
                return new b(j, l63Var, this.f9740c, this.f9738a, this.f, i70VarL);
            }
            if (!i70VarL.i()) {
                return new b(j, l63Var, this.f9740c, this.f9738a, this.f, i70VarL2);
            }
            long jH = i70VarL.h(j);
            if (jH == 0) {
                return new b(j, l63Var, this.f9740c, this.f9738a, this.f, i70VarL2);
            }
            long j2 = i70VarL.j();
            long jB = i70VarL.b(j2);
            long j3 = (jH + j2) - 1;
            long jB2 = i70VarL.b(j3) + i70VarL.c(j3, j);
            long j4 = i70VarL2.j();
            long jB3 = i70VarL2.b(j4);
            long j5 = this.f;
            if (jB2 == jB3) {
                jG = j3 + 1;
            } else {
                if (jB2 < jB3) {
                    throw new BehindLiveWindowException();
                }
                if (jB3 < jB) {
                    jG2 = j5 - (i70VarL2.g(jB, j) - j2);
                    return new b(j, l63Var, this.f9740c, this.f9738a, jG2, i70VarL2);
                }
                jG = i70VarL.g(jB3, j);
            }
            jG2 = j5 + (jG - j4);
            return new b(j, l63Var, this.f9740c, this.f9738a, jG2, i70VarL2);
        }

        @CheckResult
        b c(i70 i70Var) {
            return new b(this.e, this.f9739b, this.f9740c, this.f9738a, this.f, i70Var);
        }

        @CheckResult
        b d(kl klVar) {
            return new b(this.e, this.f9739b, klVar, this.f9738a, this.f, this.d);
        }

        public long e(long j) {
            return this.d.d(this.e, j) + this.f;
        }

        public long f() {
            return this.d.j() + this.f;
        }

        public long g(long j) {
            return (e(j) + this.d.k(this.e, j)) - 1;
        }

        public long h() {
            return this.d.h(this.e);
        }

        public long i(long j) {
            return k(j) + this.d.c(j - this.f, this.e);
        }

        public long j(long j) {
            return this.d.g(j, this.e) + this.f;
        }

        public long k(long j) {
            return this.d.b(j - this.f);
        }

        public w33 l(long j) {
            return this.d.f(j - this.f);
        }

        public boolean m(long j, long j2) {
            return this.d.i() || j2 == -9223372036854775807L || i(j) <= j2;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.dash.c$c, reason: collision with other inner class name */
    protected static final class C0428c extends xk {
        private final b e;
        private final long f;

        public C0428c(b bVar, long j, long j2, long j3) {
            super(j, j2);
            this.e = bVar;
            this.f = j3;
        }

        @Override // defpackage.h22
        public long a() {
            c();
            return this.e.k(d());
        }

        @Override // defpackage.h22
        public long b() {
            c();
            return this.e.i(d());
        }
    }

    public c(rw.a aVar, uv1 uv1Var, e70 e70Var, ml mlVar, int i, int[] iArr, bs0 bs0Var, int i2, x70 x70Var, long j, int i3, boolean z, List<v0> list, @Nullable e.c cVar, qx2 qx2Var) {
        this.f9732a = uv1Var;
        this.k = e70Var;
        this.f9733b = mlVar;
        this.f9734c = iArr;
        this.j = bs0Var;
        this.d = i2;
        this.e = x70Var;
        this.l = i;
        this.f = j;
        this.g = i3;
        this.h = cVar;
        long jG = e70Var.g(i);
        ArrayList<l63> arrayListN = n();
        this.i = new b[bs0Var.length()];
        int i4 = 0;
        while (i4 < this.i.length) {
            l63 l63Var = arrayListN.get(bs0Var.b(i4));
            kl klVarJ = mlVar.j(l63Var.f23834c);
            b[] bVarArr = this.i;
            if (klVarJ == null) {
                klVarJ = l63Var.f23834c.get(0);
            }
            int i5 = i4;
            bVarArr[i5] = new b(jG, l63Var, klVarJ, aVar.a(i2, l63Var.f23833b, z, list, cVar, qx2Var), 0L, l63Var.l());
            i4 = i5 + 1;
        }
    }

    private c.a k(bs0 bs0Var, List<kl> list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = bs0Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (bs0Var.i(i2, jElapsedRealtime)) {
                i++;
            }
        }
        int iF = ml.f(list);
        return new c.a(iF, iF - this.f9733b.g(list), length, i);
    }

    private long l(long j, long j2) {
        if (!this.k.d) {
            return -9223372036854775807L;
        }
        return Math.max(0L, Math.min(m(j), this.i[0].i(this.i[0].g(j))) - j2);
    }

    private long m(long j) {
        e70 e70Var = this.k;
        long j2 = e70Var.f20398a;
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j - p54.E0(j2 + e70Var.d(this.l).f26877b);
    }

    private ArrayList<l63> n() {
        List<d5> list = this.k.d(this.l).f26878c;
        ArrayList<l63> arrayList = new ArrayList<>();
        for (int i : this.f9734c) {
            arrayList.addAll(list.get(i).f20024c);
        }
        return arrayList;
    }

    private long o(b bVar, @Nullable g22 g22Var, long j, long j2, long j3) {
        return g22Var != null ? g22Var.g() : p54.r(bVar.j(j), j2, j3);
    }

    private b r(int i) {
        b bVar = this.i[i];
        kl klVarJ = this.f9733b.j(bVar.f9739b.f23834c);
        if (klVarJ == null || klVarJ.equals(bVar.f9740c)) {
            return bVar;
        }
        b bVarD = bVar.d(klVarJ);
        this.i[i] = bVarD;
        return bVarD;
    }

    @Override // defpackage.ww
    public void a() throws IOException {
        IOException iOException = this.m;
        if (iOException != null) {
            throw iOException;
        }
        this.f9732a.a();
    }

    @Override // com.google.android.exoplayer2.source.dash.a
    public void b(bs0 bs0Var) {
        this.j = bs0Var;
    }

    @Override // defpackage.ww
    public long d(long j, td3 td3Var) {
        for (b bVar : this.i) {
            if (bVar.d != null) {
                long j2 = bVar.j(j);
                long jK = bVar.k(j2);
                long jH = bVar.h();
                return td3Var.a(j, jK, (jK >= j || (jH != -1 && j2 >= (bVar.f() + jH) - 1)) ? jK : bVar.k(j2 + 1));
            }
        }
        return j;
    }

    @Override // defpackage.ww
    public void e(qw qwVar) {
        tw twVarC;
        if (qwVar instanceof al1) {
            int iQ = this.j.q(((al1) qwVar).d);
            b bVar = this.i[iQ];
            if (bVar.d == null && (twVarC = bVar.f9738a.c()) != null) {
                this.i[iQ] = bVar.c(new k70(twVarC, bVar.f9739b.d));
            }
        }
        e.c cVar = this.h;
        if (cVar != null) {
            cVar.i(qwVar);
        }
    }

    @Override // defpackage.ww
    public boolean f(long j, qw qwVar, List<? extends g22> list) {
        if (this.m != null) {
            return false;
        }
        return this.j.g(j, qwVar, list);
    }

    @Override // com.google.android.exoplayer2.source.dash.a
    public void g(e70 e70Var, int i) {
        try {
            this.k = e70Var;
            this.l = i;
            long jG = e70Var.g(i);
            ArrayList<l63> arrayListN = n();
            for (int i2 = 0; i2 < this.i.length; i2++) {
                l63 l63Var = arrayListN.get(this.j.b(i2));
                b[] bVarArr = this.i;
                bVarArr[i2] = bVarArr[i2].b(jG, l63Var);
            }
        } catch (BehindLiveWindowException e) {
            this.m = e;
        }
    }

    @Override // defpackage.ww
    public boolean h(qw qwVar, boolean z, c.C0438c c0438c, com.google.android.exoplayer2.upstream.c cVar) {
        c.b bVarC;
        if (!z) {
            return false;
        }
        e.c cVar2 = this.h;
        if (cVar2 != null && cVar2.j(qwVar)) {
            return true;
        }
        if (!this.k.d && (qwVar instanceof g22)) {
            IOException iOException = c0438c.f10145c;
            if ((iOException instanceof HttpDataSource$InvalidResponseCodeException) && ((HttpDataSource$InvalidResponseCodeException) iOException).responseCode == 404) {
                b bVar = this.i[this.j.q(qwVar.d)];
                long jH = bVar.h();
                if (jH != -1 && jH != 0) {
                    if (((g22) qwVar).g() > (bVar.f() + jH) - 1) {
                        this.n = true;
                        return true;
                    }
                }
            }
        }
        b bVar2 = this.i[this.j.q(qwVar.d)];
        kl klVarJ = this.f9733b.j(bVar2.f9739b.f23834c);
        if (klVarJ != null && !bVar2.f9740c.equals(klVarJ)) {
            return true;
        }
        c.a aVarK = k(this.j, bVar2.f9739b.f23834c);
        if ((!aVarK.a(2) && !aVarK.a(1)) || (bVarC = cVar.c(aVarK, c0438c)) == null || !aVarK.a(bVarC.f10141a)) {
            return false;
        }
        int i = bVarC.f10141a;
        if (i == 2) {
            bs0 bs0Var = this.j;
            return bs0Var.h(bs0Var.q(qwVar.d), bVarC.f10142b);
        }
        if (i != 1) {
            return false;
        }
        this.f9733b.e(bVar2.f9740c, bVarC.f10142b);
        return true;
    }

    @Override // defpackage.ww
    public void i(long j, long j2, List<? extends g22> list, sw swVar) {
        int i;
        int i2;
        h22[] h22VarArr;
        long j3;
        long j4;
        if (this.m != null) {
            return;
        }
        long j5 = j2 - j;
        long jE0 = p54.E0(this.k.f20398a) + p54.E0(this.k.d(this.l).f26877b) + j2;
        e.c cVar = this.h;
        if (cVar == null || !cVar.h(jE0)) {
            long jE02 = p54.E0(p54.b0(this.f));
            long jM = m(jE02);
            g22 g22Var = list.isEmpty() ? null : list.get(list.size() - 1);
            int length = this.j.length();
            h22[] h22VarArr2 = new h22[length];
            int i3 = 0;
            while (i3 < length) {
                b bVar = this.i[i3];
                if (bVar.d == null) {
                    h22VarArr2[i3] = h22.f21725a;
                    i = i3;
                    i2 = length;
                    h22VarArr = h22VarArr2;
                    j3 = j5;
                    j4 = jE02;
                } else {
                    long jE = bVar.e(jE02);
                    long jG = bVar.g(jE02);
                    i = i3;
                    i2 = length;
                    h22VarArr = h22VarArr2;
                    j3 = j5;
                    j4 = jE02;
                    long jO = o(bVar, g22Var, j2, jE, jG);
                    if (jO < jE) {
                        h22VarArr[i] = h22.f21725a;
                    } else {
                        h22VarArr[i] = new C0428c(r(i), jO, jG, jM);
                    }
                }
                i3 = i + 1;
                jE02 = j4;
                h22VarArr2 = h22VarArr;
                length = i2;
                j5 = j3;
            }
            long j6 = j5;
            long j7 = jE02;
            this.j.m(j, j6, l(j7, j), list, h22VarArr2);
            b bVarR = r(this.j.f());
            rw rwVar = bVarR.f9738a;
            if (rwVar != null) {
                l63 l63Var = bVarR.f9739b;
                w33 w33VarN = rwVar.d() == null ? l63Var.n() : null;
                w33 w33VarM = bVarR.d == null ? l63Var.m() : null;
                if (w33VarN != null || w33VarM != null) {
                    swVar.f26327a = p(bVarR, this.e, this.j.s(), this.j.t(), this.j.k(), w33VarN, w33VarM);
                    return;
                }
            }
            long j8 = bVarR.e;
            boolean z = j8 != -9223372036854775807L;
            if (bVarR.h() == 0) {
                swVar.f26328b = z;
                return;
            }
            long jE2 = bVarR.e(j7);
            long jG2 = bVarR.g(j7);
            long jO2 = o(bVarR, g22Var, j2, jE2, jG2);
            if (jO2 < jE2) {
                this.m = new BehindLiveWindowException();
                return;
            }
            if (jO2 > jG2 || (this.n && jO2 >= jG2)) {
                swVar.f26328b = z;
                return;
            }
            if (z && bVarR.k(jO2) >= j8) {
                swVar.f26328b = true;
                return;
            }
            int iMin = (int) Math.min(this.g, (jG2 - jO2) + 1);
            if (j8 != -9223372036854775807L) {
                while (iMin > 1 && bVarR.k((((long) iMin) + jO2) - 1) >= j8) {
                    iMin--;
                }
            }
            swVar.f26327a = q(bVarR, this.e, this.d, this.j.s(), this.j.t(), this.j.k(), jO2, iMin, list.isEmpty() ? j2 : -9223372036854775807L, jM);
        }
    }

    @Override // defpackage.ww
    public int j(long j, List<? extends g22> list) {
        return (this.m != null || this.j.length() < 2) ? list.size() : this.j.p(j, list);
    }

    protected qw p(b bVar, x70 x70Var, v0 v0Var, int i, @Nullable Object obj, @Nullable w33 w33Var, @Nullable w33 w33Var2) {
        w33 w33Var3 = w33Var;
        l63 l63Var = bVar.f9739b;
        if (w33Var3 != null) {
            w33 w33VarA = w33Var3.a(w33Var2, bVar.f9740c.f23392a);
            if (w33VarA != null) {
                w33Var3 = w33VarA;
            }
        } else {
            w33Var3 = w33Var2;
        }
        return new al1(x70Var, j70.a(l63Var, bVar.f9740c.f23392a, w33Var3, 0), v0Var, i, obj, bVar.f9738a);
    }

    protected qw q(b bVar, x70 x70Var, int i, v0 v0Var, int i2, Object obj, long j, int i3, long j2, long j3) {
        l63 l63Var = bVar.f9739b;
        long jK = bVar.k(j);
        w33 w33VarL = bVar.l(j);
        if (bVar.f9738a == null) {
            return new fm3(x70Var, j70.a(l63Var, bVar.f9740c.f23392a, w33VarL, bVar.m(j, j3) ? 0 : 8), v0Var, i2, obj, jK, bVar.i(j), j, i, v0Var);
        }
        int i4 = 1;
        int i5 = 1;
        while (i4 < i3) {
            w33 w33VarA = w33VarL.a(bVar.l(((long) i4) + j), bVar.f9740c.f23392a);
            if (w33VarA == null) {
                break;
            }
            i5++;
            i4++;
            w33VarL = w33VarA;
        }
        long j4 = (((long) i5) + j) - 1;
        long jI = bVar.i(j4);
        long j5 = bVar.e;
        return new x20(x70Var, j70.a(l63Var, bVar.f9740c.f23392a, w33VarL, bVar.m(j4, j3) ? 0 : 8), v0Var, i2, obj, jK, jI, j2, (j5 == -9223372036854775807L || j5 > jI) ? -9223372036854775807L : j5, j, i5, -l63Var.d, bVar.f9738a);
    }

    @Override // defpackage.ww
    public void release() {
        for (b bVar : this.i) {
            rw rwVar = bVar.f9738a;
            if (rwVar != null) {
                rwVar.release();
            }
        }
    }
}
