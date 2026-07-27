package g;

import e.AbstractC0227j$a;
import f.InterfaceC0257j$e;

/* JADX INFO: loaded from: classes2.dex */
final class j$e3 extends j$R2 implements e.j$F {
    j$e3(AbstractC0350j$s0 abstractC0350j$s0, e.j$J j_j, boolean z5) {
        super(abstractC0350j$s0, j_j, z5);
    }

    j$e3(AbstractC0350j$s0 abstractC0350j$s0, C0276j$a c0276j$a, boolean z5) {
        super(abstractC0350j$s0, c0276j$a, z5);
    }

    @Override // e.j$J
    public final /* synthetic */ void b(InterfaceC0257j$e interfaceC0257j$e) {
        AbstractC0227j$a.f(this, interfaceC0257j$e);
    }

    @Override // e.j$H
    /* JADX INFO: renamed from: c */
    public final void l(f.j$E j_e) {
        if (this.f10291h != null || this.f10292i) {
            while (p(j_e)) {
            }
            return;
        }
        j_e.getClass();
        e();
        j$d3 j_d3 = new j$d3(j_e, 1);
        this.f10285b.s0(this.f10287d, j_d3);
        this.f10292i = true;
    }

    @Override // g.j$R2
    final void f() {
        j$H2 j_h2 = new j$H2();
        this.f10291h = j_h2;
        this.f10288e = this.f10285b.t0(new j$d3(j_h2, 0));
        this.f10289f = new C0276j$a(6, this);
    }

    @Override // g.j$R2
    final j$R2 h(e.j$J j_j) {
        return new j$e3(this.f10285b, j_j, this.f10284a);
    }

    @Override // e.j$H
    public final boolean p(f.j$E j_e) {
        j_e.getClass();
        boolean zA = a();
        if (zA) {
            j$H2 j_h2 = (j$H2) this.f10291h;
            long j6 = this.f10290g;
            int iY = j_h2.y(j6);
            j_e.f((j_h2.f10349c == 0 && iY == 0) ? ((long[]) j_h2.f10219e)[(int) j6] : ((long[][]) j_h2.f10220f)[iY][(int) (j6 - j_h2.f10350d[iY])]);
        }
        return zA;
    }

    @Override // e.j$J
    public final /* synthetic */ boolean r(InterfaceC0257j$e interfaceC0257j$e) {
        return AbstractC0227j$a.s(this, interfaceC0257j$e);
    }

    @Override // g.j$R2, e.j$J
    public final e.j$F trySplit() {
        return (e.j$F) super.trySplit();
    }
}
