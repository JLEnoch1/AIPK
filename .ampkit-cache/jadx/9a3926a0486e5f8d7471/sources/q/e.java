package q;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p.e;
import q.b;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p.f f12879a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p.f f12882d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f12880b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12881c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f12883e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f12884f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.InterfaceC0205b f12885g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.a f12886h = new b.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList f12887i = new ArrayList();

    public e(p.f fVar) {
        this.f12879a = fVar;
        this.f12882d = fVar;
    }

    private void a(f fVar, int i6, int i7, f fVar2, ArrayList arrayList, k kVar) {
        m mVar = fVar.f12891d;
        if (mVar.f12916c == null) {
            p.f fVar3 = this.f12879a;
            if (mVar == fVar3.f12762e || mVar == fVar3.f12764f) {
                return;
            }
            if (kVar == null) {
                kVar = new k(mVar, i7);
                arrayList.add(kVar);
            }
            mVar.f12916c = kVar;
            kVar.a(mVar);
            for (d dVar : mVar.f12921h.f12898k) {
                if (dVar instanceof f) {
                    a((f) dVar, i6, 0, fVar2, arrayList, kVar);
                }
            }
            for (d dVar2 : mVar.f12922i.f12898k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i6, 1, fVar2, arrayList, kVar);
                }
            }
            if (i6 == 1 && (mVar instanceof l)) {
                for (d dVar3 : ((l) mVar).f12911k.f12898k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i6, 2, fVar2, arrayList, kVar);
                    }
                }
            }
            for (f fVar4 : mVar.f12921h.f12899l) {
                if (fVar4 == fVar2) {
                    kVar.f12905b = true;
                }
                a(fVar4, i6, 0, fVar2, arrayList, kVar);
            }
            for (f fVar5 : mVar.f12922i.f12899l) {
                if (fVar5 == fVar2) {
                    kVar.f12905b = true;
                }
                a(fVar5, i6, 1, fVar2, arrayList, kVar);
            }
            if (i6 == 1 && (mVar instanceof l)) {
                Iterator it = ((l) mVar).f12911k.f12899l.iterator();
                while (it.hasNext()) {
                    a((f) it.next(), i6, 2, fVar2, arrayList, kVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean b(p.f fVar) {
        int iN;
        e.b bVar;
        int iT;
        e.b bVar2;
        e eVar;
        p.e eVar2;
        e.b[] bVarArr;
        e.b bVar3;
        g gVar;
        int iT2;
        e.b bVar4;
        e.b bVar5;
        for (p.e eVar3 : fVar.f12814w0) {
            e.b[] bVarArr2 = eVar3.M;
            e.b bVar6 = bVarArr2[0];
            e.b bVar7 = bVarArr2[1];
            if (eVar3.M() != 8) {
                if (eVar3.f12786q < 1.0f && bVar6 == e.b.MATCH_CONSTRAINT) {
                    eVar3.f12776l = 2;
                }
                if (eVar3.f12792t < 1.0f && bVar7 == e.b.MATCH_CONSTRAINT) {
                    eVar3.f12778m = 2;
                }
                if (eVar3.r() > 0.0f) {
                    e.b bVar8 = e.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == e.b.WRAP_CONTENT || bVar7 == e.b.FIXED)) {
                        eVar3.f12776l = 3;
                    } else if (bVar7 != bVar8 || (bVar6 != e.b.WRAP_CONTENT && bVar6 != e.b.FIXED)) {
                        if (bVar6 == bVar8 && bVar7 == bVar8) {
                            if (eVar3.f12776l == 0) {
                                eVar3.f12776l = 3;
                            }
                            if (eVar3.f12778m == 0) {
                                eVar3.f12778m = 3;
                            }
                        }
                    }
                }
                e.b bVar9 = e.b.MATCH_CONSTRAINT;
                if (bVar6 == bVar9 && eVar3.f12776l == 1 && (eVar3.B.f12748d == null || eVar3.D.f12748d == null)) {
                    bVar6 = e.b.WRAP_CONTENT;
                }
                e.b bVar10 = bVar6;
                if (bVar7 == bVar9 && eVar3.f12778m == 1 && (eVar3.C.f12748d == null || eVar3.E.f12748d == null)) {
                    bVar7 = e.b.WRAP_CONTENT;
                }
                e.b bVar11 = bVar7;
                j jVar = eVar3.f12762e;
                jVar.f12917d = bVar10;
                int i6 = eVar3.f12776l;
                jVar.f12914a = i6;
                l lVar = eVar3.f12764f;
                lVar.f12917d = bVar11;
                int i7 = eVar3.f12778m;
                lVar.f12914a = i7;
                e.b bVar12 = e.b.MATCH_PARENT;
                if ((bVar10 == bVar12 || bVar10 == e.b.FIXED || bVar10 == e.b.WRAP_CONTENT) && (bVar11 == bVar12 || bVar11 == e.b.FIXED || bVar11 == e.b.WRAP_CONTENT)) {
                    int iN2 = eVar3.N();
                    if (bVar10 == bVar12) {
                        iN = (fVar.N() - eVar3.B.f12749e) - eVar3.D.f12749e;
                        bVar = e.b.FIXED;
                    } else {
                        iN = iN2;
                        bVar = bVar10;
                    }
                    int iT3 = eVar3.t();
                    if (bVar11 == bVar12) {
                        iT = (fVar.t() - eVar3.C.f12749e) - eVar3.E.f12749e;
                        bVar2 = e.b.FIXED;
                    } else {
                        iT = iT3;
                        bVar2 = bVar11;
                    }
                    eVar = this;
                    eVar2 = eVar3;
                    eVar.l(eVar2, bVar, iN, bVar2, iT);
                    eVar3.f12762e.f12918e.d(eVar3.N());
                    eVar3.f12764f.f12918e.d(eVar3.t());
                } else if (bVar10 == bVar9 && (bVar11 == (bVar5 = e.b.WRAP_CONTENT) || bVar11 == e.b.FIXED)) {
                    if (i6 == 3) {
                        if (bVar11 == bVar5) {
                            l(eVar3, bVar5, 0, bVar5, 0);
                        }
                        iT = eVar3.t();
                        iN = (int) ((iT * eVar3.Q) + 0.5f);
                        bVar2 = e.b.FIXED;
                        eVar = this;
                        eVar2 = eVar3;
                        bVar = bVar2;
                        eVar.l(eVar2, bVar, iN, bVar2, iT);
                        eVar3.f12762e.f12918e.d(eVar3.N());
                        eVar3.f12764f.f12918e.d(eVar3.t());
                    } else if (i6 == 1) {
                        l(eVar3, bVar5, 0, bVar11, 0);
                        gVar = eVar3.f12762e.f12918e;
                        iT2 = eVar3.N();
                        gVar.f12900m = iT2;
                    } else if (i6 == 2) {
                        e.b bVar13 = fVar.M[0];
                        bVar5 = e.b.FIXED;
                        if (bVar13 == bVar5 || bVar13 == bVar12) {
                            iN = (int) ((eVar3.f12786q * fVar.N()) + 0.5f);
                            iT = eVar3.t();
                            eVar = this;
                            eVar2 = eVar3;
                            bVar = bVar5;
                            bVar2 = bVar11;
                            eVar.l(eVar2, bVar, iN, bVar2, iT);
                            eVar3.f12762e.f12918e.d(eVar3.N());
                            eVar3.f12764f.f12918e.d(eVar3.t());
                        }
                        if (bVar11 == bVar9) {
                            if (bVar10 == bVar9) {
                            }
                        }
                    } else {
                        p.d[] dVarArr = eVar3.J;
                        if (dVarArr[0].f12748d == null || dVarArr[1].f12748d == null) {
                            iN = 0;
                            iT = 0;
                            eVar = this;
                            eVar2 = eVar3;
                            bVar = bVar5;
                            bVar2 = bVar11;
                            eVar.l(eVar2, bVar, iN, bVar2, iT);
                            eVar3.f12762e.f12918e.d(eVar3.N());
                            eVar3.f12764f.f12918e.d(eVar3.t());
                        }
                        if (bVar11 == bVar9) {
                        }
                    }
                } else if (bVar11 == bVar9 && (bVar10 == (bVar4 = e.b.WRAP_CONTENT) || bVar10 == e.b.FIXED)) {
                    if (i7 == 3) {
                        if (bVar10 == bVar4) {
                            l(eVar3, bVar4, 0, bVar4, 0);
                        }
                        iN = eVar3.N();
                        float f6 = eVar3.Q;
                        if (eVar3.s() == -1) {
                            f6 = 1.0f / f6;
                        }
                        iT = (int) ((iN * f6) + 0.5f);
                        bVar2 = e.b.FIXED;
                        eVar = this;
                        eVar2 = eVar3;
                        bVar = bVar2;
                        eVar.l(eVar2, bVar, iN, bVar2, iT);
                        eVar3.f12762e.f12918e.d(eVar3.N());
                        eVar3.f12764f.f12918e.d(eVar3.t());
                    } else if (i7 == 1) {
                        l(eVar3, bVar10, 0, bVar4, 0);
                        gVar = eVar3.f12764f.f12918e;
                        iT2 = eVar3.t();
                        gVar.f12900m = iT2;
                    } else {
                        if (i7 == 2) {
                            e.b bVar14 = fVar.M[1];
                            e.b bVar15 = e.b.FIXED;
                            if (bVar14 == bVar15 || bVar14 == bVar12) {
                                float f7 = eVar3.f12792t;
                                iN = eVar3.N();
                                eVar = this;
                                eVar2 = eVar3;
                                bVar = bVar10;
                                bVar2 = bVar15;
                                iT = (int) ((f7 * fVar.t()) + 0.5f);
                                eVar.l(eVar2, bVar, iN, bVar2, iT);
                                eVar3.f12762e.f12918e.d(eVar3.N());
                                eVar3.f12764f.f12918e.d(eVar3.t());
                            }
                        } else {
                            p.d[] dVarArr2 = eVar3.J;
                            if (dVarArr2[2].f12748d == null || dVarArr2[3].f12748d == null) {
                                iN = 0;
                                iT = 0;
                                eVar = this;
                                eVar2 = eVar3;
                                bVar = bVar4;
                                bVar2 = bVar11;
                                eVar.l(eVar2, bVar, iN, bVar2, iT);
                                eVar3.f12762e.f12918e.d(eVar3.N());
                                eVar3.f12764f.f12918e.d(eVar3.t());
                            }
                        }
                        if (bVar10 == bVar9) {
                        }
                    }
                } else if (bVar10 == bVar9 && bVar11 == bVar9) {
                    if (i6 == 1 || i7 == 1) {
                        e.b bVar16 = e.b.WRAP_CONTENT;
                        l(eVar3, bVar16, 0, bVar16, 0);
                        eVar3.f12762e.f12918e.f12900m = eVar3.N();
                        gVar = eVar3.f12764f.f12918e;
                        iT2 = eVar3.t();
                        gVar.f12900m = iT2;
                    } else if (i7 == 2 && i6 == 2 && ((bVar3 = (bVarArr = fVar.M)[0]) == (bVar2 = e.b.FIXED) || bVar3 == bVar2)) {
                        e.b bVar17 = bVarArr[1];
                        if (bVar17 == bVar2 || bVar17 == bVar2) {
                            float f8 = eVar3.f12786q;
                            iN = (int) ((f8 * fVar.N()) + 0.5f);
                            iT = (int) ((eVar3.f12792t * fVar.t()) + 0.5f);
                            eVar = this;
                            eVar2 = eVar3;
                            bVar = bVar2;
                            eVar.l(eVar2, bVar, iN, bVar2, iT);
                            eVar3.f12762e.f12918e.d(eVar3.N());
                            eVar3.f12764f.f12918e.d(eVar3.t());
                        }
                    }
                }
            }
            eVar3.f12754a = true;
        }
        return false;
    }

    private int e(p.f fVar, int i6) {
        int size = this.f12887i.size();
        long jMax = 0;
        for (int i7 = 0; i7 < size; i7++) {
            jMax = Math.max(jMax, ((k) this.f12887i.get(i7)).b(fVar, i6));
        }
        return (int) jMax;
    }

    private void i(m mVar, int i6, ArrayList arrayList) {
        for (d dVar : mVar.f12921h.f12898k) {
            if (dVar instanceof f) {
                a((f) dVar, i6, 0, mVar.f12922i, arrayList, null);
            } else if (dVar instanceof m) {
                a(((m) dVar).f12921h, i6, 0, mVar.f12922i, arrayList, null);
            }
        }
        for (d dVar2 : mVar.f12922i.f12898k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i6, 1, mVar.f12921h, arrayList, null);
            } else if (dVar2 instanceof m) {
                a(((m) dVar2).f12922i, i6, 1, mVar.f12921h, arrayList, null);
            }
        }
        if (i6 == 1) {
            for (d dVar3 : ((l) mVar).f12911k.f12898k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i6, 2, null, arrayList, null);
                }
            }
        }
    }

    private void l(p.e eVar, e.b bVar, int i6, e.b bVar2, int i7) {
        b.a aVar = this.f12886h;
        aVar.f12867a = bVar;
        aVar.f12868b = bVar2;
        aVar.f12869c = i6;
        aVar.f12870d = i7;
        this.f12885g.b(eVar, aVar);
        eVar.A0(this.f12886h.f12871e);
        eVar.e0(this.f12886h.f12872f);
        eVar.d0(this.f12886h.f12874h);
        eVar.Y(this.f12886h.f12873g);
    }

    public void c() {
        d(this.f12883e);
        this.f12887i.clear();
        k.f12903h = 0;
        i(this.f12879a.f12762e, 0, this.f12887i);
        i(this.f12879a.f12764f, 1, this.f12887i);
        this.f12880b = false;
    }

    public void d(ArrayList arrayList) {
        m hVar;
        arrayList.clear();
        this.f12882d.f12762e.f();
        this.f12882d.f12764f.f();
        arrayList.add(this.f12882d.f12762e);
        arrayList.add(this.f12882d.f12764f);
        HashSet hashSet = null;
        for (p.e eVar : this.f12882d.f12814w0) {
            if (eVar instanceof p.g) {
                hVar = new h(eVar);
            } else {
                if (eVar.T()) {
                    if (eVar.f12758c == null) {
                        eVar.f12758c = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f12758c);
                } else {
                    arrayList.add(eVar.f12762e);
                }
                if (eVar.V()) {
                    if (eVar.f12760d == null) {
                        eVar.f12760d = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f12760d);
                } else {
                    arrayList.add(eVar.f12764f);
                }
                if (eVar instanceof p.i) {
                    hVar = new i(eVar);
                }
            }
            arrayList.add(hVar);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((m) it.next()).f();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            m mVar = (m) it2.next();
            if (mVar.f12915b != this.f12882d) {
                mVar.d();
            }
        }
    }

    public boolean f(boolean z5) {
        boolean z6;
        boolean z7 = true;
        boolean z8 = z5 & true;
        if (this.f12880b || this.f12881c) {
            for (p.e eVar : this.f12879a.f12814w0) {
                eVar.f12754a = false;
                eVar.f12762e.r();
                eVar.f12764f.q();
            }
            p.f fVar = this.f12879a;
            fVar.f12754a = false;
            fVar.f12762e.r();
            this.f12879a.f12764f.q();
            this.f12881c = false;
        }
        if (b(this.f12882d)) {
            return false;
        }
        this.f12879a.B0(0);
        this.f12879a.C0(0);
        e.b bVarQ = this.f12879a.q(0);
        e.b bVarQ2 = this.f12879a.q(1);
        if (this.f12880b) {
            c();
        }
        int iO = this.f12879a.O();
        int iP = this.f12879a.P();
        this.f12879a.f12762e.f12921h.d(iO);
        this.f12879a.f12764f.f12921h.d(iP);
        m();
        e.b bVar = e.b.WRAP_CONTENT;
        if (bVarQ == bVar || bVarQ2 == bVar) {
            if (z8) {
                Iterator it = this.f12883e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!((m) it.next()).m()) {
                        z8 = false;
                        break;
                    }
                }
            }
            if (z8 && bVarQ == e.b.WRAP_CONTENT) {
                this.f12879a.i0(e.b.FIXED);
                p.f fVar2 = this.f12879a;
                fVar2.A0(e(fVar2, 0));
                p.f fVar3 = this.f12879a;
                fVar3.f12762e.f12918e.d(fVar3.N());
            }
            if (z8 && bVarQ2 == e.b.WRAP_CONTENT) {
                this.f12879a.w0(e.b.FIXED);
                p.f fVar4 = this.f12879a;
                fVar4.e0(e(fVar4, 1));
                p.f fVar5 = this.f12879a;
                fVar5.f12764f.f12918e.d(fVar5.t());
            }
        }
        p.f fVar6 = this.f12879a;
        e.b bVar2 = fVar6.M[0];
        e.b bVar3 = e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == e.b.MATCH_PARENT) {
            int iN = fVar6.N() + iO;
            this.f12879a.f12762e.f12922i.d(iN);
            this.f12879a.f12762e.f12918e.d(iN - iO);
            m();
            p.f fVar7 = this.f12879a;
            e.b bVar4 = fVar7.M[1];
            if (bVar4 == bVar3 || bVar4 == e.b.MATCH_PARENT) {
                int iT = fVar7.t() + iP;
                this.f12879a.f12764f.f12922i.d(iT);
                this.f12879a.f12764f.f12918e.d(iT - iP);
            }
            m();
            z6 = true;
        } else {
            z6 = false;
        }
        for (m mVar : this.f12883e) {
            if (mVar.f12915b != this.f12879a || mVar.f12920g) {
                mVar.e();
            }
        }
        for (m mVar2 : this.f12883e) {
            if (z6 || mVar2.f12915b != this.f12879a) {
                if (!mVar2.f12921h.f12897j || ((!mVar2.f12922i.f12897j && !(mVar2 instanceof h)) || (!mVar2.f12918e.f12897j && !(mVar2 instanceof c) && !(mVar2 instanceof h)))) {
                    z7 = false;
                    break;
                }
            }
        }
        this.f12879a.i0(bVarQ);
        this.f12879a.w0(bVarQ2);
        return z7;
    }

    public boolean g(boolean z5) {
        if (this.f12880b) {
            for (p.e eVar : this.f12879a.f12814w0) {
                eVar.f12754a = false;
                j jVar = eVar.f12762e;
                jVar.f12918e.f12897j = false;
                jVar.f12920g = false;
                jVar.r();
                l lVar = eVar.f12764f;
                lVar.f12918e.f12897j = false;
                lVar.f12920g = false;
                lVar.q();
            }
            p.f fVar = this.f12879a;
            fVar.f12754a = false;
            j jVar2 = fVar.f12762e;
            jVar2.f12918e.f12897j = false;
            jVar2.f12920g = false;
            jVar2.r();
            l lVar2 = this.f12879a.f12764f;
            lVar2.f12918e.f12897j = false;
            lVar2.f12920g = false;
            lVar2.q();
            c();
        }
        if (b(this.f12882d)) {
            return false;
        }
        this.f12879a.B0(0);
        this.f12879a.C0(0);
        this.f12879a.f12762e.f12921h.d(0);
        this.f12879a.f12764f.f12921h.d(0);
        return true;
    }

    public boolean h(boolean z5, int i6) {
        boolean z6;
        e.b bVar;
        g gVar;
        int iT;
        boolean z7 = true;
        boolean z8 = z5 & true;
        e.b bVarQ = this.f12879a.q(0);
        e.b bVarQ2 = this.f12879a.q(1);
        int iO = this.f12879a.O();
        int iP = this.f12879a.P();
        if (z8 && (bVarQ == (bVar = e.b.WRAP_CONTENT) || bVarQ2 == bVar)) {
            Iterator it = this.f12883e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                m mVar = (m) it.next();
                if (mVar.f12919f == i6 && !mVar.m()) {
                    z8 = false;
                    break;
                }
            }
            if (i6 == 0) {
                if (z8 && bVarQ == e.b.WRAP_CONTENT) {
                    this.f12879a.i0(e.b.FIXED);
                    p.f fVar = this.f12879a;
                    fVar.A0(e(fVar, 0));
                    p.f fVar2 = this.f12879a;
                    gVar = fVar2.f12762e.f12918e;
                    iT = fVar2.N();
                    gVar.d(iT);
                }
            } else if (z8 && bVarQ2 == e.b.WRAP_CONTENT) {
                this.f12879a.w0(e.b.FIXED);
                p.f fVar3 = this.f12879a;
                fVar3.e0(e(fVar3, 1));
                p.f fVar4 = this.f12879a;
                gVar = fVar4.f12764f.f12918e;
                iT = fVar4.t();
                gVar.d(iT);
            }
        }
        p.f fVar5 = this.f12879a;
        if (i6 == 0) {
            e.b bVar2 = fVar5.M[0];
            if (bVar2 == e.b.FIXED || bVar2 == e.b.MATCH_PARENT) {
                int iN = fVar5.N() + iO;
                this.f12879a.f12762e.f12922i.d(iN);
                this.f12879a.f12762e.f12918e.d(iN - iO);
                z6 = true;
            }
            z6 = false;
        } else {
            e.b bVar3 = fVar5.M[1];
            if (bVar3 == e.b.FIXED || bVar3 == e.b.MATCH_PARENT) {
                int iT2 = fVar5.t() + iP;
                this.f12879a.f12764f.f12922i.d(iT2);
                this.f12879a.f12764f.f12918e.d(iT2 - iP);
                z6 = true;
            }
            z6 = false;
        }
        m();
        for (m mVar2 : this.f12883e) {
            if (mVar2.f12919f == i6 && (mVar2.f12915b != this.f12879a || mVar2.f12920g)) {
                mVar2.e();
            }
        }
        for (m mVar3 : this.f12883e) {
            if (mVar3.f12919f == i6 && (z6 || mVar3.f12915b != this.f12879a)) {
                if (!mVar3.f12921h.f12897j || !mVar3.f12922i.f12897j || (!(mVar3 instanceof c) && !mVar3.f12918e.f12897j)) {
                    z7 = false;
                    break;
                }
            }
        }
        this.f12879a.i0(bVarQ);
        this.f12879a.w0(bVarQ2);
        return z7;
    }

    public void j() {
        this.f12880b = true;
    }

    public void k() {
        this.f12881c = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m() {
        g gVar;
        int iN;
        g gVar2;
        int iN2;
        g gVar3;
        for (p.e eVar : this.f12879a.f12814w0) {
            if (!eVar.f12754a) {
                e.b[] bVarArr = eVar.M;
                boolean z5 = false;
                e.b bVar = bVarArr[0];
                e.b bVar2 = bVarArr[1];
                int i6 = eVar.f12776l;
                int i7 = eVar.f12778m;
                e.b bVar3 = e.b.WRAP_CONTENT;
                boolean z6 = bVar == bVar3 || (bVar == e.b.MATCH_CONSTRAINT && i6 == 1);
                if (bVar2 == bVar3 || (bVar2 == e.b.MATCH_CONSTRAINT && i7 == 1)) {
                    z5 = true;
                }
                g gVar4 = eVar.f12762e.f12918e;
                boolean z7 = gVar4.f12897j;
                g gVar5 = eVar.f12764f.f12918e;
                boolean z8 = gVar5.f12897j;
                if (z7 && z8) {
                    e.b bVar4 = e.b.FIXED;
                    l(eVar, bVar4, gVar4.f12894g, bVar4, gVar5.f12894g);
                } else if (z7 && z5) {
                    l(eVar, e.b.FIXED, gVar4.f12894g, bVar3, gVar5.f12894g);
                    if (bVar2 == e.b.MATCH_CONSTRAINT) {
                        gVar2 = eVar.f12764f.f12918e;
                        iN2 = eVar.t();
                        gVar2.f12900m = iN2;
                        if (eVar.f12754a) {
                        }
                    } else {
                        gVar = eVar.f12764f.f12918e;
                        iN = eVar.t();
                        gVar.d(iN);
                    }
                } else {
                    if (z8 && z6) {
                        l(eVar, bVar3, gVar4.f12894g, e.b.FIXED, gVar5.f12894g);
                        if (bVar == e.b.MATCH_CONSTRAINT) {
                            gVar2 = eVar.f12762e.f12918e;
                            iN2 = eVar.N();
                            gVar2.f12900m = iN2;
                        } else {
                            gVar = eVar.f12762e.f12918e;
                            iN = eVar.N();
                            gVar.d(iN);
                        }
                    }
                    if (eVar.f12754a && (gVar3 = eVar.f12764f.f12912l) != null) {
                        gVar3.d(eVar.l());
                    }
                }
                eVar.f12754a = true;
                if (eVar.f12754a) {
                }
            }
        }
    }

    public void n(b.InterfaceC0205b interfaceC0205b) {
        this.f12885g = interfaceC0205b;
    }
}
