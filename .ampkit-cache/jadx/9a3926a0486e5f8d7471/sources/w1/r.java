package w1;

import android.util.Pair;
import com.google.android.exoplayer2.y1;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
public final class r extends g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final v f14427l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f14428m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final y1.c f14429n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final y1.b f14430o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f14431p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private q f14432q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f14433r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f14434s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f14435t;

    private static final class a extends n {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Object f14436e = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f14437c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f14438d;

        private a(y1 y1Var, Object obj, Object obj2) {
            super(y1Var);
            this.f14437c = obj;
            this.f14438d = obj2;
        }

        public static a t(com.google.android.exoplayer2.w0 w0Var) {
            return new a(new b(w0Var), y1.c.f4961q, f14436e);
        }

        public static a u(y1 y1Var, Object obj, Object obj2) {
            return new a(y1Var, obj, obj2);
        }

        @Override // w1.n, com.google.android.exoplayer2.y1
        public int b(Object obj) {
            Object obj2;
            y1 y1Var = this.f14296b;
            if (f14436e.equals(obj) && (obj2 = this.f14438d) != null) {
                obj = obj2;
            }
            return y1Var.b(obj);
        }

        @Override // w1.n, com.google.android.exoplayer2.y1
        public y1.b g(int i6, y1.b bVar, boolean z5) {
            this.f14296b.g(i6, bVar, z5);
            if (com.google.android.exoplayer2.util.s0.c(bVar.f4956b, this.f14438d) && z5) {
                bVar.f4956b = f14436e;
            }
            return bVar;
        }

        @Override // w1.n, com.google.android.exoplayer2.y1
        public Object l(int i6) {
            Object objL = this.f14296b.l(i6);
            return com.google.android.exoplayer2.util.s0.c(objL, this.f14438d) ? f14436e : objL;
        }

        @Override // w1.n, com.google.android.exoplayer2.y1
        public y1.c n(int i6, y1.c cVar, long j6) {
            this.f14296b.n(i6, cVar, j6);
            if (com.google.android.exoplayer2.util.s0.c(cVar.f4963a, this.f14437c)) {
                cVar.f4963a = y1.c.f4961q;
            }
            return cVar;
        }

        public a s(y1 y1Var) {
            return new a(y1Var, this.f14437c, this.f14438d);
        }
    }

    public static final class b extends y1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.w0 f14439b;

        public b(com.google.android.exoplayer2.w0 w0Var) {
            this.f14439b = w0Var;
        }

        @Override // com.google.android.exoplayer2.y1
        public int b(Object obj) {
            return obj == a.f14436e ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.y1
        public y1.b g(int i6, y1.b bVar, boolean z5) {
            return bVar.m(z5 ? 0 : null, z5 ? a.f14436e : null, 0, -9223372036854775807L, 0L);
        }

        @Override // com.google.android.exoplayer2.y1
        public int i() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.y1
        public Object l(int i6) {
            return a.f14436e;
        }

        @Override // com.google.android.exoplayer2.y1
        public y1.c n(int i6, y1.c cVar, long j6) {
            cVar.e(y1.c.f4961q, this.f14439b, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, false, 0L, -9223372036854775807L, 0, 0, 0L);
            cVar.f4973k = true;
            return cVar;
        }

        @Override // com.google.android.exoplayer2.y1
        public int o() {
            return 1;
        }
    }

    public r(v vVar, boolean z5) {
        this.f14427l = vVar;
        this.f14428m = z5 && vVar.f();
        this.f14429n = new y1.c();
        this.f14430o = new y1.b();
        y1 y1VarG = vVar.g();
        if (y1VarG == null) {
            this.f14431p = a.t(vVar.a());
        } else {
            this.f14431p = a.u(y1VarG, null, null);
            this.f14435t = true;
        }
    }

    private Object L(Object obj) {
        return (this.f14431p.f14438d == null || !this.f14431p.f14438d.equals(obj)) ? obj : a.f14436e;
    }

    private Object M(Object obj) {
        return (this.f14431p.f14438d == null || !obj.equals(a.f14436e)) ? obj : this.f14431p.f14438d;
    }

    private void Q(long j6) {
        q qVar = this.f14432q;
        int iB = this.f14431p.b(qVar.f14390b.f14464a);
        if (iB == -1) {
            return;
        }
        long j7 = this.f14431p.f(iB, this.f14430o).f4958d;
        if (j7 != -9223372036854775807L && j6 >= j7) {
            j6 = Math.max(0L, j7 - 1);
        }
        qVar.w(j6);
    }

    @Override // w1.g, w1.a
    public void A(q2.i0 i0Var) {
        super.A(i0Var);
        if (this.f14428m) {
            return;
        }
        this.f14433r = true;
        J(null, this.f14427l);
    }

    @Override // w1.g, w1.a
    public void C() {
        this.f14434s = false;
        this.f14433r = false;
        super.C();
    }

    @Override // w1.v
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public q o(v.a aVar, q2.b bVar, long j6) {
        q qVar = new q(this.f14427l, aVar, bVar, j6);
        if (this.f14434s) {
            qVar.e(aVar.a(M(aVar.f14464a)));
        } else {
            this.f14432q = qVar;
            if (!this.f14433r) {
                this.f14433r = true;
                J(null, this.f14427l);
            }
        }
        return qVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w1.g
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public v.a E(Void r12, v.a aVar) {
        return aVar.a(L(aVar.f14464a));
    }

    public y1 O() {
        return this.f14431p;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // w1.g
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void H(Void r12, v vVar, y1 y1Var) {
        v.a aVarA;
        if (this.f14434s) {
            this.f14431p = this.f14431p.s(y1Var);
            q qVar = this.f14432q;
            if (qVar != null) {
                Q(qVar.k());
            }
        } else {
            if (!y1Var.p()) {
                y1Var.m(0, this.f14429n);
                long jB = this.f14429n.b();
                q qVar2 = this.f14432q;
                if (qVar2 != null) {
                    long jP = qVar2.p();
                    long j6 = jP != 0 ? jP : jB;
                    y1.c cVar = this.f14429n;
                    Object obj = cVar.f4963a;
                    Pair pairJ = y1Var.j(cVar, this.f14430o, 0, j6);
                    Object obj2 = pairJ.first;
                    long jLongValue = ((Long) pairJ.second).longValue();
                    this.f14431p = this.f14435t ? this.f14431p.s(y1Var) : a.u(y1Var, obj, obj2);
                    q qVar3 = this.f14432q;
                    if (qVar3 != null) {
                        Q(jLongValue);
                        v.a aVar = qVar3.f14390b;
                        aVarA = aVar.a(M(aVar.f14464a));
                    }
                }
                this.f14435t = true;
                this.f14434s = true;
                B(this.f14431p);
                if (aVarA == null) {
                    ((q) com.google.android.exoplayer2.util.a.e(this.f14432q)).e(aVarA);
                    return;
                }
                return;
            }
            this.f14431p = this.f14435t ? this.f14431p.s(y1Var) : a.u(y1Var, y1.c.f4961q, a.f14436e);
        }
        aVarA = null;
        this.f14435t = true;
        this.f14434s = true;
        B(this.f14431p);
        if (aVarA == null) {
        }
    }

    @Override // w1.v
    public com.google.android.exoplayer2.w0 a() {
        return this.f14427l.a();
    }

    @Override // w1.g, w1.v
    public void e() {
    }

    @Override // w1.v
    public void i(t tVar) {
        ((q) tVar).x();
        if (tVar == this.f14432q) {
            this.f14432q = null;
        }
    }
}
