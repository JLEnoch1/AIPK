package com.google.android.exoplayer2.source.dash;

import a2.h;
import a2.i;
import c1.a0;
import com.google.android.exoplayer2.p;
import com.google.android.exoplayer2.s1;
import com.google.android.exoplayer2.source.dash.a;
import com.google.android.exoplayer2.source.dash.e;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.s0;
import i1.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import o2.j;
import q2.a0;
import q2.e0;
import q2.i0;
import q2.l;
import y1.f;
import y1.m;
import y1.n;
import y1.o;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.google.android.exoplayer2.source.dash.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f4308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f4309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f4311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e.c f4314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final b[] f4315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j f4316i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a2.b f4317j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4318k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private IOException f4319l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f4320m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f4321n;

    public static final class a implements a.InterfaceC0040a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l.a f4322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f4323b;

        public a(l.a aVar) {
            this(aVar, 1);
        }

        @Override // com.google.android.exoplayer2.source.dash.a.InterfaceC0040a
        public com.google.android.exoplayer2.source.dash.a a(e0 e0Var, a2.b bVar, int i6, int[] iArr, j jVar, int i7, long j6, boolean z5, List list, e.c cVar, i0 i0Var) {
            l lVarA = this.f4322a.a();
            if (i0Var != null) {
                lVarA.i(i0Var);
            }
            return new c(e0Var, bVar, i6, iArr, jVar, i7, lVarA, j6, this.f4323b, z5, list, cVar);
        }

        public a(l.a aVar, int i6) {
            this.f4322a = aVar;
            this.f4323b = i6;
        }
    }

    protected static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f f4324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final i f4325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final z1.d f4326c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f4327d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f4328e;

        b(long j6, int i6, i iVar, boolean z5, List list, a0 a0Var) {
            this(j6, iVar, d(i6, iVar, z5, list, a0Var), 0L, iVar.i());
        }

        private static f d(int i6, i iVar, boolean z5, List list, a0 a0Var) {
            c1.i gVar;
            String str = iVar.f98b.f4183m;
            if (q.p(str)) {
                if (!"application/x-rawcc".equals(str)) {
                    return null;
                }
                gVar = new k1.a(iVar.f98b);
            } else if (q.o(str)) {
                gVar = new g1.e(1);
            } else {
                gVar = new g(z5 ? 4 : 0, null, null, list, a0Var);
            }
            return new y1.d(gVar, i6, iVar.f98b);
        }

        b b(long j6, i iVar) throws w1.b {
            int iG;
            long jA;
            z1.d dVarI = this.f4325b.i();
            z1.d dVarI2 = iVar.i();
            if (dVarI == null) {
                return new b(j6, iVar, this.f4324a, this.f4328e, dVarI);
            }
            if (dVarI.e() && (iG = dVarI.g(j6)) != 0) {
                long jF = dVarI.f();
                long jB = dVarI.b(jF);
                long j7 = (((long) iG) + jF) - 1;
                long jB2 = dVarI.b(j7) + dVarI.c(j7, j6);
                long jF2 = dVarI2.f();
                long jB3 = dVarI2.b(jF2);
                long j8 = this.f4328e;
                if (jB2 == jB3) {
                    jA = j8 + ((j7 + 1) - jF2);
                } else {
                    if (jB2 < jB3) {
                        throw new w1.b();
                    }
                    jA = jB3 < jB ? j8 - (dVarI2.a(jB, j6) - jF) : (dVarI.a(jB3, j6) - jF2) + j8;
                }
                return new b(j6, iVar, this.f4324a, jA, dVarI2);
            }
            return new b(j6, iVar, this.f4324a, this.f4328e, dVarI2);
        }

        b c(z1.d dVar) {
            return new b(this.f4327d, this.f4325b, this.f4324a, this.f4328e, dVar);
        }

        public long e(a2.b bVar, int i6, long j6) {
            if (h() != -1 || bVar.f56f == -9223372036854775807L) {
                return f();
            }
            return Math.max(f(), j(((j6 - p.a(bVar.f51a)) - p.a(bVar.d(i6).f84b)) - p.a(bVar.f56f)));
        }

        public long f() {
            return this.f4326c.f() + this.f4328e;
        }

        public long g(a2.b bVar, int i6, long j6) {
            int iH = h();
            return (iH == -1 ? j((j6 - p.a(bVar.f51a)) - p.a(bVar.d(i6).f84b)) : f() + ((long) iH)) - 1;
        }

        public int h() {
            return this.f4326c.g(this.f4327d);
        }

        public long i(long j6) {
            return k(j6) + this.f4326c.c(j6 - this.f4328e, this.f4327d);
        }

        public long j(long j6) {
            return this.f4326c.a(j6, this.f4327d) + this.f4328e;
        }

        public long k(long j6) {
            return this.f4326c.b(j6 - this.f4328e);
        }

        public h l(long j6) {
            return this.f4326c.d(j6 - this.f4328e);
        }

        private b(long j6, i iVar, f fVar, long j7, z1.d dVar) {
            this.f4327d = j6;
            this.f4325b = iVar;
            this.f4328e = j7;
            this.f4324a = fVar;
            this.f4326c = dVar;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.dash.c$c, reason: collision with other inner class name */
    protected static final class C0041c extends y1.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b f4329e;

        public C0041c(b bVar, long j6, long j7) {
            super(j6, j7);
            this.f4329e = bVar;
        }
    }

    public c(e0 e0Var, a2.b bVar, int i6, int[] iArr, j jVar, int i7, l lVar, long j6, int i8, boolean z5, List list, e.c cVar) {
        this.f4308a = e0Var;
        this.f4317j = bVar;
        this.f4309b = iArr;
        this.f4316i = jVar;
        this.f4310c = i7;
        this.f4311d = lVar;
        this.f4318k = i6;
        this.f4312e = j6;
        this.f4313f = i8;
        this.f4314g = cVar;
        long jG = bVar.g(i6);
        this.f4321n = -9223372036854775807L;
        ArrayList arrayListL = l();
        this.f4315h = new b[jVar.length()];
        for (int i9 = 0; i9 < this.f4315h.length; i9++) {
            this.f4315h[i9] = new b(jG, i7, (i) arrayListL.get(jVar.f(i9)), z5, list, cVar);
        }
    }

    private ArrayList l() {
        List list = this.f4317j.d(this.f4318k).f85c;
        ArrayList arrayList = new ArrayList();
        for (int i6 : this.f4309b) {
            arrayList.addAll(((a2.a) list.get(i6)).f47c);
        }
        return arrayList;
    }

    private long m(b bVar, m mVar, long j6, long j7, long j8) {
        return mVar != null ? mVar.g() : s0.s(bVar.j(j6), j7, j8);
    }

    private long p(long j6) {
        if (this.f4317j.f54d && this.f4321n != -9223372036854775807L) {
            return this.f4321n - j6;
        }
        return -9223372036854775807L;
    }

    private void q(b bVar, long j6) {
        this.f4321n = this.f4317j.f54d ? bVar.i(j6) : -9223372036854775807L;
    }

    @Override // y1.i
    public void a() {
        for (b bVar : this.f4315h) {
            f fVar = bVar.f4324a;
            if (fVar != null) {
                fVar.a();
            }
        }
    }

    @Override // y1.i
    public void b() throws IOException {
        IOException iOException = this.f4319l;
        if (iOException != null) {
            throw iOException;
        }
        this.f4308a.b();
    }

    @Override // y1.i
    public long c(long j6, s1 s1Var) {
        for (b bVar : this.f4315h) {
            if (bVar.f4326c != null) {
                long j7 = bVar.j(j6);
                long jK = bVar.k(j7);
                return s1Var.a(j6, jK, (jK >= j6 || j7 >= ((long) (bVar.h() + (-1)))) ? jK : bVar.k(j7 + 1));
            }
        }
        return j6;
    }

    @Override // com.google.android.exoplayer2.source.dash.a
    public void d(j jVar) {
        this.f4316i = jVar;
    }

    @Override // y1.i
    public int e(long j6, List list) {
        return (this.f4319l != null || this.f4316i.length() < 2) ? list.size() : this.f4316i.g(j6, list);
    }

    @Override // y1.i
    public void f(long j6, long j7, List list, y1.g gVar) {
        int i6;
        int i7;
        n[] nVarArr;
        long j8;
        if (this.f4319l != null) {
            return;
        }
        long j9 = j7 - j6;
        long jP = p(j6);
        long jA = p.a(this.f4317j.f51a) + p.a(this.f4317j.d(this.f4318k).f84b) + j7;
        e.c cVar = this.f4314g;
        if (cVar == null || !cVar.h(jA)) {
            long jA2 = p.a(s0.X(this.f4312e));
            m mVar = list.isEmpty() ? null : (m) list.get(list.size() - 1);
            int length = this.f4316i.length();
            n[] nVarArr2 = new n[length];
            int i8 = 0;
            while (i8 < length) {
                b bVar = this.f4315h[i8];
                if (bVar.f4326c == null) {
                    nVarArr2[i8] = n.f14745a;
                    i6 = i8;
                    i7 = length;
                    nVarArr = nVarArr2;
                    j8 = jA2;
                } else {
                    long jE = bVar.e(this.f4317j, this.f4318k, jA2);
                    long jG = bVar.g(this.f4317j, this.f4318k, jA2);
                    i6 = i8;
                    i7 = length;
                    nVarArr = nVarArr2;
                    j8 = jA2;
                    long jM = m(bVar, mVar, j7, jE, jG);
                    if (jM < jE) {
                        nVarArr[i6] = n.f14745a;
                    } else {
                        nVarArr[i6] = new C0041c(bVar, jM, jG);
                    }
                }
                i8 = i6 + 1;
                length = i7;
                nVarArr2 = nVarArr;
                jA2 = j8;
            }
            long j10 = jA2;
            this.f4316i.b(j6, j9, jP, list, nVarArr2);
            b bVar2 = this.f4315h[this.f4316i.n()];
            f fVar = bVar2.f4324a;
            if (fVar != null) {
                i iVar = bVar2.f4325b;
                h hVarK = fVar.f() == null ? iVar.k() : null;
                h hVarJ = bVar2.f4326c == null ? iVar.j() : null;
                if (hVarK != null || hVarJ != null) {
                    gVar.f14702a = n(bVar2, this.f4311d, this.f4316i.l(), this.f4316i.m(), this.f4316i.p(), hVarK, hVarJ);
                    return;
                }
            }
            long j11 = bVar2.f4327d;
            boolean z5 = j11 != -9223372036854775807L;
            if (bVar2.h() == 0) {
                gVar.f14703b = z5;
                return;
            }
            long jE2 = bVar2.e(this.f4317j, this.f4318k, j10);
            long jG2 = bVar2.g(this.f4317j, this.f4318k, j10);
            q(bVar2, jG2);
            boolean z6 = z5;
            long jM2 = m(bVar2, mVar, j7, jE2, jG2);
            if (jM2 < jE2) {
                this.f4319l = new w1.b();
                return;
            }
            if (jM2 > jG2 || (this.f4320m && jM2 >= jG2)) {
                gVar.f14703b = z6;
                return;
            }
            if (z6 && bVar2.k(jM2) >= j11) {
                gVar.f14703b = true;
                return;
            }
            int iMin = (int) Math.min(this.f4313f, (jG2 - jM2) + 1);
            if (j11 != -9223372036854775807L) {
                while (iMin > 1 && bVar2.k((((long) iMin) + jM2) - 1) >= j11) {
                    iMin--;
                }
            }
            gVar.f14702a = o(bVar2, this.f4311d, this.f4310c, this.f4316i.l(), this.f4316i.m(), this.f4316i.p(), jM2, iMin, list.isEmpty() ? j7 : -9223372036854775807L);
        }
    }

    @Override // com.google.android.exoplayer2.source.dash.a
    public void g(a2.b bVar, int i6) {
        try {
            this.f4317j = bVar;
            this.f4318k = i6;
            long jG = bVar.g(i6);
            ArrayList arrayListL = l();
            for (int i7 = 0; i7 < this.f4315h.length; i7++) {
                i iVar = (i) arrayListL.get(this.f4316i.f(i7));
                b[] bVarArr = this.f4315h;
                bVarArr[i7] = bVarArr[i7].b(jG, iVar);
            }
        } catch (w1.b e6) {
            this.f4319l = e6;
        }
    }

    @Override // y1.i
    public boolean h(y1.e eVar, boolean z5, Exception exc, long j6) {
        b bVar;
        int iH;
        if (!z5) {
            return false;
        }
        e.c cVar = this.f4314g;
        if (cVar != null && cVar.i(eVar)) {
            return true;
        }
        if (!this.f4317j.f54d && (eVar instanceof m) && (exc instanceof a0.e) && ((a0.e) exc).responseCode == 404 && (iH = (bVar = this.f4315h[this.f4316i.h(eVar.f14696d)]).h()) != -1 && iH != 0) {
            if (((m) eVar).g() > (bVar.f() + ((long) iH)) - 1) {
                this.f4320m = true;
                return true;
            }
        }
        if (j6 == -9223372036854775807L) {
            return false;
        }
        j jVar = this.f4316i;
        return jVar.a(jVar.h(eVar.f14696d), j6);
    }

    @Override // y1.i
    public void i(y1.e eVar) {
        c1.d dVarD;
        if (eVar instanceof y1.l) {
            int iH = this.f4316i.h(((y1.l) eVar).f14696d);
            b bVar = this.f4315h[iH];
            if (bVar.f4326c == null && (dVarD = bVar.f4324a.d()) != null) {
                this.f4315h[iH] = bVar.c(new z1.f(dVarD, bVar.f4325b.f100d));
            }
        }
        e.c cVar = this.f4314g;
        if (cVar != null) {
            cVar.j(eVar);
        }
    }

    @Override // y1.i
    public boolean k(long j6, y1.e eVar, List list) {
        if (this.f4319l != null) {
            return false;
        }
        return this.f4316i.i(j6, eVar, list);
    }

    protected y1.e n(b bVar, l lVar, com.google.android.exoplayer2.s0 s0Var, int i6, Object obj, h hVar, h hVar2) {
        i iVar = bVar.f4325b;
        if (hVar == null || (hVar2 = hVar.a(hVar2, iVar.f99c)) != null) {
            hVar = hVar2;
        }
        return new y1.l(lVar, z1.e.a(iVar, hVar), s0Var, i6, obj, bVar.f4324a);
    }

    protected y1.e o(b bVar, l lVar, int i6, com.google.android.exoplayer2.s0 s0Var, int i7, Object obj, long j6, int i8, long j7) {
        i iVar = bVar.f4325b;
        long jK = bVar.k(j6);
        h hVarL = bVar.l(j6);
        String str = iVar.f99c;
        if (bVar.f4324a == null) {
            return new o(lVar, z1.e.a(iVar, hVarL), s0Var, i7, obj, jK, bVar.i(j6), j6, i6, s0Var);
        }
        int i9 = 1;
        int i10 = 1;
        while (i9 < i8) {
            h hVarA = hVarL.a(bVar.l(((long) i9) + j6), str);
            if (hVarA == null) {
                break;
            }
            i10++;
            i9++;
            hVarL = hVarA;
        }
        long jI = bVar.i((((long) i10) + j6) - 1);
        long j8 = bVar.f4327d;
        return new y1.j(lVar, z1.e.a(iVar, hVarL), s0Var, i7, obj, jK, jI, j7, (j8 == -9223372036854775807L || j8 > jI) ? -9223372036854775807L : j8, j6, i10, -iVar.f100d, bVar.f4324a);
    }
}
