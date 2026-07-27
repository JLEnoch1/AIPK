package q;

import java.util.List;
import p.d;
import p.e;
import q.f;
import q.m;

/* JADX INFO: loaded from: classes.dex */
public class j extends m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f12901k = new int[2];

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12902a;

        static {
            int[] iArr = new int[m.b.values().length];
            f12902a = iArr;
            try {
                iArr[m.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12902a[m.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12902a[m.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(p.e eVar) {
        super(eVar);
        this.f12921h.f12892e = f.a.LEFT;
        this.f12922i.f12892e = f.a.RIGHT;
        this.f12919f = 0;
    }

    private void q(int[] iArr, int i6, int i7, int i8, int i9, float f6, int i10) {
        int i11 = i7 - i6;
        int i12 = i9 - i8;
        if (i10 != -1) {
            if (i10 == 0) {
                iArr[0] = (int) ((i12 * f6) + 0.5f);
                iArr[1] = i12;
                return;
            } else {
                if (i10 != 1) {
                    return;
                }
                iArr[0] = i11;
                iArr[1] = (int) ((i11 * f6) + 0.5f);
                return;
            }
        }
        int i13 = (int) ((i12 * f6) + 0.5f);
        int i14 = (int) ((i11 / f6) + 0.5f);
        if (i13 <= i11) {
            iArr[0] = i13;
            iArr[1] = i12;
        } else if (i14 <= i12) {
            iArr[0] = i11;
            iArr[1] = i14;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0295, code lost:
    
        if (r14 != 1) goto L134;
     */
    @Override // q.m, q.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(d dVar) {
        int i6;
        int iG;
        int iG2;
        float f6;
        g gVar;
        int iG3;
        int iG4;
        float f7;
        float fR;
        int i7 = a.f12902a[this.f12923j.ordinal()];
        if (i7 == 1) {
            p(dVar);
        } else if (i7 == 2) {
            o(dVar);
        } else if (i7 == 3) {
            p.e eVar = this.f12915b;
            n(dVar, eVar.B, eVar.D, 0);
            return;
        }
        if (!this.f12918e.f12897j && this.f12917d == e.b.MATCH_CONSTRAINT) {
            p.e eVar2 = this.f12915b;
            int i8 = eVar2.f12776l;
            if (i8 == 2) {
                p.e eVarE = eVar2.E();
                if (eVarE != null) {
                    if (eVarE.f12762e.f12918e.f12897j) {
                        i6 = (int) ((r0.f12894g * this.f12915b.f12786q) + 0.5f);
                        this.f12918e.d(i6);
                    }
                }
            } else if (i8 == 3) {
                int i9 = eVar2.f12778m;
                if (i9 == 0 || i9 == 3) {
                    l lVar = eVar2.f12764f;
                    f fVar = lVar.f12921h;
                    f fVar2 = lVar.f12922i;
                    boolean z5 = eVar2.B.f12748d != null;
                    boolean z6 = eVar2.C.f12748d != null;
                    boolean z7 = eVar2.D.f12748d != null;
                    boolean z8 = eVar2.E.f12748d != null;
                    int iS = eVar2.s();
                    if (z5 && z6 && z7 && z8) {
                        float fR2 = this.f12915b.r();
                        if (fVar.f12897j && fVar2.f12897j) {
                            f fVar3 = this.f12921h;
                            if (fVar3.f12890c && this.f12922i.f12890c) {
                                q(f12901k, ((f) fVar3.f12899l.get(0)).f12894g + this.f12921h.f12893f, ((f) this.f12922i.f12899l.get(0)).f12894g - this.f12922i.f12893f, fVar.f12894g + fVar.f12893f, fVar2.f12894g - fVar2.f12893f, fR2, iS);
                                this.f12918e.d(f12901k[0]);
                                this.f12915b.f12764f.f12918e.d(f12901k[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.f12921h;
                        if (fVar4.f12897j) {
                            f fVar5 = this.f12922i;
                            if (fVar5.f12897j) {
                                if (!fVar.f12890c || !fVar2.f12890c) {
                                    return;
                                }
                                q(f12901k, fVar4.f12894g + fVar4.f12893f, fVar5.f12894g - fVar5.f12893f, ((f) fVar.f12899l.get(0)).f12894g + fVar.f12893f, ((f) fVar2.f12899l.get(0)).f12894g - fVar2.f12893f, fR2, iS);
                                this.f12918e.d(f12901k[0]);
                                this.f12915b.f12764f.f12918e.d(f12901k[1]);
                            }
                        }
                        f fVar6 = this.f12921h;
                        if (!fVar6.f12890c || !this.f12922i.f12890c || !fVar.f12890c || !fVar2.f12890c) {
                            return;
                        }
                        q(f12901k, ((f) fVar6.f12899l.get(0)).f12894g + this.f12921h.f12893f, ((f) this.f12922i.f12899l.get(0)).f12894g - this.f12922i.f12893f, ((f) fVar.f12899l.get(0)).f12894g + fVar.f12893f, ((f) fVar2.f12899l.get(0)).f12894g - fVar2.f12893f, fR2, iS);
                        this.f12918e.d(f12901k[0]);
                        gVar = this.f12915b.f12764f.f12918e;
                        iG = f12901k[1];
                    } else if (z5 && z7) {
                        if (!this.f12921h.f12890c || !this.f12922i.f12890c) {
                            return;
                        }
                        float fR3 = this.f12915b.r();
                        int i10 = ((f) this.f12921h.f12899l.get(0)).f12894g + this.f12921h.f12893f;
                        int i11 = ((f) this.f12922i.f12899l.get(0)).f12894g - this.f12922i.f12893f;
                        if (iS == -1 || iS == 0) {
                            iG3 = g(i11 - i10, 0);
                            int i12 = (int) ((iG3 * fR3) + 0.5f);
                            iG4 = g(i12, 1);
                            if (i12 != iG4) {
                                f7 = iG4 / fR3;
                                iG3 = (int) (f7 + 0.5f);
                            }
                            this.f12918e.d(iG3);
                            this.f12915b.f12764f.f12918e.d(iG4);
                        } else if (iS == 1) {
                            iG3 = g(i11 - i10, 0);
                            int i13 = (int) ((iG3 / fR3) + 0.5f);
                            iG4 = g(i13, 1);
                            if (i13 != iG4) {
                                f7 = iG4 * fR3;
                                iG3 = (int) (f7 + 0.5f);
                            }
                            this.f12918e.d(iG3);
                            this.f12915b.f12764f.f12918e.d(iG4);
                        }
                    } else if (z6 && z8) {
                        if (!fVar.f12890c || !fVar2.f12890c) {
                            return;
                        }
                        float fR4 = this.f12915b.r();
                        int i14 = ((f) fVar.f12899l.get(0)).f12894g + fVar.f12893f;
                        int i15 = ((f) fVar2.f12899l.get(0)).f12894g - fVar2.f12893f;
                        if (iS == -1) {
                            iG = g(i15 - i14, 1);
                            int i16 = (int) ((iG / fR4) + 0.5f);
                            iG2 = g(i16, 0);
                            if (i16 != iG2) {
                                f6 = iG2 * fR4;
                                iG = (int) (f6 + 0.5f);
                            }
                            this.f12918e.d(iG2);
                            gVar = this.f12915b.f12764f.f12918e;
                        } else if (iS == 0) {
                            iG = g(i15 - i14, 1);
                            int i17 = (int) ((iG * fR4) + 0.5f);
                            iG2 = g(i17, 0);
                            if (i17 != iG2) {
                                f6 = iG2 / fR4;
                                iG = (int) (f6 + 0.5f);
                            }
                            this.f12918e.d(iG2);
                            gVar = this.f12915b.f12764f.f12918e;
                        }
                    }
                    gVar.d(iG);
                } else {
                    int iS2 = eVar2.s();
                    if (iS2 == -1) {
                        fR = r0.f12764f.f12918e.f12894g * this.f12915b.r();
                        i6 = (int) (fR + 0.5f);
                        this.f12918e.d(i6);
                    } else if (iS2 != 0) {
                        if (iS2 != 1) {
                            i6 = 0;
                            this.f12918e.d(i6);
                        }
                        fR = r0.f12764f.f12918e.f12894g * this.f12915b.r();
                        i6 = (int) (fR + 0.5f);
                        this.f12918e.d(i6);
                    } else {
                        fR = r0.f12764f.f12918e.f12894g / this.f12915b.r();
                        i6 = (int) (fR + 0.5f);
                        this.f12918e.d(i6);
                    }
                }
            }
        }
        f fVar7 = this.f12921h;
        if (fVar7.f12890c) {
            f fVar8 = this.f12922i;
            if (fVar8.f12890c) {
                if (fVar7.f12897j && fVar8.f12897j && this.f12918e.f12897j) {
                    return;
                }
                if (!this.f12918e.f12897j && this.f12917d == e.b.MATCH_CONSTRAINT) {
                    p.e eVar3 = this.f12915b;
                    if (eVar3.f12776l == 0 && !eVar3.T()) {
                        f fVar9 = (f) this.f12921h.f12899l.get(0);
                        f fVar10 = (f) this.f12922i.f12899l.get(0);
                        int i18 = fVar9.f12894g;
                        f fVar11 = this.f12921h;
                        int i19 = i18 + fVar11.f12893f;
                        int i20 = fVar10.f12894g + this.f12922i.f12893f;
                        fVar11.d(i19);
                        this.f12922i.d(i20);
                        this.f12918e.d(i20 - i19);
                        return;
                    }
                }
                if (!this.f12918e.f12897j && this.f12917d == e.b.MATCH_CONSTRAINT && this.f12914a == 1 && this.f12921h.f12899l.size() > 0 && this.f12922i.f12899l.size() > 0) {
                    int iMin = Math.min((((f) this.f12922i.f12899l.get(0)).f12894g + this.f12922i.f12893f) - (((f) this.f12921h.f12899l.get(0)).f12894g + this.f12921h.f12893f), this.f12918e.f12900m);
                    p.e eVar4 = this.f12915b;
                    int i21 = eVar4.f12784p;
                    int iMax = Math.max(eVar4.f12782o, iMin);
                    if (i21 > 0) {
                        iMax = Math.min(i21, iMax);
                    }
                    this.f12918e.d(iMax);
                }
                if (this.f12918e.f12897j) {
                    f fVar12 = (f) this.f12921h.f12899l.get(0);
                    f fVar13 = (f) this.f12922i.f12899l.get(0);
                    int i22 = fVar12.f12894g + this.f12921h.f12893f;
                    int i23 = fVar13.f12894g + this.f12922i.f12893f;
                    float fU = this.f12915b.u();
                    if (fVar12 == fVar13) {
                        i22 = fVar12.f12894g;
                        i23 = fVar13.f12894g;
                        fU = 0.5f;
                    }
                    this.f12921h.d((int) (i22 + 0.5f + (((i23 - i22) - this.f12918e.f12894g) * fU)));
                    this.f12922i.d(this.f12921h.f12894g + this.f12918e.f12894g);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x01ba  */
    @Override // q.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void d() {
        p.e eVarE;
        f fVarH;
        f fVar;
        int iO;
        f fVar2;
        p.d dVar;
        List list;
        d dVar2;
        f fVar3;
        f fVarH2;
        f fVar4;
        int iO2;
        f fVar5;
        f fVar6;
        int i6;
        p.e eVarE2;
        p.e eVar = this.f12915b;
        if (eVar.f12754a) {
            this.f12918e.d(eVar.N());
        }
        if (this.f12918e.f12897j) {
            e.b bVar = this.f12917d;
            e.b bVar2 = e.b.MATCH_PARENT;
            if (bVar == bVar2 && (((eVarE = this.f12915b.E()) != null && eVarE.w() == e.b.FIXED) || eVarE.w() == bVar2)) {
                b(this.f12921h, eVarE.f12762e.f12921h, this.f12915b.B.b());
                b(this.f12922i, eVarE.f12762e.f12922i, -this.f12915b.D.b());
                return;
            }
        } else {
            e.b bVarW = this.f12915b.w();
            this.f12917d = bVarW;
            if (bVarW != e.b.MATCH_CONSTRAINT) {
                e.b bVar3 = e.b.MATCH_PARENT;
                if (bVarW == bVar3 && (((eVarE2 = this.f12915b.E()) != null && eVarE2.w() == e.b.FIXED) || eVarE2.w() == bVar3)) {
                    int iN = (eVarE2.N() - this.f12915b.B.b()) - this.f12915b.D.b();
                    b(this.f12921h, eVarE2.f12762e.f12921h, this.f12915b.B.b());
                    b(this.f12922i, eVarE2.f12762e.f12922i, -this.f12915b.D.b());
                    this.f12918e.d(iN);
                    return;
                }
                if (this.f12917d == e.b.FIXED) {
                    this.f12918e.d(this.f12915b.N());
                }
            }
        }
        g gVar = this.f12918e;
        if (gVar.f12897j) {
            p.e eVar2 = this.f12915b;
            if (eVar2.f12754a) {
                p.d[] dVarArr = eVar2.J;
                p.d dVar3 = dVarArr[0];
                p.d dVar4 = dVar3.f12748d;
                if (dVar4 == null || dVarArr[1].f12748d == null) {
                    if (dVar4 != null) {
                        fVarH2 = h(dVar3);
                        if (fVarH2 == null) {
                            return;
                        }
                        fVar4 = this.f12921h;
                        iO2 = this.f12915b.J[0].b();
                    } else {
                        p.d dVar5 = dVarArr[1];
                        if (dVar5.f12748d != null) {
                            f fVarH3 = h(dVar5);
                            if (fVarH3 != null) {
                                b(this.f12922i, fVarH3, -this.f12915b.J[1].b());
                                fVar5 = this.f12921h;
                                fVar6 = this.f12922i;
                                i6 = -this.f12918e.f12894g;
                                b(fVar5, fVar6, i6);
                                return;
                            }
                            return;
                        }
                        if ((eVar2 instanceof p.h) || eVar2.E() == null || this.f12915b.k(d.b.CENTER).f12748d != null) {
                            return;
                        }
                        fVarH2 = this.f12915b.E().f12762e.f12921h;
                        fVar4 = this.f12921h;
                        iO2 = this.f12915b.O();
                    }
                    b(fVar4, fVarH2, iO2);
                    fVar5 = this.f12922i;
                    fVar6 = this.f12921h;
                    i6 = this.f12918e.f12894g;
                    b(fVar5, fVar6, i6);
                    return;
                }
                if (!eVar2.T()) {
                    f fVarH4 = h(this.f12915b.J[0]);
                    if (fVarH4 != null) {
                        b(this.f12921h, fVarH4, this.f12915b.J[0].b());
                    }
                    f fVarH5 = h(this.f12915b.J[1]);
                    if (fVarH5 != null) {
                        b(this.f12922i, fVarH5, -this.f12915b.J[1].b());
                    }
                    this.f12921h.f12889b = true;
                    this.f12922i.f12889b = true;
                    return;
                }
                this.f12921h.f12893f = this.f12915b.J[0].b();
                fVar2 = this.f12922i;
                dVar = this.f12915b.J[1];
            } else {
                if (this.f12917d == e.b.MATCH_CONSTRAINT) {
                    p.e eVar3 = this.f12915b;
                    int i7 = eVar3.f12776l;
                    if (i7 == 2) {
                        p.e eVarE3 = eVar3.E();
                        if (eVarE3 != null) {
                            g gVar2 = eVarE3.f12764f.f12918e;
                            this.f12918e.f12899l.add(gVar2);
                            gVar2.f12898k.add(this.f12918e);
                            g gVar3 = this.f12918e;
                            gVar3.f12889b = true;
                            gVar3.f12898k.add(this.f12921h);
                            list = this.f12918e.f12898k;
                            dVar2 = this.f12922i;
                            list.add(dVar2);
                        }
                    } else if (i7 == 3) {
                        if (eVar3.f12778m == 3) {
                            this.f12921h.f12888a = this;
                            this.f12922i.f12888a = this;
                            l lVar = eVar3.f12764f;
                            lVar.f12921h.f12888a = this;
                            lVar.f12922i.f12888a = this;
                            gVar.f12888a = this;
                            if (eVar3.V()) {
                                this.f12918e.f12899l.add(this.f12915b.f12764f.f12918e);
                                this.f12915b.f12764f.f12918e.f12898k.add(this.f12918e);
                                l lVar2 = this.f12915b.f12764f;
                                lVar2.f12918e.f12888a = this;
                                this.f12918e.f12899l.add(lVar2.f12921h);
                                this.f12918e.f12899l.add(this.f12915b.f12764f.f12922i);
                                this.f12915b.f12764f.f12921h.f12898k.add(this.f12918e);
                                list = this.f12915b.f12764f.f12922i.f12898k;
                                dVar2 = this.f12918e;
                                list.add(dVar2);
                            } else if (this.f12915b.T()) {
                                this.f12915b.f12764f.f12918e.f12899l.add(this.f12918e);
                                list = this.f12918e.f12898k;
                                dVar2 = this.f12915b.f12764f.f12918e;
                                list.add(dVar2);
                            } else {
                                fVar3 = this.f12915b.f12764f.f12918e;
                            }
                        } else {
                            g gVar4 = eVar3.f12764f.f12918e;
                            gVar.f12899l.add(gVar4);
                            gVar4.f12898k.add(this.f12918e);
                            this.f12915b.f12764f.f12921h.f12898k.add(this.f12918e);
                            this.f12915b.f12764f.f12922i.f12898k.add(this.f12918e);
                            g gVar5 = this.f12918e;
                            gVar5.f12889b = true;
                            gVar5.f12898k.add(this.f12921h);
                            this.f12918e.f12898k.add(this.f12922i);
                            this.f12921h.f12899l.add(this.f12918e);
                            fVar3 = this.f12922i;
                        }
                        list = fVar3.f12899l;
                        dVar2 = this.f12918e;
                        list.add(dVar2);
                    }
                }
                p.e eVar4 = this.f12915b;
                p.d[] dVarArr2 = eVar4.J;
                p.d dVar6 = dVarArr2[0];
                p.d dVar7 = dVar6.f12748d;
                if (dVar7 == null || dVarArr2[1].f12748d == null) {
                    if (dVar7 != null) {
                        fVarH = h(dVar6);
                        if (fVarH == null) {
                            return;
                        }
                        fVar = this.f12921h;
                        iO = this.f12915b.J[0].b();
                    } else {
                        p.d dVar8 = dVarArr2[1];
                        if (dVar8.f12748d != null) {
                            f fVarH6 = h(dVar8);
                            if (fVarH6 != null) {
                                b(this.f12922i, fVarH6, -this.f12915b.J[1].b());
                                c(this.f12921h, this.f12922i, -1, this.f12918e);
                                return;
                            }
                            return;
                        }
                        if ((eVar4 instanceof p.h) || eVar4.E() == null) {
                            return;
                        }
                        fVarH = this.f12915b.E().f12762e.f12921h;
                        fVar = this.f12921h;
                        iO = this.f12915b.O();
                    }
                    b(fVar, fVarH, iO);
                    c(this.f12922i, this.f12921h, 1, this.f12918e);
                    return;
                }
                if (!eVar4.T()) {
                    f fVarH7 = h(this.f12915b.J[0]);
                    f fVarH8 = h(this.f12915b.J[1]);
                    fVarH7.b(this);
                    fVarH8.b(this);
                    this.f12923j = m.b.CENTER;
                    return;
                }
                this.f12921h.f12893f = this.f12915b.J[0].b();
                fVar2 = this.f12922i;
                dVar = this.f12915b.J[1];
            }
        }
        fVar2.f12893f = -dVar.b();
    }

    @Override // q.m
    public void e() {
        f fVar = this.f12921h;
        if (fVar.f12897j) {
            this.f12915b.B0(fVar.f12894g);
        }
    }

    @Override // q.m
    void f() {
        this.f12916c = null;
        this.f12921h.c();
        this.f12922i.c();
        this.f12918e.c();
        this.f12920g = false;
    }

    @Override // q.m
    boolean m() {
        return this.f12917d != e.b.MATCH_CONSTRAINT || this.f12915b.f12776l == 0;
    }

    void r() {
        this.f12920g = false;
        this.f12921h.c();
        this.f12921h.f12897j = false;
        this.f12922i.c();
        this.f12922i.f12897j = false;
        this.f12918e.f12897j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f12915b.p();
    }
}
