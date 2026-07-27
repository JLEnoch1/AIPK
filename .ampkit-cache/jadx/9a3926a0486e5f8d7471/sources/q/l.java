package q;

import p.d;
import p.e;
import q.f;
import q.m;

/* JADX INFO: loaded from: classes.dex */
public class l extends m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f12911k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f12912l;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12913a;

        static {
            int[] iArr = new int[m.b.values().length];
            f12913a = iArr;
            try {
                iArr[m.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12913a[m.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12913a[m.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(p.e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f12911k = fVar;
        this.f12912l = null;
        this.f12921h.f12892e = f.a.TOP;
        this.f12922i.f12892e = f.a.BOTTOM;
        fVar.f12892e = f.a.BASELINE;
        this.f12919f = 1;
    }

    @Override // q.m, q.d
    public void a(d dVar) {
        int i6;
        float fR;
        int i7 = a.f12913a[this.f12923j.ordinal()];
        if (i7 == 1) {
            p(dVar);
        } else if (i7 == 2) {
            o(dVar);
        } else if (i7 == 3) {
            p.e eVar = this.f12915b;
            n(dVar, eVar.C, eVar.E, 1);
            return;
        }
        g gVar = this.f12918e;
        if (gVar.f12890c && !gVar.f12897j && this.f12917d == e.b.MATCH_CONSTRAINT) {
            p.e eVar2 = this.f12915b;
            int i8 = eVar2.f12778m;
            if (i8 == 2) {
                p.e eVarE = eVar2.E();
                if (eVarE != null) {
                    if (eVarE.f12764f.f12918e.f12897j) {
                        i6 = (int) ((r7.f12894g * this.f12915b.f12792t) + 0.5f);
                        this.f12918e.d(i6);
                    }
                }
            } else if (i8 == 3 && eVar2.f12762e.f12918e.f12897j) {
                int iS = eVar2.s();
                if (iS == -1) {
                    fR = r7.f12762e.f12918e.f12894g / this.f12915b.r();
                    i6 = (int) (fR + 0.5f);
                    this.f12918e.d(i6);
                } else if (iS != 0) {
                    if (iS != 1) {
                        i6 = 0;
                        this.f12918e.d(i6);
                    }
                    fR = r7.f12762e.f12918e.f12894g / this.f12915b.r();
                    i6 = (int) (fR + 0.5f);
                    this.f12918e.d(i6);
                } else {
                    fR = r7.f12762e.f12918e.f12894g * this.f12915b.r();
                    i6 = (int) (fR + 0.5f);
                    this.f12918e.d(i6);
                }
            }
        }
        f fVar = this.f12921h;
        if (fVar.f12890c) {
            f fVar2 = this.f12922i;
            if (fVar2.f12890c) {
                if (fVar.f12897j && fVar2.f12897j && this.f12918e.f12897j) {
                    return;
                }
                if (!this.f12918e.f12897j && this.f12917d == e.b.MATCH_CONSTRAINT) {
                    p.e eVar3 = this.f12915b;
                    if (eVar3.f12776l == 0 && !eVar3.V()) {
                        f fVar3 = (f) this.f12921h.f12899l.get(0);
                        f fVar4 = (f) this.f12922i.f12899l.get(0);
                        int i9 = fVar3.f12894g;
                        f fVar5 = this.f12921h;
                        int i10 = i9 + fVar5.f12893f;
                        int i11 = fVar4.f12894g + this.f12922i.f12893f;
                        fVar5.d(i10);
                        this.f12922i.d(i11);
                        this.f12918e.d(i11 - i10);
                        return;
                    }
                }
                if (!this.f12918e.f12897j && this.f12917d == e.b.MATCH_CONSTRAINT && this.f12914a == 1 && this.f12921h.f12899l.size() > 0 && this.f12922i.f12899l.size() > 0) {
                    f fVar6 = (f) this.f12921h.f12899l.get(0);
                    int i12 = (((f) this.f12922i.f12899l.get(0)).f12894g + this.f12922i.f12893f) - (fVar6.f12894g + this.f12921h.f12893f);
                    g gVar2 = this.f12918e;
                    int i13 = gVar2.f12900m;
                    if (i12 < i13) {
                        gVar2.d(i12);
                    } else {
                        gVar2.d(i13);
                    }
                }
                if (this.f12918e.f12897j && this.f12921h.f12899l.size() > 0 && this.f12922i.f12899l.size() > 0) {
                    f fVar7 = (f) this.f12921h.f12899l.get(0);
                    f fVar8 = (f) this.f12922i.f12899l.get(0);
                    int i14 = fVar7.f12894g + this.f12921h.f12893f;
                    int i15 = fVar8.f12894g + this.f12922i.f12893f;
                    float fI = this.f12915b.I();
                    if (fVar7 == fVar8) {
                        i14 = fVar7.f12894g;
                        i15 = fVar8.f12894g;
                        fI = 0.5f;
                    }
                    this.f12921h.d((int) (i14 + 0.5f + (((i15 - i14) - this.f12918e.f12894g) * fI)));
                    this.f12922i.d(this.f12921h.f12894g + this.f12918e.f12894g);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x02d9, code lost:
    
        if (r10.f12915b.Q() != false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x02db, code lost:
    
        r0 = r10.f12911k;
        r1 = r10.f12921h;
        r2 = r10.f12912l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x035e, code lost:
    
        if (r10.f12915b.Q() != false) goto L110;
     */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03d5 A[PHI: r0
      0x03d5: PHI (r0v32 q.j) = (r0v23 q.j), (r0v47 q.j) binds: [B:150:0x03d3, B:124:0x032e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    @Override // q.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void d() {
        p.e eVarE;
        j jVar;
        f fVar;
        f fVar2;
        g gVar;
        m mVar;
        f fVar3;
        f fVar4;
        int iL;
        p.e eVarE2;
        p.e eVar = this.f12915b;
        if (eVar.f12754a) {
            this.f12918e.d(eVar.t());
        }
        if (!this.f12918e.f12897j) {
            this.f12917d = this.f12915b.K();
            if (this.f12915b.Q()) {
                this.f12912l = new q.a(this);
            }
            e.b bVar = this.f12917d;
            if (bVar != e.b.MATCH_CONSTRAINT) {
                if (bVar == e.b.MATCH_PARENT && (eVarE2 = this.f12915b.E()) != null && eVarE2.K() == e.b.FIXED) {
                    int iT = (eVarE2.t() - this.f12915b.C.b()) - this.f12915b.E.b();
                    b(this.f12921h, eVarE2.f12764f.f12921h, this.f12915b.C.b());
                    b(this.f12922i, eVarE2.f12764f.f12922i, -this.f12915b.E.b());
                    this.f12918e.d(iT);
                    return;
                }
                if (this.f12917d == e.b.FIXED) {
                    this.f12918e.d(this.f12915b.t());
                }
            }
        } else if (this.f12917d == e.b.MATCH_PARENT && (eVarE = this.f12915b.E()) != null && eVarE.K() == e.b.FIXED) {
            b(this.f12921h, eVarE.f12764f.f12921h, this.f12915b.C.b());
            b(this.f12922i, eVarE.f12764f.f12922i, -this.f12915b.E.b());
            return;
        }
        g gVar2 = this.f12918e;
        boolean z5 = gVar2.f12897j;
        if (z5) {
            p.e eVar2 = this.f12915b;
            if (eVar2.f12754a) {
                p.d[] dVarArr = eVar2.J;
                p.d dVar = dVarArr[2];
                p.d dVar2 = dVar.f12748d;
                if (dVar2 != null && dVarArr[3].f12748d != null) {
                    if (eVar2.V()) {
                        this.f12921h.f12893f = this.f12915b.J[2].b();
                        this.f12922i.f12893f = -this.f12915b.J[3].b();
                    } else {
                        f fVarH = h(this.f12915b.J[2]);
                        if (fVarH != null) {
                            b(this.f12921h, fVarH, this.f12915b.J[2].b());
                        }
                        f fVarH2 = h(this.f12915b.J[3]);
                        if (fVarH2 != null) {
                            b(this.f12922i, fVarH2, -this.f12915b.J[3].b());
                        }
                        this.f12921h.f12889b = true;
                        this.f12922i.f12889b = true;
                    }
                    if (!this.f12915b.Q()) {
                        return;
                    }
                } else if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 == null) {
                        return;
                    }
                    b(this.f12921h, fVarH3, this.f12915b.J[2].b());
                    b(this.f12922i, this.f12921h, this.f12918e.f12894g);
                    if (!this.f12915b.Q()) {
                        return;
                    }
                } else {
                    p.d dVar3 = dVarArr[3];
                    if (dVar3.f12748d != null) {
                        f fVarH4 = h(dVar3);
                        if (fVarH4 != null) {
                            b(this.f12922i, fVarH4, -this.f12915b.J[3].b());
                            b(this.f12921h, this.f12922i, -this.f12918e.f12894g);
                        }
                        if (!this.f12915b.Q()) {
                            return;
                        }
                    } else {
                        p.d dVar4 = dVarArr[4];
                        if (dVar4.f12748d != null) {
                            f fVarH5 = h(dVar4);
                            if (fVarH5 != null) {
                                b(this.f12911k, fVarH5, 0);
                                b(this.f12921h, this.f12911k, -this.f12915b.l());
                                fVar3 = this.f12922i;
                                fVar4 = this.f12921h;
                                iL = this.f12918e.f12894g;
                                b(fVar3, fVar4, iL);
                                return;
                            }
                            return;
                        }
                        if ((eVar2 instanceof p.h) || eVar2.E() == null || this.f12915b.k(d.b.CENTER).f12748d != null) {
                            return;
                        }
                        b(this.f12921h, this.f12915b.E().f12764f.f12921h, this.f12915b.P());
                        b(this.f12922i, this.f12921h, this.f12918e.f12894g);
                        if (!this.f12915b.Q()) {
                            return;
                        }
                    }
                }
                fVar3 = this.f12911k;
                fVar4 = this.f12921h;
                iL = this.f12915b.l();
                b(fVar3, fVar4, iL);
                return;
            }
        }
        if (z5 || this.f12917d != e.b.MATCH_CONSTRAINT) {
            gVar2.b(this);
        } else {
            p.e eVar3 = this.f12915b;
            int i6 = eVar3.f12778m;
            if (i6 == 2) {
                p.e eVarE3 = eVar3.E();
                if (eVarE3 != null) {
                    mVar = eVarE3.f12764f;
                    g gVar3 = mVar.f12918e;
                    this.f12918e.f12899l.add(gVar3);
                    gVar3.f12898k.add(this.f12918e);
                    g gVar4 = this.f12918e;
                    gVar4.f12889b = true;
                    gVar4.f12898k.add(this.f12921h);
                    this.f12918e.f12898k.add(this.f12922i);
                }
            } else if (i6 == 3 && !eVar3.V()) {
                p.e eVar4 = this.f12915b;
                if (eVar4.f12776l != 3) {
                    mVar = eVar4.f12762e;
                    g gVar32 = mVar.f12918e;
                    this.f12918e.f12899l.add(gVar32);
                    gVar32.f12898k.add(this.f12918e);
                    g gVar42 = this.f12918e;
                    gVar42.f12889b = true;
                    gVar42.f12898k.add(this.f12921h);
                    this.f12918e.f12898k.add(this.f12922i);
                }
            }
        }
        p.e eVar5 = this.f12915b;
        p.d[] dVarArr2 = eVar5.J;
        p.d dVar5 = dVarArr2[2];
        p.d dVar6 = dVar5.f12748d;
        if (dVar6 == null || dVarArr2[3].f12748d == null) {
            if (dVar6 != null) {
                f fVarH6 = h(dVar5);
                if (fVarH6 != null) {
                    b(this.f12921h, fVarH6, this.f12915b.J[2].b());
                    c(this.f12922i, this.f12921h, 1, this.f12918e);
                    if (this.f12915b.Q()) {
                        c(this.f12911k, this.f12921h, 1, this.f12912l);
                    }
                    e.b bVar2 = this.f12917d;
                    e.b bVar3 = e.b.MATCH_CONSTRAINT;
                    if (bVar2 == bVar3 && this.f12915b.r() > 0.0f) {
                        jVar = this.f12915b.f12762e;
                        if (jVar.f12917d == bVar3) {
                            jVar.f12918e.f12898k.add(this.f12918e);
                            this.f12918e.f12899l.add(this.f12915b.f12762e.f12918e);
                            this.f12918e.f12888a = this;
                        }
                    }
                }
            } else {
                p.d dVar7 = dVarArr2[3];
                if (dVar7.f12748d != null) {
                    f fVarH7 = h(dVar7);
                    if (fVarH7 != null) {
                        b(this.f12922i, fVarH7, -this.f12915b.J[3].b());
                        c(this.f12921h, this.f12922i, -1, this.f12918e);
                    }
                } else {
                    p.d dVar8 = dVarArr2[4];
                    if (dVar8.f12748d != null) {
                        f fVarH8 = h(dVar8);
                        if (fVarH8 != null) {
                            b(this.f12911k, fVarH8, 0);
                            c(this.f12921h, this.f12911k, -1, this.f12912l);
                            fVar = this.f12922i;
                            fVar2 = this.f12921h;
                            gVar = this.f12918e;
                        }
                    } else if (!(eVar5 instanceof p.h) && eVar5.E() != null) {
                        b(this.f12921h, this.f12915b.E().f12764f.f12921h, this.f12915b.P());
                        c(this.f12922i, this.f12921h, 1, this.f12918e);
                        if (this.f12915b.Q()) {
                            c(this.f12911k, this.f12921h, 1, this.f12912l);
                        }
                        e.b bVar4 = this.f12917d;
                        e.b bVar5 = e.b.MATCH_CONSTRAINT;
                        if (bVar4 == bVar5 && this.f12915b.r() > 0.0f) {
                            jVar = this.f12915b.f12762e;
                            if (jVar.f12917d == bVar5) {
                            }
                        }
                    }
                }
            }
            if (this.f12918e.f12899l.size() != 0) {
                this.f12918e.f12890c = true;
                return;
            }
            return;
        }
        if (eVar5.V()) {
            this.f12921h.f12893f = this.f12915b.J[2].b();
            this.f12922i.f12893f = -this.f12915b.J[3].b();
        } else {
            f fVarH9 = h(this.f12915b.J[2]);
            f fVarH10 = h(this.f12915b.J[3]);
            fVarH9.b(this);
            fVarH10.b(this);
            this.f12923j = m.b.CENTER;
        }
        c(fVar, fVar2, 1, gVar);
        if (this.f12918e.f12899l.size() != 0) {
        }
    }

    @Override // q.m
    public void e() {
        f fVar = this.f12921h;
        if (fVar.f12897j) {
            this.f12915b.C0(fVar.f12894g);
        }
    }

    @Override // q.m
    void f() {
        this.f12916c = null;
        this.f12921h.c();
        this.f12922i.c();
        this.f12911k.c();
        this.f12918e.c();
        this.f12920g = false;
    }

    @Override // q.m
    boolean m() {
        return this.f12917d != e.b.MATCH_CONSTRAINT || this.f12915b.f12778m == 0;
    }

    void q() {
        this.f12920g = false;
        this.f12921h.c();
        this.f12921h.f12897j = false;
        this.f12922i.c();
        this.f12922i.f12897j = false;
        this.f12911k.c();
        this.f12911k.f12897j = false;
        this.f12918e.f12897j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f12915b.p();
    }
}
