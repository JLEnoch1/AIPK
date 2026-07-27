package g;

import e.AbstractC0227j$a;
import f.InterfaceC0257j$e;
import f.InterfaceC0261j$i;

/* JADX INFO: renamed from: g.j$a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0280j$a3 extends j$R2 implements e.j$B {
    C0280j$a3(AbstractC0350j$s0 abstractC0350j$s0, e.j$J j_j, boolean z5) {
        super(abstractC0350j$s0, j_j, z5);
    }

    C0280j$a3(AbstractC0350j$s0 abstractC0350j$s0, C0276j$a c0276j$a, boolean z5) {
        super(abstractC0350j$s0, c0276j$a, z5);
    }

    @Override // e.j$J
    public final /* synthetic */ void b(InterfaceC0257j$e interfaceC0257j$e) {
        AbstractC0227j$a.d(this, interfaceC0257j$e);
    }

    @Override // g.j$R2
    final void f() {
        j$D2 j_d2 = new j$D2();
        this.f10291h = j_d2;
        this.f10288e = this.f10285b.t0(new j$Z2(j_d2, 0));
        this.f10289f = new C0276j$a(4, this);
    }

    @Override // g.j$R2
    final j$R2 h(e.j$J j_j) {
        return new C0280j$a3(this.f10285b, j_j, this.f10284a);
    }

    @Override // e.j$H
    /* JADX INFO: renamed from: k */
    public final void l(InterfaceC0261j$i interfaceC0261j$i) {
        if (this.f10291h != null || this.f10292i) {
            while (p(interfaceC0261j$i)) {
            }
            return;
        }
        interfaceC0261j$i.getClass();
        e();
        j$Z2 j_z2 = new j$Z2(interfaceC0261j$i, 1);
        this.f10285b.s0(this.f10287d, j_z2);
        this.f10292i = true;
    }

    @Override // e.j$H
    /* JADX INFO: renamed from: n */
    public final boolean p(InterfaceC0261j$i interfaceC0261j$i) {
        interfaceC0261j$i.getClass();
        boolean zA = a();
        if (zA) {
            j$D2 j_d2 = (j$D2) this.f10291h;
            long j6 = this.f10290g;
            int iY = j_d2.y(j6);
            interfaceC0261j$i.d((j_d2.f10349c == 0 && iY == 0) ? ((double[]) j_d2.f10219e)[(int) j6] : ((double[][]) j_d2.f10220f)[iY][(int) (j6 - j_d2.f10350d[iY])]);
        }
        return zA;
    }

    @Override // e.j$J
    public final /* synthetic */ boolean r(InterfaceC0257j$e interfaceC0257j$e) {
        return AbstractC0227j$a.o(this, interfaceC0257j$e);
    }

    @Override // g.j$R2, e.j$J
    public final e.j$B trySplit() {
        return (e.j$B) super.trySplit();
    }
}
