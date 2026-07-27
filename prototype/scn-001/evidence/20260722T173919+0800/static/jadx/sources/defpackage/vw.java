package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.drm.i;
import com.google.android.exoplayer2.source.a0;
import com.google.android.exoplayer2.source.b0;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.v0;
import defpackage.ww;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class vw<T extends ww> implements nb3, b0, Loader.b<qw>, Loader.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f27234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v0[] f27235c;
    private final boolean[] d;
    private final T e;
    private final b0.a<vw<T>> f;
    private final p.a g;
    private final c h;
    private final Loader i;
    private final sw j;
    private final ArrayList<wk> k;
    private final List<wk> l;
    private final a0 m;
    private final a0[] n;
    private final yk o;

    @Nullable
    private qw p;
    private v0 q;

    @Nullable
    private b<T> r;
    private long s;
    private long t;
    private int u;

    @Nullable
    private wk v;
    boolean w;

    public final class a implements nb3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final vw<T> f27236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a0 f27237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f27238c;
        private boolean d;

        public a(vw<T> vwVar, a0 a0Var, int i) {
            this.f27236a = vwVar;
            this.f27237b = a0Var;
            this.f27238c = i;
        }

        private void b() {
            if (this.d) {
                return;
            }
            vw.this.g.i(vw.this.f27234b[this.f27238c], vw.this.f27235c[this.f27238c], 0, null, vw.this.t);
            this.d = true;
        }

        @Override // defpackage.nb3
        public void a() {
        }

        public void c() {
            mf.g(vw.this.d[this.f27238c]);
            vw.this.d[this.f27238c] = false;
        }

        @Override // defpackage.nb3
        public int f(w11 w11Var, DecoderInputBuffer decoderInputBuffer, int i) {
            if (vw.this.H()) {
                return -3;
            }
            if (vw.this.v != null && vw.this.v.i(this.f27238c + 1) <= this.f27237b.C()) {
                return -3;
            }
            b();
            return this.f27237b.S(w11Var, decoderInputBuffer, i, vw.this.w);
        }

        @Override // defpackage.nb3
        public boolean isReady() {
            return !vw.this.H() && this.f27237b.K(vw.this.w);
        }

        @Override // defpackage.nb3
        public int p(long j) {
            if (vw.this.H()) {
                return 0;
            }
            int iE = this.f27237b.E(j, vw.this.w);
            if (vw.this.v != null) {
                iE = Math.min(iE, vw.this.v.i(this.f27238c + 1) - this.f27237b.C());
            }
            this.f27237b.e0(iE);
            if (iE > 0) {
                b();
            }
            return iE;
        }
    }

    public interface b<T extends ww> {
        void a(vw<T> vwVar);
    }

    public vw(int i, @Nullable int[] iArr, @Nullable v0[] v0VarArr, T t, b0.a<vw<T>> aVar, u5 u5Var, long j, i iVar, h.a aVar2, c cVar, p.a aVar3) {
        this.f27233a = i;
        int i2 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f27234b = iArr;
        this.f27235c = v0VarArr == null ? new v0[0] : v0VarArr;
        this.e = t;
        this.f = aVar;
        this.g = aVar3;
        this.h = cVar;
        this.i = new Loader("ChunkSampleStream");
        this.j = new sw();
        ArrayList<wk> arrayList = new ArrayList<>();
        this.k = arrayList;
        this.l = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.n = new a0[length];
        this.d = new boolean[length];
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        a0[] a0VarArr = new a0[i3];
        a0 a0VarK = a0.k(u5Var, iVar, aVar2);
        this.m = a0VarK;
        iArr2[0] = i;
        a0VarArr[0] = a0VarK;
        while (i2 < length) {
            a0 a0VarL = a0.l(u5Var);
            this.n[i2] = a0VarL;
            int i4 = i2 + 1;
            a0VarArr[i4] = a0VarL;
            iArr2[i4] = this.f27234b[i2];
            i2 = i4;
        }
        this.o = new yk(iArr2, a0VarArr);
        this.s = j;
        this.t = j;
    }

    private void A(int i) {
        int iMin = Math.min(N(i, 0), this.u);
        if (iMin > 0) {
            p54.Q0(this.k, 0, iMin);
            this.u -= iMin;
        }
    }

    private void B(int i) {
        mf.g(!this.i.j());
        int size = this.k.size();
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (!F(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = E().h;
        wk wkVarC = C(i);
        if (this.k.isEmpty()) {
            this.s = this.t;
        }
        this.w = false;
        this.g.D(this.f27233a, wkVarC.g, j);
    }

    private wk C(int i) {
        wk wkVar = this.k.get(i);
        ArrayList<wk> arrayList = this.k;
        p54.Q0(arrayList, i, arrayList.size());
        this.u = Math.max(this.u, this.k.size());
        int i2 = 0;
        this.m.u(wkVar.i(0));
        while (true) {
            a0[] a0VarArr = this.n;
            if (i2 >= a0VarArr.length) {
                return wkVar;
            }
            a0 a0Var = a0VarArr[i2];
            i2++;
            a0Var.u(wkVar.i(i2));
        }
    }

    private wk E() {
        return this.k.get(r0.size() - 1);
    }

    private boolean F(int i) {
        int iC;
        wk wkVar = this.k.get(i);
        if (this.m.C() > wkVar.i(0)) {
            return true;
        }
        int i2 = 0;
        do {
            a0[] a0VarArr = this.n;
            if (i2 >= a0VarArr.length) {
                return false;
            }
            iC = a0VarArr[i2].C();
            i2++;
        } while (iC <= wkVar.i(i2));
        return true;
    }

    private boolean G(qw qwVar) {
        return qwVar instanceof wk;
    }

    private void I() {
        int iN = N(this.m.C(), this.u - 1);
        while (true) {
            int i = this.u;
            if (i > iN) {
                return;
            }
            this.u = i + 1;
            J(i);
        }
    }

    private void J(int i) {
        wk wkVar = this.k.get(i);
        v0 v0Var = wkVar.d;
        if (!v0Var.equals(this.q)) {
            this.g.i(this.f27233a, v0Var, wkVar.e, wkVar.f, wkVar.g);
        }
        this.q = v0Var;
    }

    private int N(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.k.size()) {
                return this.k.size() - 1;
            }
        } while (this.k.get(i2).i(0) <= i);
        return i2 - 1;
    }

    private void Q() {
        this.m.V();
        for (a0 a0Var : this.n) {
            a0Var.V();
        }
    }

    public T D() {
        return this.e;
    }

    boolean H() {
        return this.s != -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public void i(qw qwVar, long j, long j2, boolean z) {
        this.p = null;
        this.v = null;
        sv1 sv1Var = new sv1(qwVar.f25726a, qwVar.f25727b, qwVar.f(), qwVar.e(), j, j2, qwVar.b());
        this.h.d(qwVar.f25726a);
        this.g.r(sv1Var, qwVar.f25728c, this.f27233a, qwVar.d, qwVar.e, qwVar.f, qwVar.g, qwVar.h);
        if (z) {
            return;
        }
        if (H()) {
            Q();
        } else if (G(qwVar)) {
            C(this.k.size() - 1);
            if (this.k.isEmpty()) {
                this.s = this.t;
            }
        }
        this.f.f(this);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void k(qw qwVar, long j, long j2) {
        this.p = null;
        this.e.e(qwVar);
        sv1 sv1Var = new sv1(qwVar.f25726a, qwVar.f25727b, qwVar.f(), qwVar.e(), j, j2, qwVar.b());
        this.h.d(qwVar.f25726a);
        this.g.u(sv1Var, qwVar.f25728c, this.f27233a, qwVar.d, qwVar.e, qwVar.f, qwVar.g, qwVar.h);
        this.f.f(this);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public Loader.c o(qw qwVar, long j, long j2, IOException iOException, int i) {
        Loader.c cVarH;
        long jB = qwVar.b();
        boolean zG = G(qwVar);
        int size = this.k.size() - 1;
        boolean z = (jB != 0 && zG && F(size)) ? false : true;
        sv1 sv1Var = new sv1(qwVar.f25726a, qwVar.f25727b, qwVar.f(), qwVar.e(), j, j2, jB);
        c.C0438c c0438c = new c.C0438c(sv1Var, new n32(qwVar.f25728c, this.f27233a, qwVar.d, qwVar.e, qwVar.f, p54.i1(qwVar.g), p54.i1(qwVar.h)), iOException, i);
        if (!this.e.h(qwVar, z, c0438c, this.h)) {
            cVarH = null;
        } else if (z) {
            cVarH = Loader.f;
            if (zG) {
                mf.g(C(size) == qwVar);
                if (this.k.isEmpty()) {
                    this.s = this.t;
                }
            }
        } else {
            yy1.i("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            cVarH = null;
        }
        if (cVarH == null) {
            long jA = this.h.a(c0438c);
            cVarH = jA != -9223372036854775807L ? Loader.h(false, jA) : Loader.g;
        }
        boolean z2 = !cVarH.c();
        this.g.w(sv1Var, qwVar.f25728c, this.f27233a, qwVar.d, qwVar.e, qwVar.f, qwVar.g, qwVar.h, iOException, z2);
        if (z2) {
            this.p = null;
            this.h.d(qwVar.f25726a);
            this.f.f(this);
        }
        return cVarH;
    }

    public void O() {
        P(null);
    }

    public void P(@Nullable b<T> bVar) {
        this.r = bVar;
        this.m.R();
        for (a0 a0Var : this.n) {
            a0Var.R();
        }
        this.i.m(this);
    }

    public void R(long j) {
        wk wkVar;
        this.t = j;
        if (H()) {
            this.s = j;
            return;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            wkVar = this.k.get(i2);
            long j2 = wkVar.g;
            if (j2 == j && wkVar.k == -9223372036854775807L) {
                break;
            } else {
                if (j2 > j) {
                    break;
                }
            }
        }
        wkVar = null;
        if (wkVar != null ? this.m.Y(wkVar.i(0)) : this.m.Z(j, j < c())) {
            this.u = N(this.m.C(), 0);
            a0[] a0VarArr = this.n;
            int length = a0VarArr.length;
            while (i < length) {
                a0VarArr[i].Z(j, true);
                i++;
            }
            return;
        }
        this.s = j;
        this.w = false;
        this.k.clear();
        this.u = 0;
        if (!this.i.j()) {
            this.i.g();
            Q();
            return;
        }
        this.m.r();
        a0[] a0VarArr2 = this.n;
        int length2 = a0VarArr2.length;
        while (i < length2) {
            a0VarArr2[i].r();
            i++;
        }
        this.i.f();
    }

    public vw<T>.a S(long j, int i) {
        for (int i2 = 0; i2 < this.n.length; i2++) {
            if (this.f27234b[i2] == i) {
                mf.g(!this.d[i2]);
                this.d[i2] = true;
                this.n[i2].Z(j, true);
                return new a(this, this.n[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.nb3
    public void a() throws IOException {
        this.i.a();
        this.m.N();
        if (this.i.j()) {
            return;
        }
        this.e.a();
    }

    @Override // com.google.android.exoplayer2.source.b0
    public boolean b() {
        return this.i.j();
    }

    @Override // com.google.android.exoplayer2.source.b0
    public long c() {
        if (H()) {
            return this.s;
        }
        if (this.w) {
            return Long.MIN_VALUE;
        }
        return E().h;
    }

    public long d(long j, td3 td3Var) {
        return this.e.d(j, td3Var);
    }

    @Override // com.google.android.exoplayer2.source.b0
    public boolean e(long j) {
        List<wk> listEmptyList;
        long j2;
        if (this.w || this.i.j() || this.i.i()) {
            return false;
        }
        boolean zH = H();
        if (zH) {
            listEmptyList = Collections.emptyList();
            j2 = this.s;
        } else {
            listEmptyList = this.l;
            j2 = E().h;
        }
        this.e.i(j, j2, listEmptyList, this.j);
        sw swVar = this.j;
        boolean z = swVar.f26328b;
        qw qwVar = swVar.f26327a;
        swVar.a();
        if (z) {
            this.s = -9223372036854775807L;
            this.w = true;
            return true;
        }
        if (qwVar == null) {
            return false;
        }
        this.p = qwVar;
        if (G(qwVar)) {
            wk wkVar = (wk) qwVar;
            if (zH) {
                long j3 = wkVar.g;
                long j4 = this.s;
                if (j3 != j4) {
                    this.m.b0(j4);
                    for (a0 a0Var : this.n) {
                        a0Var.b0(this.s);
                    }
                }
                this.s = -9223372036854775807L;
            }
            wkVar.k(this.o);
            this.k.add(wkVar);
        } else if (qwVar instanceof al1) {
            ((al1) qwVar).g(this.o);
        }
        this.g.A(new sv1(qwVar.f25726a, qwVar.f25727b, this.i.n(qwVar, this, this.h.b(qwVar.f25728c))), qwVar.f25728c, this.f27233a, qwVar.d, qwVar.e, qwVar.f, qwVar.g, qwVar.h);
        return true;
    }

    @Override // defpackage.nb3
    public int f(w11 w11Var, DecoderInputBuffer decoderInputBuffer, int i) {
        if (H()) {
            return -3;
        }
        wk wkVar = this.v;
        if (wkVar != null && wkVar.i(0) <= this.m.C()) {
            return -3;
        }
        I();
        return this.m.S(w11Var, decoderInputBuffer, i, this.w);
    }

    @Override // com.google.android.exoplayer2.source.b0
    public long g() {
        if (this.w) {
            return Long.MIN_VALUE;
        }
        if (H()) {
            return this.s;
        }
        long jMax = this.t;
        wk wkVarE = E();
        if (!wkVarE.h()) {
            if (this.k.size() > 1) {
                wkVarE = this.k.get(r2.size() - 2);
            } else {
                wkVarE = null;
            }
        }
        if (wkVarE != null) {
            jMax = Math.max(jMax, wkVarE.h);
        }
        return Math.max(jMax, this.m.z());
    }

    @Override // com.google.android.exoplayer2.source.b0
    public void h(long j) {
        if (this.i.i() || H()) {
            return;
        }
        if (!this.i.j()) {
            int iJ = this.e.j(j, this.l);
            if (iJ < this.k.size()) {
                B(iJ);
                return;
            }
            return;
        }
        qw qwVar = (qw) mf.e(this.p);
        if (!(G(qwVar) && F(this.k.size() - 1)) && this.e.f(j, qwVar, this.l)) {
            this.i.f();
            if (G(qwVar)) {
                this.v = (wk) qwVar;
            }
        }
    }

    @Override // defpackage.nb3
    public boolean isReady() {
        return !H() && this.m.K(this.w);
    }

    @Override // defpackage.nb3
    public int p(long j) {
        if (H()) {
            return 0;
        }
        int iE = this.m.E(j, this.w);
        wk wkVar = this.v;
        if (wkVar != null) {
            iE = Math.min(iE, wkVar.i(0) - this.m.C());
        }
        this.m.e0(iE);
        I();
        return iE;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.f
    public void q() {
        this.m.T();
        for (a0 a0Var : this.n) {
            a0Var.T();
        }
        this.e.release();
        b<T> bVar = this.r;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    public void u(long j, boolean z) {
        if (H()) {
            return;
        }
        int iX = this.m.x();
        this.m.q(j, z, true);
        int iX2 = this.m.x();
        if (iX2 > iX) {
            long jY = this.m.y();
            int i = 0;
            while (true) {
                a0[] a0VarArr = this.n;
                if (i >= a0VarArr.length) {
                    break;
                }
                a0VarArr[i].q(jY, z, this.d[i]);
                i++;
            }
        }
        A(iX2);
    }
}
