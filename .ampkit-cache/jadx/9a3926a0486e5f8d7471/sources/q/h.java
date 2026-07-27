package q;

/* JADX INFO: loaded from: classes.dex */
class h extends m {
    public h(p.e eVar) {
        super(eVar);
        eVar.f12762e.f();
        eVar.f12764f.f();
        this.f12919f = ((p.g) eVar).G0();
    }

    private void q(f fVar) {
        this.f12921h.f12898k.add(fVar);
        fVar.f12899l.add(this.f12921h);
    }

    @Override // q.m, q.d
    public void a(d dVar) {
        f fVar = this.f12921h;
        if (fVar.f12890c && !fVar.f12897j) {
            this.f12921h.d((int) ((((f) fVar.f12899l.get(0)).f12894g * ((p.g) this.f12915b).J0()) + 0.5f));
        }
    }

    @Override // q.m
    void d() {
        f fVar;
        m mVar;
        f fVar2;
        p.g gVar = (p.g) this.f12915b;
        int iH0 = gVar.H0();
        int iI0 = gVar.I0();
        gVar.J0();
        if (gVar.G0() == 1) {
            f fVar3 = this.f12921h;
            if (iH0 != -1) {
                fVar3.f12899l.add(this.f12915b.N.f12762e.f12921h);
                this.f12915b.N.f12762e.f12921h.f12898k.add(this.f12921h);
                fVar2 = this.f12921h;
            } else if (iI0 != -1) {
                fVar3.f12899l.add(this.f12915b.N.f12762e.f12922i);
                this.f12915b.N.f12762e.f12922i.f12898k.add(this.f12921h);
                fVar2 = this.f12921h;
                iH0 = -iI0;
            } else {
                fVar3.f12889b = true;
                fVar3.f12899l.add(this.f12915b.N.f12762e.f12922i);
                this.f12915b.N.f12762e.f12922i.f12898k.add(this.f12921h);
                q(this.f12915b.f12762e.f12921h);
                mVar = this.f12915b.f12762e;
            }
            fVar2.f12893f = iH0;
            q(this.f12915b.f12762e.f12921h);
            mVar = this.f12915b.f12762e;
        } else {
            f fVar4 = this.f12921h;
            if (iH0 != -1) {
                fVar4.f12899l.add(this.f12915b.N.f12764f.f12921h);
                this.f12915b.N.f12764f.f12921h.f12898k.add(this.f12921h);
                fVar = this.f12921h;
            } else if (iI0 != -1) {
                fVar4.f12899l.add(this.f12915b.N.f12764f.f12922i);
                this.f12915b.N.f12764f.f12922i.f12898k.add(this.f12921h);
                fVar = this.f12921h;
                iH0 = -iI0;
            } else {
                fVar4.f12889b = true;
                fVar4.f12899l.add(this.f12915b.N.f12764f.f12922i);
                this.f12915b.N.f12764f.f12922i.f12898k.add(this.f12921h);
                q(this.f12915b.f12764f.f12921h);
                mVar = this.f12915b.f12764f;
            }
            fVar.f12893f = iH0;
            q(this.f12915b.f12764f.f12921h);
            mVar = this.f12915b.f12764f;
        }
        q(mVar.f12922i);
    }

    @Override // q.m
    public void e() {
        if (((p.g) this.f12915b).G0() == 1) {
            this.f12915b.B0(this.f12921h.f12894g);
        } else {
            this.f12915b.C0(this.f12921h.f12894g);
        }
    }

    @Override // q.m
    void f() {
        this.f12921h.c();
    }

    @Override // q.m
    boolean m() {
        return false;
    }
}
