package p;

import java.util.ArrayList;
import p.e;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f12723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f12724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f12725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f12726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected e f12727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f12728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected e f12729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ArrayList f12730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f12731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f12732j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f12733k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f12734l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f12735m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f12736n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f12737o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f12738p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f12739q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f12740r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f12741s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f12742t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f12743u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f12744v;

    public c(e eVar, int i6, boolean z5) {
        this.f12723a = eVar;
        this.f12738p = i6;
        this.f12739q = z5;
    }

    private void b() {
        int i6 = this.f12738p * 2;
        e eVar = this.f12723a;
        this.f12737o = true;
        e eVar2 = eVar;
        boolean z5 = false;
        while (!z5) {
            this.f12731i++;
            e[] eVarArr = eVar.f12791s0;
            int i7 = this.f12738p;
            e eVar3 = null;
            eVarArr[i7] = null;
            eVar.f12789r0[i7] = null;
            if (eVar.M() != 8) {
                this.f12734l++;
                e.b bVarQ = eVar.q(this.f12738p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarQ != bVar) {
                    this.f12735m += eVar.y(this.f12738p);
                }
                int iB = this.f12735m + eVar.J[i6].b();
                this.f12735m = iB;
                int i8 = i6 + 1;
                this.f12735m = iB + eVar.J[i8].b();
                int iB2 = this.f12736n + eVar.J[i6].b();
                this.f12736n = iB2;
                this.f12736n = iB2 + eVar.J[i8].b();
                if (this.f12724b == null) {
                    this.f12724b = eVar;
                }
                this.f12726d = eVar;
                e.b[] bVarArr = eVar.M;
                int i9 = this.f12738p;
                if (bVarArr[i9] == bVar) {
                    int i10 = eVar.f12780n[i9];
                    if (i10 == 0 || i10 == 3 || i10 == 2) {
                        this.f12732j++;
                        float f6 = eVar.f12787q0[i9];
                        if (f6 > 0.0f) {
                            this.f12733k += f6;
                        }
                        if (c(eVar, i9)) {
                            if (f6 < 0.0f) {
                                this.f12740r = true;
                            } else {
                                this.f12741s = true;
                            }
                            if (this.f12730h == null) {
                                this.f12730h = new ArrayList();
                            }
                            this.f12730h.add(eVar);
                        }
                        if (this.f12728f == null) {
                            this.f12728f = eVar;
                        }
                        e eVar4 = this.f12729g;
                        if (eVar4 != null) {
                            eVar4.f12789r0[this.f12738p] = eVar;
                        }
                        this.f12729g = eVar;
                    }
                    if (this.f12738p != 0 ? !(eVar.f12778m == 0 && eVar.f12788r == 0 && eVar.f12790s == 0) : !(eVar.f12776l == 0 && eVar.f12782o == 0 && eVar.f12784p == 0)) {
                        this.f12737o = false;
                    }
                    if (eVar.Q != 0.0f) {
                        this.f12737o = false;
                        this.f12743u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.f12791s0[this.f12738p] = eVar;
            }
            d dVar = eVar.J[i6 + 1].f12748d;
            if (dVar != null) {
                e eVar5 = dVar.f12746b;
                d dVar2 = eVar5.J[i6].f12748d;
                if (dVar2 != null && dVar2.f12746b == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z5 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f12724b;
        if (eVar6 != null) {
            this.f12735m -= eVar6.J[i6].b();
        }
        e eVar7 = this.f12726d;
        if (eVar7 != null) {
            this.f12735m -= eVar7.J[i6 + 1].b();
        }
        this.f12725c = eVar;
        if (this.f12738p == 0 && this.f12739q) {
            this.f12727e = eVar;
        } else {
            this.f12727e = this.f12723a;
        }
        this.f12742t = this.f12741s && this.f12740r;
    }

    private static boolean c(e eVar, int i6) {
        int i7;
        return eVar.M() != 8 && eVar.M[i6] == e.b.MATCH_CONSTRAINT && ((i7 = eVar.f12780n[i6]) == 0 || i7 == 3);
    }

    public void a() {
        if (!this.f12744v) {
            b();
        }
        this.f12744v = true;
    }
}
