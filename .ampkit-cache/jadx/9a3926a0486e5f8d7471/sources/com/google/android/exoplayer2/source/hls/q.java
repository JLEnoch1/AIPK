package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseIntArray;
import c1.a0;
import c1.x;
import c1.z;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.drm.v;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.source.hls.f;
import com.google.android.exoplayer2.t0;
import com.google.android.exoplayer2.util.y;
import com.google.common.collect.m0;
import com.google.common.collect.y;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import n1.a;
import q2.c0;
import q2.d0;
import w1.e0;
import w1.q0;
import w1.r0;
import w1.s0;
import w1.x0;
import w1.y0;

/* JADX INFO: loaded from: classes.dex */
final class q implements d0.b, d0.f, s0, c1.k, q0.b {
    private static final Set Z = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 4)));
    private a0 A;
    private int B;
    private int C;
    private boolean D;
    private boolean E;
    private int F;
    private com.google.android.exoplayer2.s0 G;
    private com.google.android.exoplayer2.s0 H;
    private boolean I;
    private y0 J;
    private Set K;
    private int[] L;
    private int M;
    private boolean N;
    private boolean[] O;
    private boolean[] P;
    private long Q;
    private long R;
    private boolean S;
    private boolean T;
    private boolean U;
    private boolean V;
    private long W;
    private com.google.android.exoplayer2.drm.k X;
    private j Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f4466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f4467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q2.b f4468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.exoplayer2.s0 f4469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v f4470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t.a f4471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c0 f4472h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final e0.a f4474l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f4475m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayList f4477o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f4478p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Runnable f4479q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Runnable f4480r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Handler f4481s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ArrayList f4482t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Map f4483u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private y1.e f4484v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private d[] f4485w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Set f4487y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private SparseIntArray f4488z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d0 f4473k = new d0("Loader:HlsSampleStreamWrapper");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final f.b f4476n = new f.b();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int[] f4486x = new int[0];

    public interface b extends s0.a {
        void b();

        void m(Uri uri);
    }

    private static class c implements a0 {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.android.exoplayer2.s0 f4489g = new s0.b().e0("application/id3").E();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final com.google.android.exoplayer2.s0 f4490h = new s0.b().e0("application/x-emsg").E();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p1.b f4491a = new p1.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a0 f4492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.android.exoplayer2.s0 f4493c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.google.android.exoplayer2.s0 f4494d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f4495e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f4496f;

        public c(a0 a0Var, int i6) {
            com.google.android.exoplayer2.s0 s0Var;
            this.f4492b = a0Var;
            if (i6 == 1) {
                s0Var = f4489g;
            } else {
                if (i6 != 3) {
                    StringBuilder sb = new StringBuilder(33);
                    sb.append("Unknown metadataType: ");
                    sb.append(i6);
                    throw new IllegalArgumentException(sb.toString());
                }
                s0Var = f4490h;
            }
            this.f4493c = s0Var;
            this.f4495e = new byte[0];
            this.f4496f = 0;
        }

        private boolean g(p1.a aVar) {
            com.google.android.exoplayer2.s0 s0VarB = aVar.b();
            return s0VarB != null && com.google.android.exoplayer2.util.s0.c(this.f4493c.f4184n, s0VarB.f4184n);
        }

        private void h(int i6) {
            byte[] bArr = this.f4495e;
            if (bArr.length < i6) {
                this.f4495e = Arrays.copyOf(bArr, i6 + (i6 / 2));
            }
        }

        private y i(int i6, int i7) {
            int i8 = this.f4496f - i7;
            y yVar = new y(Arrays.copyOfRange(this.f4495e, i8 - i6, i8));
            byte[] bArr = this.f4495e;
            System.arraycopy(bArr, i8, bArr, 0, i7);
            this.f4496f = i7;
            return yVar;
        }

        @Override // c1.a0
        public /* synthetic */ void a(y yVar, int i6) {
            z.b(this, yVar, i6);
        }

        @Override // c1.a0
        public /* synthetic */ int b(q2.h hVar, int i6, boolean z5) {
            return z.a(this, hVar, i6, z5);
        }

        @Override // c1.a0
        public int c(q2.h hVar, int i6, boolean z5, int i7) throws EOFException {
            h(this.f4496f + i6);
            int i8 = hVar.read(this.f4495e, this.f4496f, i6);
            if (i8 != -1) {
                this.f4496f += i8;
                return i8;
            }
            if (z5) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // c1.a0
        public void d(long j6, int i6, int i7, int i8, a0.a aVar) {
            com.google.android.exoplayer2.util.a.e(this.f4494d);
            y yVarI = i(i7, i8);
            if (!com.google.android.exoplayer2.util.s0.c(this.f4494d.f4184n, this.f4493c.f4184n)) {
                if (!"application/x-emsg".equals(this.f4494d.f4184n)) {
                    String strValueOf = String.valueOf(this.f4494d.f4184n);
                    com.google.android.exoplayer2.util.n.h("EmsgUnwrappingTrackOutput", strValueOf.length() != 0 ? "Ignoring sample for unsupported format: ".concat(strValueOf) : new String("Ignoring sample for unsupported format: "));
                    return;
                } else {
                    p1.a aVarC = this.f4491a.c(yVarI);
                    if (!g(aVarC)) {
                        com.google.android.exoplayer2.util.n.h("EmsgUnwrappingTrackOutput", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f4493c.f4184n, aVarC.b()));
                        return;
                    }
                    yVarI = new y((byte[]) com.google.android.exoplayer2.util.a.e(aVarC.d()));
                }
            }
            int iA = yVarI.a();
            this.f4492b.a(yVarI, iA);
            this.f4492b.d(j6, i6, iA, i8, aVar);
        }

        @Override // c1.a0
        public void e(com.google.android.exoplayer2.s0 s0Var) {
            this.f4494d = s0Var;
            this.f4492b.e(this.f4493c);
        }

        @Override // c1.a0
        public void f(y yVar, int i6, int i7) {
            h(this.f4496f + i6);
            yVar.i(this.f4495e, this.f4496f, i6);
            this.f4496f += i6;
        }
    }

    private static final class d extends q0 {
        private final Map J;
        private com.google.android.exoplayer2.drm.k K;

        private d(q2.b bVar, Looper looper, v vVar, t.a aVar, Map map) {
            super(bVar, looper, vVar, aVar);
            this.J = map;
        }

        private n1.a d0(n1.a aVar) {
            if (aVar == null) {
                return null;
            }
            int iH = aVar.h();
            int i6 = 0;
            int i7 = 0;
            while (true) {
                if (i7 >= iH) {
                    i7 = -1;
                    break;
                }
                a.b bVarG = aVar.g(i7);
                if ((bVarG instanceof s1.l) && "com.apple.streaming.transportStreamTimestamp".equals(((s1.l) bVarG).f13428b)) {
                    break;
                }
                i7++;
            }
            if (i7 == -1) {
                return aVar;
            }
            if (iH == 1) {
                return null;
            }
            a.b[] bVarArr = new a.b[iH - 1];
            while (i6 < iH) {
                if (i6 != i7) {
                    bVarArr[i6 < i7 ? i6 : i6 - 1] = aVar.g(i6);
                }
                i6++;
            }
            return new n1.a(bVarArr);
        }

        @Override // w1.q0, c1.a0
        public void d(long j6, int i6, int i7, int i8, a0.a aVar) {
            super.d(j6, i6, i7, i8, aVar);
        }

        public void e0(com.google.android.exoplayer2.drm.k kVar) {
            this.K = kVar;
            F();
        }

        public void f0(j jVar) {
            b0(jVar.f4421k);
        }

        @Override // w1.q0
        public com.google.android.exoplayer2.s0 t(com.google.android.exoplayer2.s0 s0Var) {
            com.google.android.exoplayer2.drm.k kVar;
            com.google.android.exoplayer2.drm.k kVar2 = this.K;
            if (kVar2 == null) {
                kVar2 = s0Var.f4187q;
            }
            if (kVar2 != null && (kVar = (com.google.android.exoplayer2.drm.k) this.J.get(kVar2.f3831c)) != null) {
                kVar2 = kVar;
            }
            n1.a aVarD0 = d0(s0Var.f4182l);
            if (kVar2 != s0Var.f4187q || aVarD0 != s0Var.f4182l) {
                s0Var = s0Var.e().L(kVar2).X(aVarD0).E();
            }
            return super.t(s0Var);
        }
    }

    public q(int i6, b bVar, f fVar, Map map, q2.b bVar2, long j6, com.google.android.exoplayer2.s0 s0Var, v vVar, t.a aVar, c0 c0Var, e0.a aVar2, int i7) {
        this.f4465a = i6;
        this.f4466b = bVar;
        this.f4467c = fVar;
        this.f4483u = map;
        this.f4468d = bVar2;
        this.f4469e = s0Var;
        this.f4470f = vVar;
        this.f4471g = aVar;
        this.f4472h = c0Var;
        this.f4474l = aVar2;
        this.f4475m = i7;
        Set set = Z;
        this.f4487y = new HashSet(set.size());
        this.f4488z = new SparseIntArray(set.size());
        this.f4485w = new d[0];
        this.P = new boolean[0];
        this.O = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.f4477o = arrayList;
        this.f4478p = Collections.unmodifiableList(arrayList);
        this.f4482t = new ArrayList();
        this.f4479q = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f4462a.S();
            }
        };
        this.f4480r = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f4463a.a0();
            }
        };
        this.f4481s = com.google.android.exoplayer2.util.s0.x();
        this.Q = j6;
        this.R = j6;
    }

    private boolean A(int i6) {
        for (int i7 = i6; i7 < this.f4477o.size(); i7++) {
            if (((j) this.f4477o.get(i7)).f4424n) {
                return false;
            }
        }
        j jVar = (j) this.f4477o.get(i6);
        for (int i8 = 0; i8 < this.f4485w.length; i8++) {
            if (this.f4485w[i8].z() > jVar.m(i8)) {
                return false;
            }
        }
        return true;
    }

    private static c1.h C(int i6, int i7) {
        StringBuilder sb = new StringBuilder(54);
        sb.append("Unmapped track with id ");
        sb.append(i6);
        sb.append(" of type ");
        sb.append(i7);
        com.google.android.exoplayer2.util.n.h("HlsSampleStreamWrapper", sb.toString());
        return new c1.h();
    }

    private q0 D(int i6, int i7) {
        int length = this.f4485w.length;
        boolean z5 = true;
        if (i7 != 1 && i7 != 2) {
            z5 = false;
        }
        d dVar = new d(this.f4468d, this.f4481s.getLooper(), this.f4470f, this.f4471g, this.f4483u);
        if (z5) {
            dVar.e0(this.X);
        }
        dVar.W(this.W);
        j jVar = this.Y;
        if (jVar != null) {
            dVar.f0(jVar);
        }
        dVar.Z(this);
        int i8 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.f4486x, i8);
        this.f4486x = iArrCopyOf;
        iArrCopyOf[length] = i6;
        this.f4485w = (d[]) com.google.android.exoplayer2.util.s0.w0(this.f4485w, dVar);
        boolean[] zArrCopyOf = Arrays.copyOf(this.P, i8);
        this.P = zArrCopyOf;
        zArrCopyOf[length] = z5;
        this.N |= z5;
        this.f4487y.add(Integer.valueOf(i7));
        this.f4488z.append(i7, length);
        if (M(i7) > M(this.B)) {
            this.C = length;
            this.B = i7;
        }
        this.O = Arrays.copyOf(this.O, i8);
        return dVar;
    }

    private y0 E(x0[] x0VarArr) {
        for (int i6 = 0; i6 < x0VarArr.length; i6++) {
            x0 x0Var = x0VarArr[i6];
            com.google.android.exoplayer2.s0[] s0VarArr = new com.google.android.exoplayer2.s0[x0Var.f14506a];
            for (int i7 = 0; i7 < x0Var.f14506a; i7++) {
                com.google.android.exoplayer2.s0 s0VarE = x0Var.e(i7);
                s0VarArr[i7] = s0VarE.f(this.f4470f.d(s0VarE));
            }
            x0VarArr[i6] = new x0(s0VarArr);
        }
        return new y0(x0VarArr);
    }

    private static com.google.android.exoplayer2.s0 F(com.google.android.exoplayer2.s0 s0Var, com.google.android.exoplayer2.s0 s0Var2, boolean z5) {
        if (s0Var == null) {
            return s0Var2;
        }
        String strJ = com.google.android.exoplayer2.util.s0.J(s0Var.f4181k, com.google.android.exoplayer2.util.q.j(s0Var2.f4184n));
        String strE = com.google.android.exoplayer2.util.q.e(strJ);
        s0.b bVarQ = s0Var2.e().S(s0Var.f4173a).U(s0Var.f4174b).V(s0Var.f4175c).g0(s0Var.f4176d).c0(s0Var.f4177e).G(z5 ? s0Var.f4178f : -1).Z(z5 ? s0Var.f4179g : -1).I(strJ).j0(s0Var.f4189s).Q(s0Var.f4190t);
        if (strE != null) {
            bVarQ.e0(strE);
        }
        int i6 = s0Var.A;
        if (i6 != -1) {
            bVarQ.H(i6);
        }
        n1.a aVarF = s0Var.f4182l;
        if (aVarF != null) {
            n1.a aVar = s0Var2.f4182l;
            if (aVar != null) {
                aVarF = aVar.f(aVarF);
            }
            bVarQ.X(aVarF);
        }
        return bVarQ.E();
    }

    private void G(int i6) {
        com.google.android.exoplayer2.util.a.g(!this.f4473k.j());
        while (true) {
            if (i6 >= this.f4477o.size()) {
                i6 = -1;
                break;
            } else if (A(i6)) {
                break;
            } else {
                i6++;
            }
        }
        if (i6 == -1) {
            return;
        }
        long j6 = K().f14700h;
        j jVarH = H(i6);
        if (this.f4477o.isEmpty()) {
            this.R = this.Q;
        } else {
            ((j) m0.c(this.f4477o)).o();
        }
        this.U = false;
        this.f4474l.D(this.B, jVarH.f14699g, j6);
    }

    private j H(int i6) {
        j jVar = (j) this.f4477o.get(i6);
        ArrayList arrayList = this.f4477o;
        com.google.android.exoplayer2.util.s0.E0(arrayList, i6, arrayList.size());
        for (int i7 = 0; i7 < this.f4485w.length; i7++) {
            this.f4485w[i7].r(jVar.m(i7));
        }
        return jVar;
    }

    private boolean I(j jVar) {
        int i6 = jVar.f4421k;
        int length = this.f4485w.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (this.O[i7] && this.f4485w[i7].L() == i6) {
                return false;
            }
        }
        return true;
    }

    private static boolean J(com.google.android.exoplayer2.s0 s0Var, com.google.android.exoplayer2.s0 s0Var2) {
        String str = s0Var.f4184n;
        String str2 = s0Var2.f4184n;
        int iJ = com.google.android.exoplayer2.util.q.j(str);
        if (iJ != 3) {
            return iJ == com.google.android.exoplayer2.util.q.j(str2);
        }
        if (com.google.android.exoplayer2.util.s0.c(str, str2)) {
            return !("application/cea-608".equals(str) || "application/cea-708".equals(str)) || s0Var.F == s0Var2.F;
        }
        return false;
    }

    private j K() {
        return (j) this.f4477o.get(r0.size() - 1);
    }

    private a0 L(int i6, int i7) {
        com.google.android.exoplayer2.util.a.a(Z.contains(Integer.valueOf(i7)));
        int i8 = this.f4488z.get(i7, -1);
        if (i8 == -1) {
            return null;
        }
        if (this.f4487y.add(Integer.valueOf(i7))) {
            this.f4486x[i8] = i6;
        }
        return this.f4486x[i8] == i6 ? this.f4485w[i8] : C(i6, i7);
    }

    private static int M(int i6) {
        if (i6 == 1) {
            return 2;
        }
        if (i6 != 2) {
            return i6 != 3 ? 0 : 1;
        }
        return 3;
    }

    private void N(j jVar) {
        this.Y = jVar;
        this.G = jVar.f14696d;
        this.R = -9223372036854775807L;
        this.f4477o.add(jVar);
        y.a aVarBuilder = com.google.common.collect.y.builder();
        for (d dVar : this.f4485w) {
            aVarBuilder.a(Integer.valueOf(dVar.D()));
        }
        jVar.n(this, aVarBuilder.j());
        for (d dVar2 : this.f4485w) {
            dVar2.f0(jVar);
            if (jVar.f4424n) {
                dVar2.c0();
            }
        }
    }

    private static boolean O(y1.e eVar) {
        return eVar instanceof j;
    }

    private boolean P() {
        return this.R != -9223372036854775807L;
    }

    private void R() {
        int i6 = this.J.f14514a;
        int[] iArr = new int[i6];
        this.L = iArr;
        Arrays.fill(iArr, -1);
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = 0;
            while (true) {
                d[] dVarArr = this.f4485w;
                if (i8 >= dVarArr.length) {
                    break;
                }
                if (J((com.google.android.exoplayer2.s0) com.google.android.exoplayer2.util.a.i(dVarArr[i8].C()), this.J.e(i7).e(0))) {
                    this.L[i7] = i8;
                    break;
                }
                i8++;
            }
        }
        Iterator it = this.f4482t.iterator();
        while (it.hasNext()) {
            ((m) it.next()).a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        if (!this.I && this.L == null && this.D) {
            for (d dVar : this.f4485w) {
                if (dVar.C() == null) {
                    return;
                }
            }
            if (this.J != null) {
                R();
                return;
            }
            z();
            j0();
            this.f4466b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        this.D = true;
        S();
    }

    private void e0() {
        for (d dVar : this.f4485w) {
            dVar.S(this.S);
        }
        this.S = false;
    }

    private boolean f0(long j6) {
        int length = this.f4485w.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (!this.f4485w[i6].V(j6, false) && (this.P[i6] || !this.N)) {
                return false;
            }
        }
        return true;
    }

    private void j0() {
        this.E = true;
    }

    private void o0(r0[] r0VarArr) {
        this.f4482t.clear();
        for (r0 r0Var : r0VarArr) {
            if (r0Var != null) {
                this.f4482t.add((m) r0Var);
            }
        }
    }

    private void x() {
        com.google.android.exoplayer2.util.a.g(this.E);
        com.google.android.exoplayer2.util.a.e(this.J);
        com.google.android.exoplayer2.util.a.e(this.K);
    }

    private void z() {
        int length = this.f4485w.length;
        int i6 = 0;
        int i7 = 6;
        int i8 = -1;
        while (true) {
            if (i6 >= length) {
                break;
            }
            String str = ((com.google.android.exoplayer2.s0) com.google.android.exoplayer2.util.a.i(this.f4485w[i6].C())).f4184n;
            int i9 = com.google.android.exoplayer2.util.q.q(str) ? 2 : com.google.android.exoplayer2.util.q.n(str) ? 1 : com.google.android.exoplayer2.util.q.p(str) ? 3 : 6;
            if (M(i9) > M(i7)) {
                i8 = i6;
                i7 = i9;
            } else if (i9 == i7 && i8 != -1) {
                i8 = -1;
            }
            i6++;
        }
        x0 x0VarF = this.f4467c.f();
        int i10 = x0VarF.f14506a;
        this.M = -1;
        this.L = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            this.L[i11] = i11;
        }
        x0[] x0VarArr = new x0[length];
        for (int i12 = 0; i12 < length; i12++) {
            com.google.android.exoplayer2.s0 s0Var = (com.google.android.exoplayer2.s0) com.google.android.exoplayer2.util.a.i(this.f4485w[i12].C());
            if (i12 == i8) {
                com.google.android.exoplayer2.s0[] s0VarArr = new com.google.android.exoplayer2.s0[i10];
                if (i10 == 1) {
                    s0VarArr[0] = s0Var.i(x0VarF.e(0));
                } else {
                    for (int i13 = 0; i13 < i10; i13++) {
                        s0VarArr[i13] = F(x0VarF.e(i13), s0Var, true);
                    }
                }
                x0VarArr[i12] = new x0(s0VarArr);
                this.M = i12;
            } else {
                x0VarArr[i12] = new x0(F((i7 == 2 && com.google.android.exoplayer2.util.q.n(s0Var.f4184n)) ? this.f4469e : null, s0Var, false));
            }
        }
        this.J = E(x0VarArr);
        com.google.android.exoplayer2.util.a.g(this.K == null);
        this.K = Collections.emptySet();
    }

    public void B() {
        if (this.E) {
            return;
        }
        h(this.Q);
    }

    public boolean Q(int i6) {
        return !P() && this.f4485w[i6].H(this.U);
    }

    public void T() {
        this.f4473k.b();
        this.f4467c.j();
    }

    public void U(int i6) {
        T();
        this.f4485w[i6].J();
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public void p(y1.e eVar, long j6, long j7, boolean z5) {
        this.f4484v = null;
        w1.p pVar = new w1.p(eVar.f14693a, eVar.f14694b, eVar.f(), eVar.e(), j6, j7, eVar.b());
        this.f4472h.a(eVar.f14693a);
        this.f4474l.r(pVar, eVar.f14695c, this.f4465a, eVar.f14696d, eVar.f14697e, eVar.f14698f, eVar.f14699g, eVar.f14700h);
        if (z5) {
            return;
        }
        if (P() || this.F == 0) {
            e0();
        }
        if (this.F > 0) {
            this.f4466b.j(this);
        }
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public void m(y1.e eVar, long j6, long j7) {
        this.f4484v = null;
        this.f4467c.k(eVar);
        w1.p pVar = new w1.p(eVar.f14693a, eVar.f14694b, eVar.f(), eVar.e(), j6, j7, eVar.b());
        this.f4472h.a(eVar.f14693a);
        this.f4474l.u(pVar, eVar.f14695c, this.f4465a, eVar.f14696d, eVar.f14697e, eVar.f14698f, eVar.f14699g, eVar.f14700h);
        if (this.E) {
            this.f4466b.j(this);
        } else {
            h(this.Q);
        }
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public d0.c k(y1.e eVar, long j6, long j7, IOException iOException, int i6) {
        d0.c cVarH;
        long jB = eVar.b();
        boolean zO = O(eVar);
        w1.p pVar = new w1.p(eVar.f14693a, eVar.f14694b, eVar.f(), eVar.e(), j6, j7, jB);
        c0.a aVar = new c0.a(pVar, new w1.s(eVar.f14695c, this.f4465a, eVar.f14696d, eVar.f14697e, eVar.f14698f, com.google.android.exoplayer2.p.b(eVar.f14699g), com.google.android.exoplayer2.p.b(eVar.f14700h)), iOException, i6);
        long jC = this.f4472h.c(aVar);
        boolean zI = jC != -9223372036854775807L ? this.f4467c.i(eVar, jC) : false;
        if (zI) {
            if (zO && jB == 0) {
                ArrayList arrayList = this.f4477o;
                com.google.android.exoplayer2.util.a.g(((j) arrayList.remove(arrayList.size() - 1)) == eVar);
                if (this.f4477o.isEmpty()) {
                    this.R = this.Q;
                } else {
                    ((j) m0.c(this.f4477o)).o();
                }
            }
            cVarH = d0.f12956f;
        } else {
            long jB2 = this.f4472h.b(aVar);
            cVarH = jB2 != -9223372036854775807L ? d0.h(false, jB2) : d0.f12957g;
        }
        boolean z5 = !cVarH.c();
        boolean z6 = zI;
        this.f4474l.w(pVar, eVar.f14695c, this.f4465a, eVar.f14696d, eVar.f14697e, eVar.f14698f, eVar.f14699g, eVar.f14700h, iOException, z5);
        if (z5) {
            this.f4484v = null;
            this.f4472h.a(eVar.f14693a);
        }
        if (z6) {
            if (this.E) {
                this.f4466b.j(this);
            } else {
                h(this.Q);
            }
        }
        return cVarH;
    }

    public void Y() {
        this.f4487y.clear();
    }

    public boolean Z(Uri uri, long j6) {
        return this.f4467c.l(uri, j6);
    }

    @Override // w1.s0
    public boolean a() {
        return this.f4473k.j();
    }

    @Override // w1.q0.b
    public void b(com.google.android.exoplayer2.s0 s0Var) {
        this.f4481s.post(this.f4479q);
    }

    public void b0(x0[] x0VarArr, int i6, int... iArr) {
        this.J = E(x0VarArr);
        this.K = new HashSet();
        for (int i7 : iArr) {
            this.K.add(this.J.e(i7));
        }
        this.M = i6;
        Handler handler = this.f4481s;
        final b bVar = this.f4466b;
        Objects.requireNonNull(bVar);
        handler.post(new Runnable() { // from class: com.google.android.exoplayer2.source.hls.p
            @Override // java.lang.Runnable
            public final void run() {
                bVar.b();
            }
        });
        j0();
    }

    public int c0(int i6, t0 t0Var, com.google.android.exoplayer2.decoder.j jVar, boolean z5) {
        if (P()) {
            return -3;
        }
        int i7 = 0;
        if (!this.f4477o.isEmpty()) {
            int i8 = 0;
            while (i8 < this.f4477o.size() - 1 && I((j) this.f4477o.get(i8))) {
                i8++;
            }
            com.google.android.exoplayer2.util.s0.E0(this.f4477o, 0, i8);
            j jVar2 = (j) this.f4477o.get(0);
            com.google.android.exoplayer2.s0 s0Var = jVar2.f14696d;
            if (!s0Var.equals(this.H)) {
                this.f4474l.i(this.f4465a, s0Var, jVar2.f14697e, jVar2.f14698f, jVar2.f14699g);
            }
            this.H = s0Var;
        }
        int iN = this.f4485w[i6].N(t0Var, jVar, z5, this.U);
        if (iN == -5) {
            com.google.android.exoplayer2.s0 s0VarI = (com.google.android.exoplayer2.s0) com.google.android.exoplayer2.util.a.e(t0Var.f4569b);
            if (i6 == this.C) {
                int iL = this.f4485w[i6].L();
                while (i7 < this.f4477o.size() && ((j) this.f4477o.get(i7)).f4421k != iL) {
                    i7++;
                }
                s0VarI = s0VarI.i(i7 < this.f4477o.size() ? ((j) this.f4477o.get(i7)).f14696d : (com.google.android.exoplayer2.s0) com.google.android.exoplayer2.util.a.e(this.G));
            }
            t0Var.f4569b = s0VarI;
        }
        return iN;
    }

    @Override // w1.s0
    public long d() {
        if (P()) {
            return this.R;
        }
        if (this.U) {
            return Long.MIN_VALUE;
        }
        return K().f14700h;
    }

    public void d0() {
        if (this.E) {
            for (d dVar : this.f4485w) {
                dVar.M();
            }
        }
        this.f4473k.m(this);
        this.f4481s.removeCallbacksAndMessages(null);
        this.I = true;
        this.f4482t.clear();
    }

    @Override // c1.k
    public a0 e(int i6, int i7) {
        a0 a0VarD;
        if (!Z.contains(Integer.valueOf(i7))) {
            int i8 = 0;
            while (true) {
                a0[] a0VarArr = this.f4485w;
                if (i8 >= a0VarArr.length) {
                    a0VarD = null;
                    break;
                }
                if (this.f4486x[i8] == i6) {
                    a0VarD = a0VarArr[i8];
                    break;
                }
                i8++;
            }
        } else {
            a0VarD = L(i6, i7);
        }
        if (a0VarD == null) {
            if (this.V) {
                return C(i6, i7);
            }
            a0VarD = D(i6, i7);
        }
        if (i7 != 4) {
            return a0VarD;
        }
        if (this.A == null) {
            this.A = new c(a0VarD, this.f4475m);
        }
        return this.A;
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:506)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:509)
        */
    @Override // w1.s0
    public long f() {
        /*
            r7 = this;
            boolean r0 = r7.U
            if (r0 == 0) goto L7
            r0 = -9223372036854775808
            return r0
        L7:
            boolean r0 = r7.P()
            if (r0 == 0) goto L10
            long r0 = r7.R
            return r0
        L10:
            long r0 = r7.Q
            com.google.android.exoplayer2.source.hls.j r2 = r7.K()
            boolean r3 = r2.h()
            if (r3 == 0) goto L1d
            goto L36
        L1d:
            java.util.ArrayList r2 = r7.f4477o
            int r2 = r2.size()
            r3 = 1
            if (r2 <= r3) goto L35
            java.util.ArrayList r2 = r7.f4477o
            int r3 = r2.size()
            int r3 = r3 + (-2)
            java.lang.Object r2 = r2.get(r3)
            com.google.android.exoplayer2.source.hls.j r2 = (com.google.android.exoplayer2.source.hls.j) r2
            goto L36
        L35:
            r2 = 0
        L36:
            if (r2 == 0) goto L3e
            long r2 = r2.f14700h
            long r0 = java.lang.Math.max(r0, r2)
        L3e:
            boolean r2 = r7.D
            if (r2 == 0) goto L55
            com.google.android.exoplayer2.source.hls.q$d[] r2 = r7.f4485w
            int r3 = r2.length
            r4 = 0
        L46:
            if (r4 >= r3) goto L55
            r5 = r2[r4]
            long r5 = r5.w()
            long r0 = java.lang.Math.max(r0, r5)
            int r4 = r4 + 1
            goto L46
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.q.f():long");
    }

    @Override // c1.k
    public void g() {
        this.V = true;
        this.f4481s.post(this.f4480r);
    }

    public boolean g0(long j6, boolean z5) {
        this.Q = j6;
        if (P()) {
            this.R = j6;
            return true;
        }
        if (this.D && !z5 && f0(j6)) {
            return false;
        }
        this.R = j6;
        this.U = false;
        this.f4477o.clear();
        if (this.f4473k.j()) {
            this.f4473k.f();
        } else {
            this.f4473k.g();
            e0();
        }
        return true;
    }

    @Override // w1.s0
    public boolean h(long j6) {
        List listEmptyList;
        long jMax;
        if (this.U || this.f4473k.j() || this.f4473k.i()) {
            return false;
        }
        if (P()) {
            listEmptyList = Collections.emptyList();
            jMax = this.R;
            for (d dVar : this.f4485w) {
                dVar.X(this.R);
            }
        } else {
            listEmptyList = this.f4478p;
            j jVarK = K();
            jMax = jVarK.h() ? jVarK.f14700h : Math.max(this.Q, jVarK.f14699g);
        }
        List list = listEmptyList;
        this.f4467c.d(j6, jMax, list, this.E || !list.isEmpty(), this.f4476n);
        f.b bVar = this.f4476n;
        boolean z5 = bVar.f4413b;
        y1.e eVar = bVar.f4412a;
        Uri uri = bVar.f4414c;
        bVar.a();
        if (z5) {
            this.R = -9223372036854775807L;
            this.U = true;
            return true;
        }
        if (eVar == null) {
            if (uri != null) {
                this.f4466b.m(uri);
            }
            return false;
        }
        if (O(eVar)) {
            N((j) eVar);
        }
        this.f4484v = eVar;
        this.f4474l.A(new w1.p(eVar.f14693a, eVar.f14694b, this.f4473k.n(eVar, this, this.f4472h.d(eVar.f14695c))), eVar.f14695c, this.f4465a, eVar.f14696d, eVar.f14697e, eVar.f14698f, eVar.f14699g, eVar.f14700h);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean h0(o2.j[] jVarArr, boolean[] zArr, r0[] r0VarArr, boolean[] zArr2, long j6, boolean z5) {
        boolean z6;
        x();
        int i6 = this.F;
        int i7 = 0;
        for (int i8 = 0; i8 < jVarArr.length; i8++) {
            m mVar = (m) r0VarArr[i8];
            if (mVar != null && (jVarArr[i8] == null || !zArr[i8])) {
                this.F--;
                mVar.d();
                r0VarArr[i8] = null;
            }
        }
        boolean z7 = z5 || (!this.T ? j6 == this.Q : i6 != 0);
        o2.j jVarG = this.f4467c.g();
        boolean z8 = z7;
        o2.j jVar = jVarG;
        for (int i9 = 0; i9 < jVarArr.length; i9++) {
            o2.j jVar2 = jVarArr[i9];
            if (jVar2 != null) {
                int iF = this.J.f(jVar2.k());
                if (iF == this.M) {
                    this.f4467c.p(jVar2);
                    jVar = jVar2;
                }
                if (r0VarArr[i9] == null) {
                    this.F++;
                    m mVar2 = new m(this, iF);
                    r0VarArr[i9] = mVar2;
                    zArr2[i9] = true;
                    if (this.L != null) {
                        mVar2.a();
                        if (!z8) {
                            d dVar = this.f4485w[this.L[iF]];
                            z8 = (dVar.V(j6, true) || dVar.z() == 0) ? false : true;
                        }
                    }
                }
            }
        }
        if (this.F == 0) {
            this.f4467c.m();
            this.H = null;
            this.S = true;
            this.f4477o.clear();
            if (this.f4473k.j()) {
                if (this.D) {
                    d[] dVarArr = this.f4485w;
                    int length = dVarArr.length;
                    while (i7 < length) {
                        dVarArr[i7].o();
                        i7++;
                    }
                }
                this.f4473k.f();
            } else {
                e0();
            }
        } else if (this.f4477o.isEmpty() || com.google.android.exoplayer2.util.s0.c(jVar, jVarG)) {
            z6 = z5;
            if (z8) {
                g0(j6, z6);
                while (i7 < r0VarArr.length) {
                    if (r0VarArr[i7] != null) {
                        zArr2[i7] = true;
                    }
                    i7++;
                }
            }
        } else if (!this.T) {
            long j7 = j6 < 0 ? -j6 : 0L;
            j jVarK = K();
            jVar.b(j6, j7, -9223372036854775807L, this.f4478p, this.f4467c.a(jVarK, j6));
            boolean z9 = jVar.j() != this.f4467c.f().f(jVarK.f14696d);
            if (z9) {
                this.S = true;
                z6 = true;
                z8 = true;
            }
            if (z8) {
            }
        }
        o0(r0VarArr);
        this.T = true;
        return z8;
    }

    @Override // w1.s0
    public void i(long j6) {
        if (this.f4473k.i() || P()) {
            return;
        }
        if (this.f4473k.j()) {
            com.google.android.exoplayer2.util.a.e(this.f4484v);
            if (this.f4467c.q(j6, this.f4484v, this.f4478p)) {
                this.f4473k.f();
                return;
            }
            return;
        }
        int iE = this.f4467c.e(j6, this.f4478p);
        if (iE < this.f4477o.size()) {
            G(iE);
        }
    }

    public void i0(com.google.android.exoplayer2.drm.k kVar) {
        if (com.google.android.exoplayer2.util.s0.c(this.X, kVar)) {
            return;
        }
        this.X = kVar;
        int i6 = 0;
        while (true) {
            d[] dVarArr = this.f4485w;
            if (i6 >= dVarArr.length) {
                return;
            }
            if (this.P[i6]) {
                dVarArr[i6].e0(kVar);
            }
            i6++;
        }
    }

    @Override // q2.d0.f
    public void j() {
        for (d dVar : this.f4485w) {
            dVar.P();
        }
    }

    public void k0(boolean z5) {
        this.f4467c.o(z5);
    }

    public void l0(long j6) {
        if (this.W != j6) {
            this.W = j6;
            for (d dVar : this.f4485w) {
                dVar.W(j6);
            }
        }
    }

    public int m0(int i6, long j6) {
        if (P()) {
            return 0;
        }
        d dVar = this.f4485w[i6];
        int iB = dVar.B(j6, this.U);
        dVar.a0(iB);
        return iB;
    }

    public y0 n() {
        x();
        return this.J;
    }

    public void n0(int i6) {
        x();
        com.google.android.exoplayer2.util.a.e(this.L);
        int i7 = this.L[i6];
        com.google.android.exoplayer2.util.a.g(this.O[i7]);
        this.O[i7] = false;
    }

    @Override // c1.k
    public void r(x xVar) {
    }

    public void s() throws f1 {
        T();
        if (this.U && !this.E) {
            throw new f1("Loading finished before preparation is complete.");
        }
    }

    public void t(long j6, boolean z5) {
        if (!this.D || P()) {
            return;
        }
        int length = this.f4485w.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f4485w[i6].n(j6, z5, this.O[i6]);
        }
    }

    public int y(int i6) {
        x();
        com.google.android.exoplayer2.util.a.e(this.L);
        int i7 = this.L[i6];
        if (i7 == -1) {
            return this.K.contains(this.J.e(i6)) ? -3 : -2;
        }
        boolean[] zArr = this.O;
        if (zArr[i7]) {
            return -2;
        }
        zArr[i7] = true;
        return i7;
    }
}
