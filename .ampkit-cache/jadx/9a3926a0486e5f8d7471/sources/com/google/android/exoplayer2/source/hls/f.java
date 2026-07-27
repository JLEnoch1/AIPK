package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.SystemClock;
import b2.f;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.m0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okhttp3.internal.http2.Http2;
import q2.i0;
import q2.o;
import w1.x0;

/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f4393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q2.l f4394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q2.l f4395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t f4396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Uri[] f4397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s0[] f4398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b2.j f4399g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final x0 f4400h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f4401i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f4403k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IOException f4405m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Uri f4406n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f4407o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private o2.j f4408p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f4410r;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final e f4402j = new e(4);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte[] f4404l = com.google.android.exoplayer2.util.s0.f4806f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f4409q = -9223372036854775807L;

    private static final class a extends y1.k {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private byte[] f4411l;

        public a(q2.l lVar, q2.o oVar, s0 s0Var, int i6, Object obj, byte[] bArr) {
            super(lVar, oVar, 3, s0Var, i6, obj, bArr);
        }

        @Override // y1.k
        protected void g(byte[] bArr, int i6) {
            this.f4411l = Arrays.copyOf(bArr, i6);
        }

        public byte[] j() {
            return this.f4411l;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public y1.e f4412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f4413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uri f4414c;

        public b() {
            a();
        }

        public void a() {
            this.f4412a = null;
            this.f4413b = false;
            this.f4414c = null;
        }
    }

    private static final class c extends y1.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b2.f f4415e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f4416f;

        public c(b2.f fVar, long j6, int i6) {
            super(i6, fVar.f3099o.size() - 1);
            this.f4415e = fVar;
            this.f4416f = j6;
        }
    }

    private static final class d extends o2.c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f4417g;

        public d(x0 x0Var, int[] iArr) {
            super(x0Var, iArr);
            this.f4417g = h(x0Var.e(iArr[0]));
        }

        @Override // o2.j
        public void b(long j6, long j7, long j8, List list, y1.n[] nVarArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (t(this.f4417g, jElapsedRealtime)) {
                for (int i6 = this.f12576b - 1; i6 >= 0; i6--) {
                    if (!t(i6, jElapsedRealtime)) {
                        this.f4417g = i6;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // o2.j
        public int m() {
            return 0;
        }

        @Override // o2.j
        public int n() {
            return this.f4417g;
        }

        @Override // o2.j
        public Object p() {
            return null;
        }
    }

    public f(h hVar, b2.j jVar, Uri[] uriArr, s0[] s0VarArr, g gVar, i0 i0Var, t tVar, List list) {
        this.f4393a = hVar;
        this.f4399g = jVar;
        this.f4397e = uriArr;
        this.f4398f = s0VarArr;
        this.f4396d = tVar;
        this.f4401i = list;
        q2.l lVarA = gVar.a(1);
        this.f4394b = lVarA;
        if (i0Var != null) {
            lVarA.i(i0Var);
        }
        this.f4395c = gVar.a(3);
        this.f4400h = new x0(s0VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < uriArr.length; i6++) {
            if ((s0VarArr[i6].f4177e & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                arrayList.add(Integer.valueOf(i6));
            }
        }
        this.f4408p = new d(this.f4400h, com.google.common.primitives.b.h(arrayList));
    }

    private long b(j jVar, boolean z5, b2.f fVar, long j6, long j7) {
        long jG;
        long size;
        if (jVar != null && !z5) {
            return jVar.h() ? jVar.g() : jVar.f14744j;
        }
        long j8 = fVar.f3100p + j6;
        if (jVar != null && !this.f4407o) {
            j7 = jVar.f14699g;
        }
        if (fVar.f3096l || j7 < j8) {
            jG = com.google.android.exoplayer2.util.s0.g(fVar.f3099o, Long.valueOf(j7 - j6), true, !this.f4399g.a() || jVar == null);
            size = fVar.f3093i;
        } else {
            jG = fVar.f3093i;
            size = fVar.f3099o.size();
        }
        return jG + size;
    }

    private static Uri c(b2.f fVar, f.a aVar) {
        String str;
        if (aVar == null || (str = aVar.f3108h) == null) {
            return null;
        }
        return m0.d(fVar.f3113a, str);
    }

    private y1.e h(Uri uri, int i6) {
        if (uri == null) {
            return null;
        }
        byte[] bArrC = this.f4402j.c(uri);
        if (bArrC != null) {
            this.f4402j.b(uri, bArrC);
            return null;
        }
        return new a(this.f4395c, new o.b().i(uri).b(1).a(), this.f4398f[i6], this.f4408p.m(), this.f4408p.p(), this.f4404l);
    }

    private long n(long j6) {
        long j7 = this.f4409q;
        if (j7 != -9223372036854775807L) {
            return j7 - j6;
        }
        return -9223372036854775807L;
    }

    private void r(b2.f fVar) {
        this.f4409q = fVar.f3096l ? -9223372036854775807L : fVar.e() - this.f4399g.j();
    }

    public y1.n[] a(j jVar, long j6) {
        int iF = jVar == null ? -1 : this.f4400h.f(jVar.f14696d);
        int length = this.f4408p.length();
        y1.n[] nVarArr = new y1.n[length];
        for (int i6 = 0; i6 < length; i6++) {
            int iF2 = this.f4408p.f(i6);
            Uri uri = this.f4397e[iF2];
            if (this.f4399g.d(uri)) {
                b2.f fVarI = this.f4399g.i(uri, false);
                com.google.android.exoplayer2.util.a.e(fVarI);
                long j7 = fVarI.f3090f - this.f4399g.j();
                long jB = b(jVar, iF2 != iF, fVarI, j7, j6);
                long j8 = fVarI.f3093i;
                if (jB < j8) {
                    nVarArr[i6] = y1.n.f14745a;
                } else {
                    nVarArr[i6] = new c(fVarI, j7, (int) (jB - j8));
                }
            } else {
                nVarArr[i6] = y1.n.f14745a;
            }
        }
        return nVarArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0056 A[PHI: r2
      0x0056: PHI (r2v2 long) = (r2v1 long), (r2v1 long), (r2v14 long) binds: [B:10:0x0033, B:12:0x0037, B:14:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(long j6, long j7, List list, boolean z5, b bVar) {
        long j8;
        long jMax;
        int i6;
        Uri uri;
        b2.f fVar;
        int i7;
        j jVar = list.isEmpty() ? null : (j) list.get(list.size() - 1);
        int iF = jVar == null ? -1 : this.f4400h.f(jVar.f14696d);
        long jMax2 = j7 - j6;
        long jN = n(j6);
        if (jVar == null || this.f4407o) {
            j8 = jMax2;
            jMax = jN;
        } else {
            long jD = jVar.d();
            jMax2 = Math.max(0L, jMax2 - jD);
            if (jN != -9223372036854775807L) {
                j8 = jMax2;
                jMax = Math.max(0L, jN - jD);
            }
        }
        this.f4408p.b(j6, j8, jMax, list, a(jVar, j7));
        int iJ = this.f4408p.j();
        boolean z6 = iF != iJ;
        Uri uri2 = this.f4397e[iJ];
        if (!this.f4399g.d(uri2)) {
            bVar.f4414c = uri2;
            this.f4410r &= uri2.equals(this.f4406n);
            this.f4406n = uri2;
            return;
        }
        b2.f fVarI = this.f4399g.i(uri2, true);
        com.google.android.exoplayer2.util.a.e(fVarI);
        this.f4407o = fVarI.f3115c;
        r(fVarI);
        long j9 = fVarI.f3090f - this.f4399g.j();
        j jVar2 = jVar;
        int i8 = iF;
        long jB = b(jVar, z6, fVarI, j9, j7);
        if (jB >= fVarI.f3093i || jVar2 == null || !z6) {
            i6 = iJ;
            uri = uri2;
            fVar = fVarI;
        } else {
            Uri uri3 = this.f4397e[i8];
            b2.f fVarI2 = this.f4399g.i(uri3, true);
            com.google.android.exoplayer2.util.a.e(fVarI2);
            j9 = fVarI2.f3090f - this.f4399g.j();
            uri = uri3;
            fVar = fVarI2;
            jB = jVar2.g();
            i6 = i8;
        }
        long j10 = fVar.f3093i;
        if (jB < j10) {
            this.f4405m = new w1.b();
            return;
        }
        int i9 = (int) (jB - j10);
        int size = fVar.f3099o.size();
        if (i9 < size) {
            i7 = i9;
        } else if (!fVar.f3096l) {
            bVar.f4414c = uri;
            this.f4410r &= uri.equals(this.f4406n);
            this.f4406n = uri;
            return;
        } else {
            if (z5 || size == 0) {
                bVar.f4413b = true;
                return;
            }
            i7 = size - 1;
        }
        this.f4410r = false;
        this.f4406n = null;
        f.a aVar = (f.a) fVar.f3099o.get(i7);
        Uri uriC = c(fVar, aVar.f3102b);
        y1.e eVarH = h(uriC, i6);
        bVar.f4412a = eVarH;
        if (eVarH != null) {
            return;
        }
        Uri uriC2 = c(fVar, aVar);
        y1.e eVarH2 = h(uriC2, i6);
        bVar.f4412a = eVarH2;
        if (eVarH2 != null) {
            return;
        }
        bVar.f4412a = j.j(this.f4393a, this.f4394b, this.f4398f[i6], j9, fVar, i7, uri, this.f4401i, this.f4408p.m(), this.f4408p.p(), this.f4403k, this.f4396d, jVar2, this.f4402j.a(uriC2), this.f4402j.a(uriC));
    }

    public int e(long j6, List list) {
        return (this.f4405m != null || this.f4408p.length() < 2) ? list.size() : this.f4408p.g(j6, list);
    }

    public x0 f() {
        return this.f4400h;
    }

    public o2.j g() {
        return this.f4408p;
    }

    public boolean i(y1.e eVar, long j6) {
        o2.j jVar = this.f4408p;
        return jVar.a(jVar.r(this.f4400h.f(eVar.f14696d)), j6);
    }

    public void j() throws IOException {
        IOException iOException = this.f4405m;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.f4406n;
        if (uri == null || !this.f4410r) {
            return;
        }
        this.f4399g.f(uri);
    }

    public void k(y1.e eVar) {
        if (eVar instanceof a) {
            a aVar = (a) eVar;
            this.f4404l = aVar.h();
            this.f4402j.b(aVar.f14694b.f13022a, (byte[]) com.google.android.exoplayer2.util.a.e(aVar.j()));
        }
    }

    public boolean l(Uri uri, long j6) {
        int iR;
        int i6 = 0;
        while (true) {
            Uri[] uriArr = this.f4397e;
            if (i6 >= uriArr.length) {
                i6 = -1;
                break;
            }
            if (uriArr[i6].equals(uri)) {
                break;
            }
            i6++;
        }
        if (i6 == -1 || (iR = this.f4408p.r(i6)) == -1) {
            return true;
        }
        this.f4410r = uri.equals(this.f4406n) | this.f4410r;
        return j6 == -9223372036854775807L || this.f4408p.a(iR, j6);
    }

    public void m() {
        this.f4405m = null;
    }

    public void o(boolean z5) {
        this.f4403k = z5;
    }

    public void p(o2.j jVar) {
        this.f4408p = jVar;
    }

    public boolean q(long j6, y1.e eVar, List list) {
        if (this.f4405m != null) {
            return false;
        }
        return this.f4408p.i(j6, eVar, list);
    }
}
