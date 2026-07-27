package o;

import java.util.ArrayList;
import o.d;
import o.i;

/* JADX INFO: loaded from: classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f12484e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i f12480a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f12481b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f12482c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList f12483d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f12485f = false;

    public interface a {
        float a(int i6);

        void b(i iVar, float f6, boolean z5);

        void c(i iVar, float f6);

        void clear();

        int d();

        boolean e(i iVar);

        float f(b bVar, boolean z5);

        float g(i iVar);

        i h(int i6);

        void i(float f6);

        float j(i iVar, boolean z5);

        void k();
    }

    public b() {
    }

    private boolean v(i iVar, d dVar) {
        return iVar.f12536m <= 1;
    }

    private i x(boolean[] zArr, i iVar) {
        i.a aVar;
        int iD = this.f12484e.d();
        i iVar2 = null;
        float f6 = 0.0f;
        for (int i6 = 0; i6 < iD; i6++) {
            float fA = this.f12484e.a(i6);
            if (fA < 0.0f) {
                i iVarH = this.f12484e.h(i6);
                if ((zArr == null || !zArr[iVarH.f12526c]) && iVarH != iVar && (((aVar = iVarH.f12533j) == i.a.SLACK || aVar == i.a.ERROR) && fA < f6)) {
                    f6 = fA;
                    iVar2 = iVarH;
                }
            }
        }
        return iVar2;
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    java.lang.String A() {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.b.A():java.lang.String");
    }

    public void B(d dVar, i iVar, boolean z5) {
        if (iVar.f12530g) {
            this.f12481b += iVar.f12529f * this.f12484e.g(iVar);
            this.f12484e.j(iVar, z5);
            if (z5) {
                iVar.c(this);
            }
        }
    }

    public void C(b bVar, boolean z5) {
        this.f12481b += bVar.f12481b * this.f12484e.f(bVar, z5);
        if (z5) {
            bVar.f12480a.c(this);
        }
    }

    public void D(d dVar) {
        if (dVar.f12499f.length == 0) {
            return;
        }
        boolean z5 = false;
        while (!z5) {
            int iD = this.f12484e.d();
            for (int i6 = 0; i6 < iD; i6++) {
                i iVarH = this.f12484e.h(i6);
                if (iVarH.f12527d != -1 || iVarH.f12530g) {
                    this.f12483d.add(iVarH);
                }
            }
            if (this.f12483d.size() > 0) {
                for (i iVar : this.f12483d) {
                    if (iVar.f12530g) {
                        B(dVar, iVar, true);
                    } else {
                        C(dVar.f12499f[iVar.f12527d], true);
                    }
                }
                this.f12483d.clear();
            } else {
                z5 = true;
            }
        }
    }

    @Override // o.d.a
    public void a(i iVar) {
        int i6 = iVar.f12528e;
        float f6 = 1.0f;
        if (i6 != 1) {
            if (i6 == 2) {
                f6 = 1000.0f;
            } else if (i6 == 3) {
                f6 = 1000000.0f;
            } else if (i6 == 4) {
                f6 = 1.0E9f;
            } else if (i6 == 5) {
                f6 = 1.0E12f;
            }
        }
        this.f12484e.c(iVar, f6);
    }

    @Override // o.d.a
    public i b(d dVar, boolean[] zArr) {
        return x(zArr, null);
    }

    @Override // o.d.a
    public void c(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f12480a = null;
            this.f12484e.clear();
            for (int i6 = 0; i6 < bVar.f12484e.d(); i6++) {
                this.f12484e.b(bVar.f12484e.h(i6), bVar.f12484e.a(i6), true);
            }
        }
    }

    @Override // o.d.a
    public void clear() {
        this.f12484e.clear();
        this.f12480a = null;
        this.f12481b = 0.0f;
    }

    public b d(d dVar, int i6) {
        this.f12484e.c(dVar.o(i6, "ep"), 1.0f);
        this.f12484e.c(dVar.o(i6, "em"), -1.0f);
        return this;
    }

    b e(i iVar, int i6) {
        this.f12484e.c(iVar, i6);
        return this;
    }

    boolean f(d dVar) {
        boolean z5;
        i iVarG = g(dVar);
        if (iVarG == null) {
            z5 = true;
        } else {
            y(iVarG);
            z5 = false;
        }
        if (this.f12484e.d() == 0) {
            this.f12485f = true;
        }
        return z5;
    }

    i g(d dVar) {
        int iD = this.f12484e.d();
        i iVar = null;
        i iVar2 = null;
        boolean zV = false;
        boolean zV2 = false;
        float f6 = 0.0f;
        float f7 = 0.0f;
        for (int i6 = 0; i6 < iD; i6++) {
            float fA = this.f12484e.a(i6);
            i iVarH = this.f12484e.h(i6);
            if (iVarH.f12533j == i.a.UNRESTRICTED) {
                if (iVar == null || f6 > fA) {
                    zV = v(iVarH, dVar);
                    f6 = fA;
                    iVar = iVarH;
                } else if (!zV && v(iVarH, dVar)) {
                    f6 = fA;
                    iVar = iVarH;
                    zV = true;
                }
            } else if (iVar == null && fA < 0.0f) {
                if (iVar2 == null || f7 > fA) {
                    zV2 = v(iVarH, dVar);
                    f7 = fA;
                    iVar2 = iVarH;
                } else if (!zV2 && v(iVarH, dVar)) {
                    f7 = fA;
                    iVar2 = iVarH;
                    zV2 = true;
                }
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // o.d.a
    public i getKey() {
        return this.f12480a;
    }

    b h(i iVar, i iVar2, int i6, float f6, i iVar3, i iVar4, int i7) {
        float f7;
        int i8;
        if (iVar2 == iVar3) {
            this.f12484e.c(iVar, 1.0f);
            this.f12484e.c(iVar4, 1.0f);
            this.f12484e.c(iVar2, -2.0f);
            return this;
        }
        if (f6 == 0.5f) {
            this.f12484e.c(iVar, 1.0f);
            this.f12484e.c(iVar2, -1.0f);
            this.f12484e.c(iVar3, -1.0f);
            this.f12484e.c(iVar4, 1.0f);
            if (i6 > 0 || i7 > 0) {
                i8 = (-i6) + i7;
                f7 = i8;
            }
            return this;
        }
        if (f6 <= 0.0f) {
            this.f12484e.c(iVar, -1.0f);
            this.f12484e.c(iVar2, 1.0f);
            f7 = i6;
        } else {
            if (f6 < 1.0f) {
                float f8 = 1.0f - f6;
                this.f12484e.c(iVar, f8 * 1.0f);
                this.f12484e.c(iVar2, f8 * (-1.0f));
                this.f12484e.c(iVar3, (-1.0f) * f6);
                this.f12484e.c(iVar4, 1.0f * f6);
                if (i6 > 0 || i7 > 0) {
                    f7 = ((-i6) * f8) + (i7 * f6);
                }
                return this;
            }
            this.f12484e.c(iVar4, -1.0f);
            this.f12484e.c(iVar3, 1.0f);
            i8 = -i7;
            f7 = i8;
        }
        this.f12481b = f7;
        return this;
    }

    b i(i iVar, int i6) {
        this.f12480a = iVar;
        float f6 = i6;
        iVar.f12529f = f6;
        this.f12481b = f6;
        this.f12485f = true;
        return this;
    }

    b j(i iVar, i iVar2, float f6) {
        this.f12484e.c(iVar, -1.0f);
        this.f12484e.c(iVar2, f6);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f6) {
        this.f12484e.c(iVar, -1.0f);
        this.f12484e.c(iVar2, 1.0f);
        this.f12484e.c(iVar3, f6);
        this.f12484e.c(iVar4, -f6);
        return this;
    }

    public b l(float f6, float f7, float f8, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f12481b = 0.0f;
        if (f7 == 0.0f || f6 == f8) {
            this.f12484e.c(iVar, 1.0f);
            this.f12484e.c(iVar2, -1.0f);
            this.f12484e.c(iVar4, 1.0f);
            this.f12484e.c(iVar3, -1.0f);
        } else if (f6 == 0.0f) {
            this.f12484e.c(iVar, 1.0f);
            this.f12484e.c(iVar2, -1.0f);
        } else if (f8 == 0.0f) {
            this.f12484e.c(iVar3, 1.0f);
            this.f12484e.c(iVar4, -1.0f);
        } else {
            float f9 = (f6 / f7) / (f8 / f7);
            this.f12484e.c(iVar, 1.0f);
            this.f12484e.c(iVar2, -1.0f);
            this.f12484e.c(iVar4, f9);
            this.f12484e.c(iVar3, -f9);
        }
        return this;
    }

    public b m(i iVar, int i6) {
        a aVar;
        float f6;
        if (i6 < 0) {
            this.f12481b = i6 * (-1);
            aVar = this.f12484e;
            f6 = 1.0f;
        } else {
            this.f12481b = i6;
            aVar = this.f12484e;
            f6 = -1.0f;
        }
        aVar.c(iVar, f6);
        return this;
    }

    public b n(i iVar, i iVar2, int i6) {
        boolean z5 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z5 = true;
            }
            this.f12481b = i6;
        }
        if (z5) {
            this.f12484e.c(iVar, 1.0f);
            this.f12484e.c(iVar2, -1.0f);
        } else {
            this.f12484e.c(iVar, -1.0f);
            this.f12484e.c(iVar2, 1.0f);
        }
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i6) {
        boolean z5 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z5 = true;
            }
            this.f12481b = i6;
        }
        if (z5) {
            this.f12484e.c(iVar, 1.0f);
            this.f12484e.c(iVar2, -1.0f);
            this.f12484e.c(iVar3, -1.0f);
        } else {
            this.f12484e.c(iVar, -1.0f);
            this.f12484e.c(iVar2, 1.0f);
            this.f12484e.c(iVar3, 1.0f);
        }
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i6) {
        boolean z5 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z5 = true;
            }
            this.f12481b = i6;
        }
        if (z5) {
            this.f12484e.c(iVar, 1.0f);
            this.f12484e.c(iVar2, -1.0f);
            this.f12484e.c(iVar3, 1.0f);
        } else {
            this.f12484e.c(iVar, -1.0f);
            this.f12484e.c(iVar2, 1.0f);
            this.f12484e.c(iVar3, -1.0f);
        }
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f6) {
        this.f12484e.c(iVar3, 0.5f);
        this.f12484e.c(iVar4, 0.5f);
        this.f12484e.c(iVar, -0.5f);
        this.f12484e.c(iVar2, -0.5f);
        this.f12481b = -f6;
        return this;
    }

    void r() {
        float f6 = this.f12481b;
        if (f6 < 0.0f) {
            this.f12481b = f6 * (-1.0f);
            this.f12484e.k();
        }
    }

    boolean s() {
        i iVar = this.f12480a;
        return iVar != null && (iVar.f12533j == i.a.UNRESTRICTED || this.f12481b >= 0.0f);
    }

    boolean t(i iVar) {
        return this.f12484e.e(iVar);
    }

    public String toString() {
        return A();
    }

    public boolean u() {
        return this.f12480a == null && this.f12481b == 0.0f && this.f12484e.d() == 0;
    }

    public i w(i iVar) {
        return x(null, iVar);
    }

    void y(i iVar) {
        i iVar2 = this.f12480a;
        if (iVar2 != null) {
            this.f12484e.c(iVar2, -1.0f);
            this.f12480a = null;
        }
        float fJ = this.f12484e.j(iVar, true) * (-1.0f);
        this.f12480a = iVar;
        if (fJ == 1.0f) {
            return;
        }
        this.f12481b /= fJ;
        this.f12484e.i(fJ);
    }

    public void z() {
        this.f12480a = null;
        this.f12484e.clear();
        this.f12481b = 0.0f;
        this.f12485f = false;
    }

    public b(c cVar) {
        this.f12484e = new o.a(this, cVar);
    }
}
