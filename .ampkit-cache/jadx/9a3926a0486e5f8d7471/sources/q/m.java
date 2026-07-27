package q;

import p.d;
import p.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class m implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    p.e f12915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    k f12916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e.b f12917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f12918e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12919f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f12920g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f12921h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f12922i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected b f12923j = b.NONE;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12924a;

        static {
            int[] iArr = new int[d.b.values().length];
            f12924a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12924a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12924a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12924a[d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12924a[d.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public m(p.e eVar) {
        this.f12915b = eVar;
    }

    private void l(int i6, int i7) {
        g gVar;
        int iG;
        int i8 = this.f12914a;
        if (i8 == 0) {
            gVar = this.f12918e;
            iG = g(i7, i6);
        } else if (i8 == 1) {
            int iG2 = g(this.f12918e.f12900m, i6);
            gVar = this.f12918e;
            iG = Math.min(iG2, i7);
        } else {
            if (i8 != 2) {
                if (i8 != 3) {
                    return;
                }
                p.e eVar = this.f12915b;
                m mVar = eVar.f12762e;
                e.b bVar = mVar.f12917d;
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                if (bVar == bVar2 && mVar.f12914a == 3) {
                    l lVar = eVar.f12764f;
                    if (lVar.f12917d == bVar2 && lVar.f12914a == 3) {
                        return;
                    }
                }
                if (i6 == 0) {
                    mVar = eVar.f12764f;
                }
                if (mVar.f12918e.f12897j) {
                    float fR = eVar.r();
                    this.f12918e.d(i6 == 1 ? (int) ((mVar.f12918e.f12894g / fR) + 0.5f) : (int) ((fR * mVar.f12918e.f12894g) + 0.5f));
                    return;
                }
                return;
            }
            p.e eVarE = this.f12915b.E();
            if (eVarE == null) {
                return;
            }
            if (!(i6 == 0 ? eVarE.f12762e : eVarE.f12764f).f12918e.f12897j) {
                return;
            }
            p.e eVar2 = this.f12915b;
            i7 = (int) ((r9.f12894g * (i6 == 0 ? eVar2.f12786q : eVar2.f12792t)) + 0.5f);
            gVar = this.f12918e;
            iG = g(i7, i6);
        }
        gVar.d(iG);
    }

    @Override // q.d
    public abstract void a(d dVar);

    protected final void b(f fVar, f fVar2, int i6) {
        fVar.f12899l.add(fVar2);
        fVar.f12893f = i6;
        fVar2.f12898k.add(fVar);
    }

    protected final void c(f fVar, f fVar2, int i6, g gVar) {
        fVar.f12899l.add(fVar2);
        fVar.f12899l.add(this.f12918e);
        fVar.f12895h = i6;
        fVar.f12896i = gVar;
        fVar2.f12898k.add(fVar);
        gVar.f12898k.add(fVar);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i6, int i7) {
        int iMax;
        if (i7 == 0) {
            p.e eVar = this.f12915b;
            int i8 = eVar.f12784p;
            iMax = Math.max(eVar.f12782o, i6);
            if (i8 > 0) {
                iMax = Math.min(i8, i6);
            }
            if (iMax == i6) {
                return i6;
            }
        } else {
            p.e eVar2 = this.f12915b;
            int i9 = eVar2.f12790s;
            iMax = Math.max(eVar2.f12788r, i6);
            if (i9 > 0) {
                iMax = Math.min(i9, i6);
            }
            if (iMax == i6) {
                return i6;
            }
        }
        return iMax;
    }

    protected final f h(p.d dVar) {
        m mVar;
        m mVar2;
        p.d dVar2 = dVar.f12748d;
        if (dVar2 == null) {
            return null;
        }
        p.e eVar = dVar2.f12746b;
        int i6 = a.f12924a[dVar2.f12747c.ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                mVar2 = eVar.f12762e;
            } else if (i6 == 3) {
                mVar = eVar.f12764f;
            } else {
                if (i6 == 4) {
                    return eVar.f12764f.f12911k;
                }
                if (i6 != 5) {
                    return null;
                }
                mVar2 = eVar.f12764f;
            }
            return mVar2.f12922i;
        }
        mVar = eVar.f12762e;
        return mVar.f12921h;
    }

    protected final f i(p.d dVar, int i6) {
        p.d dVar2 = dVar.f12748d;
        if (dVar2 == null) {
            return null;
        }
        p.e eVar = dVar2.f12746b;
        m mVar = i6 == 0 ? eVar.f12762e : eVar.f12764f;
        int i7 = a.f12924a[dVar2.f12747c.ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 5) {
                        return null;
                    }
                }
            }
            return mVar.f12922i;
        }
        return mVar.f12921h;
    }

    public long j() {
        if (this.f12918e.f12897j) {
            return r0.f12894g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f12920g;
    }

    abstract boolean m();

    protected void n(d dVar, p.d dVar2, p.d dVar3, int i6) {
        f fVar;
        f fVarH = h(dVar2);
        f fVarH2 = h(dVar3);
        if (fVarH.f12897j && fVarH2.f12897j) {
            int iB = fVarH.f12894g + dVar2.b();
            int iB2 = fVarH2.f12894g - dVar3.b();
            int i7 = iB2 - iB;
            if (!this.f12918e.f12897j && this.f12917d == e.b.MATCH_CONSTRAINT) {
                l(i6, i7);
            }
            g gVar = this.f12918e;
            if (gVar.f12897j) {
                if (gVar.f12894g == i7) {
                    this.f12921h.d(iB);
                    fVar = this.f12922i;
                } else {
                    p.e eVar = this.f12915b;
                    float fU = i6 == 0 ? eVar.u() : eVar.I();
                    if (fVarH == fVarH2) {
                        iB = fVarH.f12894g;
                        iB2 = fVarH2.f12894g;
                        fU = 0.5f;
                    }
                    this.f12921h.d((int) (iB + 0.5f + (((iB2 - iB) - this.f12918e.f12894g) * fU)));
                    fVar = this.f12922i;
                    iB2 = this.f12921h.f12894g + this.f12918e.f12894g;
                }
                fVar.d(iB2);
            }
        }
    }

    protected void o(d dVar) {
    }

    protected void p(d dVar) {
    }
}
