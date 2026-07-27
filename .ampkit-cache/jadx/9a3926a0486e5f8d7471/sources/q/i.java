package q;

import java.util.Iterator;
import q.f;

/* JADX INFO: loaded from: classes.dex */
class i extends m {
    public i(p.e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.f12921h.f12898k.add(fVar);
        fVar.f12899l.add(this.f12921h);
    }

    @Override // q.m, q.d
    public void a(d dVar) {
        p.a aVar = (p.a) this.f12915b;
        int iH0 = aVar.H0();
        Iterator it = this.f12921h.f12899l.iterator();
        int i6 = 0;
        int i7 = -1;
        while (it.hasNext()) {
            int i8 = ((f) it.next()).f12894g;
            if (i7 == -1 || i8 < i7) {
                i7 = i8;
            }
            if (i6 < i8) {
                i6 = i8;
            }
        }
        if (iH0 == 0 || iH0 == 2) {
            this.f12921h.d(i7 + aVar.I0());
        } else {
            this.f12921h.d(i6 + aVar.I0());
        }
    }

    @Override // q.m
    void d() {
        m mVar;
        p.e eVar = this.f12915b;
        if (eVar instanceof p.a) {
            this.f12921h.f12889b = true;
            p.a aVar = (p.a) eVar;
            int iH0 = aVar.H0();
            boolean zG0 = aVar.G0();
            int i6 = 0;
            if (iH0 == 0) {
                this.f12921h.f12892e = f.a.LEFT;
                while (i6 < aVar.f12812x0) {
                    p.e eVar2 = aVar.f12811w0[i6];
                    if (zG0 || eVar2.M() != 8) {
                        f fVar = eVar2.f12762e.f12921h;
                        fVar.f12898k.add(this.f12921h);
                        this.f12921h.f12899l.add(fVar);
                    }
                    i6++;
                }
            } else {
                if (iH0 != 1) {
                    if (iH0 == 2) {
                        this.f12921h.f12892e = f.a.TOP;
                        while (i6 < aVar.f12812x0) {
                            p.e eVar3 = aVar.f12811w0[i6];
                            if (zG0 || eVar3.M() != 8) {
                                f fVar2 = eVar3.f12764f.f12921h;
                                fVar2.f12898k.add(this.f12921h);
                                this.f12921h.f12899l.add(fVar2);
                            }
                            i6++;
                        }
                    } else {
                        if (iH0 != 3) {
                            return;
                        }
                        this.f12921h.f12892e = f.a.BOTTOM;
                        while (i6 < aVar.f12812x0) {
                            p.e eVar4 = aVar.f12811w0[i6];
                            if (zG0 || eVar4.M() != 8) {
                                f fVar3 = eVar4.f12764f.f12922i;
                                fVar3.f12898k.add(this.f12921h);
                                this.f12921h.f12899l.add(fVar3);
                            }
                            i6++;
                        }
                    }
                    q(this.f12915b.f12764f.f12921h);
                    mVar = this.f12915b.f12764f;
                    q(mVar.f12922i);
                }
                this.f12921h.f12892e = f.a.RIGHT;
                while (i6 < aVar.f12812x0) {
                    p.e eVar5 = aVar.f12811w0[i6];
                    if (zG0 || eVar5.M() != 8) {
                        f fVar4 = eVar5.f12762e.f12922i;
                        fVar4.f12898k.add(this.f12921h);
                        this.f12921h.f12899l.add(fVar4);
                    }
                    i6++;
                }
            }
            q(this.f12915b.f12762e.f12921h);
            mVar = this.f12915b.f12762e;
            q(mVar.f12922i);
        }
    }

    @Override // q.m
    public void e() {
        p.e eVar = this.f12915b;
        if (eVar instanceof p.a) {
            int iH0 = ((p.a) eVar).H0();
            if (iH0 == 0 || iH0 == 1) {
                this.f12915b.B0(this.f12921h.f12894g);
            } else {
                this.f12915b.C0(this.f12921h.f12894g);
            }
        }
    }

    @Override // q.m
    void f() {
        this.f12916c = null;
        this.f12921h.c();
    }

    @Override // q.m
    boolean m() {
        return false;
    }
}
