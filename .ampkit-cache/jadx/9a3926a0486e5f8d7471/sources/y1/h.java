package y1;

import android.os.Looper;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.drm.u;
import com.google.android.exoplayer2.drm.v;
import com.google.android.exoplayer2.s1;
import com.google.android.exoplayer2.t0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import q2.c0;
import q2.d0;
import w1.e0;
import w1.p;
import w1.q0;
import w1.r0;
import w1.s;
import w1.s0;

/* JADX INFO: loaded from: classes.dex */
public class h implements r0, s0, d0.b, d0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f14705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.s0[] f14706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean[] f14707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f14708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s0.a f14709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e0.a f14710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c0 f14711h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d0 f14712k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final g f14713l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ArrayList f14714m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List f14715n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final q0 f14716o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final q0[] f14717p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c f14718q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private e f14719r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.google.android.exoplayer2.s0 f14720s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private b f14721t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f14722u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f14723v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f14724w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private y1.a f14725x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f14726y;

    public final class a implements r0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h f14727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q0 f14728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f14729c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f14730d;

        public a(h hVar, q0 q0Var, int i6) {
            this.f14727a = hVar;
            this.f14728b = q0Var;
            this.f14729c = i6;
        }

        private void a() {
            if (this.f14730d) {
                return;
            }
            h.this.f14710g.i(h.this.f14705b[this.f14729c], h.this.f14706c[this.f14729c], 0, null, h.this.f14723v);
            this.f14730d = true;
        }

        @Override // w1.r0
        public void b() {
        }

        public void c() {
            com.google.android.exoplayer2.util.a.g(h.this.f14707d[this.f14729c]);
            h.this.f14707d[this.f14729c] = false;
        }

        @Override // w1.r0
        public int e(t0 t0Var, com.google.android.exoplayer2.decoder.j jVar, boolean z5) {
            if (h.this.I()) {
                return -3;
            }
            if (h.this.f14725x != null && h.this.f14725x.i(this.f14729c + 1) <= this.f14728b.z()) {
                return -3;
            }
            a();
            return this.f14728b.N(t0Var, jVar, z5, h.this.f14726y);
        }

        @Override // w1.r0
        public boolean g() {
            return !h.this.I() && this.f14728b.H(h.this.f14726y);
        }

        @Override // w1.r0
        public int r(long j6) {
            if (h.this.I()) {
                return 0;
            }
            int iB = this.f14728b.B(j6, h.this.f14726y);
            if (h.this.f14725x != null) {
                iB = Math.min(iB, h.this.f14725x.i(this.f14729c + 1) - this.f14728b.z());
            }
            this.f14728b.a0(iB);
            if (iB > 0) {
                a();
            }
            return iB;
        }
    }

    public interface b {
        void e(h hVar);
    }

    public h(int i6, int[] iArr, com.google.android.exoplayer2.s0[] s0VarArr, i iVar, s0.a aVar, q2.b bVar, long j6, v vVar, t.a aVar2, c0 c0Var, e0.a aVar3) {
        this.f14704a = i6;
        int i7 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f14705b = iArr;
        this.f14706c = s0VarArr == null ? new com.google.android.exoplayer2.s0[0] : s0VarArr;
        this.f14708e = iVar;
        this.f14709f = aVar;
        this.f14710g = aVar3;
        this.f14711h = c0Var;
        this.f14712k = new d0("Loader:ChunkSampleStream");
        this.f14713l = new g();
        ArrayList arrayList = new ArrayList();
        this.f14714m = arrayList;
        this.f14715n = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f14717p = new q0[length];
        this.f14707d = new boolean[length];
        int i8 = length + 1;
        int[] iArr2 = new int[i8];
        q0[] q0VarArr = new q0[i8];
        q0 q0Var = new q0(bVar, (Looper) com.google.android.exoplayer2.util.a.e(Looper.myLooper()), vVar, aVar2);
        this.f14716o = q0Var;
        iArr2[0] = i6;
        q0VarArr[0] = q0Var;
        while (i7 < length) {
            q0 q0Var2 = new q0(bVar, (Looper) com.google.android.exoplayer2.util.a.e(Looper.myLooper()), u.c(), aVar2);
            this.f14717p[i7] = q0Var2;
            int i9 = i7 + 1;
            q0VarArr[i9] = q0Var2;
            iArr2[i9] = this.f14705b[i7];
            i7 = i9;
        }
        this.f14718q = new c(iArr2, q0VarArr);
        this.f14722u = j6;
        this.f14723v = j6;
    }

    private void B(int i6) {
        int iMin = Math.min(O(i6, 0), this.f14724w);
        if (iMin > 0) {
            com.google.android.exoplayer2.util.s0.E0(this.f14714m, 0, iMin);
            this.f14724w -= iMin;
        }
    }

    private void C(int i6) {
        com.google.android.exoplayer2.util.a.g(!this.f14712k.j());
        int size = this.f14714m.size();
        while (true) {
            if (i6 >= size) {
                i6 = -1;
                break;
            } else if (!G(i6)) {
                break;
            } else {
                i6++;
            }
        }
        if (i6 == -1) {
            return;
        }
        long j6 = F().f14700h;
        y1.a aVarD = D(i6);
        if (this.f14714m.isEmpty()) {
            this.f14722u = this.f14723v;
        }
        this.f14726y = false;
        this.f14710g.D(this.f14704a, aVarD.f14699g, j6);
    }

    private y1.a D(int i6) {
        y1.a aVar = (y1.a) this.f14714m.get(i6);
        ArrayList arrayList = this.f14714m;
        com.google.android.exoplayer2.util.s0.E0(arrayList, i6, arrayList.size());
        this.f14724w = Math.max(this.f14724w, this.f14714m.size());
        q0 q0Var = this.f14716o;
        int i7 = 0;
        while (true) {
            q0Var.r(aVar.i(i7));
            q0[] q0VarArr = this.f14717p;
            if (i7 >= q0VarArr.length) {
                return aVar;
            }
            q0Var = q0VarArr[i7];
            i7++;
        }
    }

    private y1.a F() {
        return (y1.a) this.f14714m.get(r0.size() - 1);
    }

    private boolean G(int i6) {
        int iZ;
        y1.a aVar = (y1.a) this.f14714m.get(i6);
        if (this.f14716o.z() > aVar.i(0)) {
            return true;
        }
        int i7 = 0;
        do {
            q0[] q0VarArr = this.f14717p;
            if (i7 >= q0VarArr.length) {
                return false;
            }
            iZ = q0VarArr[i7].z();
            i7++;
        } while (iZ <= aVar.i(i7));
        return true;
    }

    private boolean H(e eVar) {
        return eVar instanceof y1.a;
    }

    private void J() {
        int iO = O(this.f14716o.z(), this.f14724w - 1);
        while (true) {
            int i6 = this.f14724w;
            if (i6 > iO) {
                return;
            }
            this.f14724w = i6 + 1;
            K(i6);
        }
    }

    private void K(int i6) {
        y1.a aVar = (y1.a) this.f14714m.get(i6);
        com.google.android.exoplayer2.s0 s0Var = aVar.f14696d;
        if (!s0Var.equals(this.f14720s)) {
            this.f14710g.i(this.f14704a, s0Var, aVar.f14697e, aVar.f14698f, aVar.f14699g);
        }
        this.f14720s = s0Var;
    }

    private int O(int i6, int i7) {
        do {
            i7++;
            if (i7 >= this.f14714m.size()) {
                return this.f14714m.size() - 1;
            }
        } while (((y1.a) this.f14714m.get(i7)).i(0) <= i6);
        return i7 - 1;
    }

    private void R() {
        this.f14716o.R();
        for (q0 q0Var : this.f14717p) {
            q0Var.R();
        }
    }

    public i E() {
        return this.f14708e;
    }

    boolean I() {
        return this.f14722u != -9223372036854775807L;
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void p(e eVar, long j6, long j7, boolean z5) {
        this.f14719r = null;
        this.f14725x = null;
        p pVar = new p(eVar.f14693a, eVar.f14694b, eVar.f(), eVar.e(), j6, j7, eVar.b());
        this.f14711h.a(eVar.f14693a);
        this.f14710g.r(pVar, eVar.f14695c, this.f14704a, eVar.f14696d, eVar.f14697e, eVar.f14698f, eVar.f14699g, eVar.f14700h);
        if (z5) {
            return;
        }
        if (I()) {
            R();
        } else if (H(eVar)) {
            D(this.f14714m.size() - 1);
            if (this.f14714m.isEmpty()) {
                this.f14722u = this.f14723v;
            }
        }
        this.f14709f.j(this);
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void m(e eVar, long j6, long j7) {
        this.f14719r = null;
        this.f14708e.i(eVar);
        p pVar = new p(eVar.f14693a, eVar.f14694b, eVar.f(), eVar.e(), j6, j7, eVar.b());
        this.f14711h.a(eVar.f14693a);
        this.f14710g.u(pVar, eVar.f14695c, this.f14704a, eVar.f14696d, eVar.f14697e, eVar.f14698f, eVar.f14699g, eVar.f14700h);
        this.f14709f.j(this);
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public d0.c k(e eVar, long j6, long j7, IOException iOException, int i6) {
        d0.c cVarH;
        long jB = eVar.b();
        boolean zH = H(eVar);
        int size = this.f14714m.size() - 1;
        boolean z5 = (jB != 0 && zH && G(size)) ? false : true;
        p pVar = new p(eVar.f14693a, eVar.f14694b, eVar.f(), eVar.e(), j6, j7, jB);
        c0.a aVar = new c0.a(pVar, new s(eVar.f14695c, this.f14704a, eVar.f14696d, eVar.f14697e, eVar.f14698f, com.google.android.exoplayer2.p.b(eVar.f14699g), com.google.android.exoplayer2.p.b(eVar.f14700h)), iOException, i6);
        if (!this.f14708e.h(eVar, z5, iOException, z5 ? this.f14711h.c(aVar) : -9223372036854775807L)) {
            cVarH = null;
        } else if (z5) {
            cVarH = d0.f12956f;
            if (zH) {
                com.google.android.exoplayer2.util.a.g(D(size) == eVar);
                if (this.f14714m.isEmpty()) {
                    this.f14722u = this.f14723v;
                }
            }
        } else {
            com.google.android.exoplayer2.util.n.h("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            cVarH = null;
        }
        if (cVarH == null) {
            long jB2 = this.f14711h.b(aVar);
            cVarH = jB2 != -9223372036854775807L ? d0.h(false, jB2) : d0.f12957g;
        }
        boolean z6 = !cVarH.c();
        this.f14710g.w(pVar, eVar.f14695c, this.f14704a, eVar.f14696d, eVar.f14697e, eVar.f14698f, eVar.f14699g, eVar.f14700h, iOException, z6);
        if (z6) {
            this.f14719r = null;
            this.f14711h.a(eVar.f14693a);
            this.f14709f.j(this);
        }
        return cVarH;
    }

    public void P() {
        Q(null);
    }

    public void Q(b bVar) {
        this.f14721t = bVar;
        this.f14716o.M();
        for (q0 q0Var : this.f14717p) {
            q0Var.M();
        }
        this.f14712k.m(this);
    }

    public void S(long j6) {
        y1.a aVar;
        this.f14723v = j6;
        if (I()) {
            this.f14722u = j6;
            return;
        }
        for (int i6 = 0; i6 < this.f14714m.size(); i6++) {
            aVar = (y1.a) this.f14714m.get(i6);
            long j7 = aVar.f14699g;
            if (j7 == j6 && aVar.f14667k == -9223372036854775807L) {
                break;
            } else {
                if (j7 > j6) {
                    break;
                }
            }
        }
        aVar = null;
        if (aVar != null ? this.f14716o.U(aVar.i(0)) : this.f14716o.V(j6, j6 < d())) {
            this.f14724w = O(this.f14716o.z(), 0);
            for (q0 q0Var : this.f14717p) {
                q0Var.V(j6, true);
            }
            return;
        }
        this.f14722u = j6;
        this.f14726y = false;
        this.f14714m.clear();
        this.f14724w = 0;
        if (this.f14712k.j()) {
            this.f14712k.f();
        } else {
            this.f14712k.g();
            R();
        }
    }

    public a T(long j6, int i6) {
        for (int i7 = 0; i7 < this.f14717p.length; i7++) {
            if (this.f14705b[i7] == i6) {
                com.google.android.exoplayer2.util.a.g(!this.f14707d[i7]);
                this.f14707d[i7] = true;
                this.f14717p[i7].V(j6, true);
                return new a(this, this.f14717p[i7], i7);
            }
        }
        throw new IllegalStateException();
    }

    @Override // w1.s0
    public boolean a() {
        return this.f14712k.j();
    }

    @Override // w1.r0
    public void b() throws IOException {
        this.f14712k.b();
        this.f14716o.J();
        if (this.f14712k.j()) {
            return;
        }
        this.f14708e.b();
    }

    public long c(long j6, s1 s1Var) {
        return this.f14708e.c(j6, s1Var);
    }

    @Override // w1.s0
    public long d() {
        if (I()) {
            return this.f14722u;
        }
        if (this.f14726y) {
            return Long.MIN_VALUE;
        }
        return F().f14700h;
    }

    @Override // w1.r0
    public int e(t0 t0Var, com.google.android.exoplayer2.decoder.j jVar, boolean z5) {
        if (I()) {
            return -3;
        }
        y1.a aVar = this.f14725x;
        if (aVar != null && aVar.i(0) <= this.f14716o.z()) {
            return -3;
        }
        J();
        return this.f14716o.N(t0Var, jVar, z5, this.f14726y);
    }

    @Override // w1.s0
    public long f() {
        if (this.f14726y) {
            return Long.MIN_VALUE;
        }
        if (I()) {
            return this.f14722u;
        }
        long jMax = this.f14723v;
        y1.a aVarF = F();
        if (!aVarF.h()) {
            if (this.f14714m.size() > 1) {
                aVarF = (y1.a) this.f14714m.get(r2.size() - 2);
            } else {
                aVarF = null;
            }
        }
        if (aVarF != null) {
            jMax = Math.max(jMax, aVarF.f14700h);
        }
        return Math.max(jMax, this.f14716o.w());
    }

    @Override // w1.r0
    public boolean g() {
        return !I() && this.f14716o.H(this.f14726y);
    }

    @Override // w1.s0
    public boolean h(long j6) {
        List listEmptyList;
        long j7;
        if (this.f14726y || this.f14712k.j() || this.f14712k.i()) {
            return false;
        }
        boolean zI = I();
        if (zI) {
            listEmptyList = Collections.emptyList();
            j7 = this.f14722u;
        } else {
            listEmptyList = this.f14715n;
            j7 = F().f14700h;
        }
        this.f14708e.f(j6, j7, listEmptyList, this.f14713l);
        g gVar = this.f14713l;
        boolean z5 = gVar.f14703b;
        e eVar = gVar.f14702a;
        gVar.a();
        if (z5) {
            this.f14722u = -9223372036854775807L;
            this.f14726y = true;
            return true;
        }
        if (eVar == null) {
            return false;
        }
        this.f14719r = eVar;
        if (H(eVar)) {
            y1.a aVar = (y1.a) eVar;
            if (zI) {
                long j8 = aVar.f14699g;
                long j9 = this.f14722u;
                if (j8 != j9) {
                    this.f14716o.X(j9);
                    for (q0 q0Var : this.f14717p) {
                        q0Var.X(this.f14722u);
                    }
                }
                this.f14722u = -9223372036854775807L;
            }
            aVar.k(this.f14718q);
            this.f14714m.add(aVar);
        } else if (eVar instanceof l) {
            ((l) eVar).g(this.f14718q);
        }
        this.f14710g.A(new p(eVar.f14693a, eVar.f14694b, this.f14712k.n(eVar, this, this.f14711h.d(eVar.f14695c))), eVar.f14695c, this.f14704a, eVar.f14696d, eVar.f14697e, eVar.f14698f, eVar.f14699g, eVar.f14700h);
        return true;
    }

    @Override // w1.s0
    public void i(long j6) {
        if (this.f14712k.i() || I()) {
            return;
        }
        if (!this.f14712k.j()) {
            int iE = this.f14708e.e(j6, this.f14715n);
            if (iE < this.f14714m.size()) {
                C(iE);
                return;
            }
            return;
        }
        e eVar = (e) com.google.android.exoplayer2.util.a.e(this.f14719r);
        if (!(H(eVar) && G(this.f14714m.size() - 1)) && this.f14708e.k(j6, eVar, this.f14715n)) {
            this.f14712k.f();
            if (H(eVar)) {
                this.f14725x = (y1.a) eVar;
            }
        }
    }

    @Override // q2.d0.f
    public void j() {
        this.f14716o.P();
        for (q0 q0Var : this.f14717p) {
            q0Var.P();
        }
        this.f14708e.a();
        b bVar = this.f14721t;
        if (bVar != null) {
            bVar.e(this);
        }
    }

    @Override // w1.r0
    public int r(long j6) {
        if (I()) {
            return 0;
        }
        int iB = this.f14716o.B(j6, this.f14726y);
        y1.a aVar = this.f14725x;
        if (aVar != null) {
            iB = Math.min(iB, aVar.i(0) - this.f14716o.z());
        }
        this.f14716o.a0(iB);
        J();
        return iB;
    }

    public void t(long j6, boolean z5) {
        if (I()) {
            return;
        }
        int iU = this.f14716o.u();
        this.f14716o.n(j6, z5, true);
        int iU2 = this.f14716o.u();
        if (iU2 > iU) {
            long jV = this.f14716o.v();
            int i6 = 0;
            while (true) {
                q0[] q0VarArr = this.f14717p;
                if (i6 >= q0VarArr.length) {
                    break;
                }
                q0VarArr[i6].n(jV, z5, this.f14707d[i6]);
                i6++;
            }
        }
        B(iU2);
    }
}
