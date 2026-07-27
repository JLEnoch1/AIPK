package w1;

import com.google.android.exoplayer2.s1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
final class h0 implements t, t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t[] f14256a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f14258c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private t.a f14260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private y0 f14261f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private s0 f14263h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f14259d = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IdentityHashMap f14257b = new IdentityHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private t[] f14262g = new t[0];

    private static final class a implements t, t.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t f14264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f14265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private t.a f14266c;

        public a(t tVar, long j6) {
            this.f14264a = tVar;
            this.f14265b = j6;
        }

        @Override // w1.t, w1.s0
        public boolean a() {
            return this.f14264a.a();
        }

        @Override // w1.t
        public long c(long j6, s1 s1Var) {
            return this.f14264a.c(j6 - this.f14265b, s1Var) + this.f14265b;
        }

        @Override // w1.t, w1.s0
        public long d() {
            long jD = this.f14264a.d();
            if (jD == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f14265b + jD;
        }

        @Override // w1.t, w1.s0
        public long f() {
            long jF = this.f14264a.f();
            if (jF == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f14265b + jF;
        }

        @Override // w1.t.a
        public void g(t tVar) {
            ((t.a) com.google.android.exoplayer2.util.a.e(this.f14266c)).g(this);
        }

        @Override // w1.t, w1.s0
        public boolean h(long j6) {
            return this.f14264a.h(j6 - this.f14265b);
        }

        @Override // w1.t, w1.s0
        public void i(long j6) {
            this.f14264a.i(j6 - this.f14265b);
        }

        @Override // w1.s0.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void j(t tVar) {
            ((t.a) com.google.android.exoplayer2.util.a.e(this.f14266c)).j(this);
        }

        @Override // w1.t
        public long l() {
            long jL = this.f14264a.l();
            if (jL == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f14265b + jL;
        }

        @Override // w1.t
        public y0 n() {
            return this.f14264a.n();
        }

        @Override // w1.t
        public void o(t.a aVar, long j6) {
            this.f14266c = aVar;
            this.f14264a.o(this, j6 - this.f14265b);
        }

        @Override // w1.t
        public long q(o2.j[] jVarArr, boolean[] zArr, r0[] r0VarArr, boolean[] zArr2, long j6) {
            r0[] r0VarArr2 = new r0[r0VarArr.length];
            int i6 = 0;
            while (true) {
                r0 r0VarA = null;
                if (i6 >= r0VarArr.length) {
                    break;
                }
                b bVar = (b) r0VarArr[i6];
                if (bVar != null) {
                    r0VarA = bVar.a();
                }
                r0VarArr2[i6] = r0VarA;
                i6++;
            }
            long jQ = this.f14264a.q(jVarArr, zArr, r0VarArr2, zArr2, j6 - this.f14265b);
            for (int i7 = 0; i7 < r0VarArr.length; i7++) {
                r0 r0Var = r0VarArr2[i7];
                if (r0Var == null) {
                    r0VarArr[i7] = null;
                } else {
                    r0 r0Var2 = r0VarArr[i7];
                    if (r0Var2 == null || ((b) r0Var2).a() != r0Var) {
                        r0VarArr[i7] = new b(r0Var, this.f14265b);
                    }
                }
            }
            return jQ + this.f14265b;
        }

        @Override // w1.t
        public void s() {
            this.f14264a.s();
        }

        @Override // w1.t
        public void t(long j6, boolean z5) {
            this.f14264a.t(j6 - this.f14265b, z5);
        }

        @Override // w1.t
        public long u(long j6) {
            return this.f14264a.u(j6 - this.f14265b) + this.f14265b;
        }
    }

    private static final class b implements r0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r0 f14267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f14268b;

        public b(r0 r0Var, long j6) {
            this.f14267a = r0Var;
            this.f14268b = j6;
        }

        public r0 a() {
            return this.f14267a;
        }

        @Override // w1.r0
        public void b() {
            this.f14267a.b();
        }

        @Override // w1.r0
        public int e(com.google.android.exoplayer2.t0 t0Var, com.google.android.exoplayer2.decoder.j jVar, boolean z5) {
            int iE = this.f14267a.e(t0Var, jVar, z5);
            if (iE == -4) {
                jVar.f3730d = Math.max(0L, jVar.f3730d + this.f14268b);
            }
            return iE;
        }

        @Override // w1.r0
        public boolean g() {
            return this.f14267a.g();
        }

        @Override // w1.r0
        public int r(long j6) {
            return this.f14267a.r(j6 - this.f14268b);
        }
    }

    public h0(i iVar, long[] jArr, t... tVarArr) {
        this.f14258c = iVar;
        this.f14256a = tVarArr;
        this.f14263h = iVar.a(new s0[0]);
        for (int i6 = 0; i6 < tVarArr.length; i6++) {
            long j6 = jArr[i6];
            if (j6 != 0) {
                this.f14256a[i6] = new a(tVarArr[i6], j6);
            }
        }
    }

    @Override // w1.t, w1.s0
    public boolean a() {
        return this.f14263h.a();
    }

    @Override // w1.t
    public long c(long j6, s1 s1Var) {
        t[] tVarArr = this.f14262g;
        return (tVarArr.length > 0 ? tVarArr[0] : this.f14256a[0]).c(j6, s1Var);
    }

    @Override // w1.t, w1.s0
    public long d() {
        return this.f14263h.d();
    }

    public t e(int i6) {
        t tVar = this.f14256a[i6];
        return tVar instanceof a ? ((a) tVar).f14264a : tVar;
    }

    @Override // w1.t, w1.s0
    public long f() {
        return this.f14263h.f();
    }

    @Override // w1.t.a
    public void g(t tVar) {
        this.f14259d.remove(tVar);
        if (this.f14259d.isEmpty()) {
            int i6 = 0;
            for (t tVar2 : this.f14256a) {
                i6 += tVar2.n().f14514a;
            }
            x0[] x0VarArr = new x0[i6];
            int i7 = 0;
            for (t tVar3 : this.f14256a) {
                y0 y0VarN = tVar3.n();
                int i8 = y0VarN.f14514a;
                int i9 = 0;
                while (i9 < i8) {
                    x0VarArr[i7] = y0VarN.e(i9);
                    i9++;
                    i7++;
                }
            }
            this.f14261f = new y0(x0VarArr);
            ((t.a) com.google.android.exoplayer2.util.a.e(this.f14260e)).g(this);
        }
    }

    @Override // w1.t, w1.s0
    public boolean h(long j6) {
        if (this.f14259d.isEmpty()) {
            return this.f14263h.h(j6);
        }
        int size = this.f14259d.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((t) this.f14259d.get(i6)).h(j6);
        }
        return false;
    }

    @Override // w1.t, w1.s0
    public void i(long j6) {
        this.f14263h.i(j6);
    }

    @Override // w1.s0.a
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void j(t tVar) {
        ((t.a) com.google.android.exoplayer2.util.a.e(this.f14260e)).j(this);
    }

    @Override // w1.t
    public long l() {
        long j6 = -9223372036854775807L;
        for (t tVar : this.f14262g) {
            long jL = tVar.l();
            if (jL == -9223372036854775807L) {
                if (j6 != -9223372036854775807L && tVar.u(j6) != j6) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j6 == -9223372036854775807L) {
                for (t tVar2 : this.f14262g) {
                    if (tVar2 == tVar) {
                        break;
                    }
                    if (tVar2.u(jL) != jL) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j6 = jL;
            } else if (jL != j6) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j6;
    }

    @Override // w1.t
    public y0 n() {
        return (y0) com.google.android.exoplayer2.util.a.e(this.f14261f);
    }

    @Override // w1.t
    public void o(t.a aVar, long j6) {
        this.f14260e = aVar;
        Collections.addAll(this.f14259d, this.f14256a);
        for (t tVar : this.f14256a) {
            tVar.o(this, j6);
        }
    }

    @Override // w1.t
    public long q(o2.j[] jVarArr, boolean[] zArr, r0[] r0VarArr, boolean[] zArr2, long j6) {
        int[] iArr = new int[jVarArr.length];
        int[] iArr2 = new int[jVarArr.length];
        for (int i6 = 0; i6 < jVarArr.length; i6++) {
            r0 r0Var = r0VarArr[i6];
            Integer num = r0Var == null ? null : (Integer) this.f14257b.get(r0Var);
            iArr[i6] = num == null ? -1 : num.intValue();
            iArr2[i6] = -1;
            o2.j jVar = jVarArr[i6];
            if (jVar != null) {
                x0 x0VarK = jVar.k();
                int i7 = 0;
                while (true) {
                    t[] tVarArr = this.f14256a;
                    if (i7 >= tVarArr.length) {
                        break;
                    }
                    if (tVarArr[i7].n().f(x0VarK) != -1) {
                        iArr2[i6] = i7;
                        break;
                    }
                    i7++;
                }
            }
        }
        this.f14257b.clear();
        int length = jVarArr.length;
        r0[] r0VarArr2 = new r0[length];
        r0[] r0VarArr3 = new r0[jVarArr.length];
        o2.j[] jVarArr2 = new o2.j[jVarArr.length];
        ArrayList arrayList = new ArrayList(this.f14256a.length);
        long j7 = j6;
        int i8 = 0;
        while (i8 < this.f14256a.length) {
            for (int i9 = 0; i9 < jVarArr.length; i9++) {
                r0VarArr3[i9] = iArr[i9] == i8 ? r0VarArr[i9] : null;
                jVarArr2[i9] = iArr2[i9] == i8 ? jVarArr[i9] : null;
            }
            int i10 = i8;
            ArrayList arrayList2 = arrayList;
            o2.j[] jVarArr3 = jVarArr2;
            long jQ = this.f14256a[i8].q(jVarArr2, zArr, r0VarArr3, zArr2, j7);
            if (i10 == 0) {
                j7 = jQ;
            } else if (jQ != j7) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z5 = false;
            for (int i11 = 0; i11 < jVarArr.length; i11++) {
                if (iArr2[i11] == i10) {
                    r0 r0Var2 = (r0) com.google.android.exoplayer2.util.a.e(r0VarArr3[i11]);
                    r0VarArr2[i11] = r0VarArr3[i11];
                    this.f14257b.put(r0Var2, Integer.valueOf(i10));
                    z5 = true;
                } else if (iArr[i11] == i10) {
                    com.google.android.exoplayer2.util.a.g(r0VarArr3[i11] == null);
                }
            }
            if (z5) {
                arrayList2.add(this.f14256a[i10]);
            }
            i8 = i10 + 1;
            arrayList = arrayList2;
            jVarArr2 = jVarArr3;
        }
        System.arraycopy(r0VarArr2, 0, r0VarArr, 0, length);
        t[] tVarArr2 = (t[]) arrayList.toArray(new t[0]);
        this.f14262g = tVarArr2;
        this.f14263h = this.f14258c.a(tVarArr2);
        return j7;
    }

    @Override // w1.t
    public void s() {
        for (t tVar : this.f14256a) {
            tVar.s();
        }
    }

    @Override // w1.t
    public void t(long j6, boolean z5) {
        for (t tVar : this.f14262g) {
            tVar.t(j6, z5);
        }
    }

    @Override // w1.t
    public long u(long j6) {
        long jU = this.f14262g[0].u(j6);
        int i6 = 1;
        while (true) {
            t[] tVarArr = this.f14262g;
            if (i6 >= tVarArr.length) {
                return jU;
            }
            if (tVarArr[i6].u(jU) != jU) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i6++;
        }
    }
}
