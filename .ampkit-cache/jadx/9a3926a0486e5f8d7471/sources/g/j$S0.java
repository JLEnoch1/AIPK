package g;

import f.InterfaceC0257j$e;
import f.InterfaceC0274j$v;

/* JADX INFO: loaded from: classes2.dex */
final class j$S0 extends j$U0 implements InterfaceC0378j$z0 {
    j$S0() {
    }

    @Override // g.j$B0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void p(Long[] lArr, int i6) {
        AbstractC0350j$s0.x(this, lArr, i6);
    }

    @Override // g.j$B0
    public final /* synthetic */ void b(InterfaceC0257j$e interfaceC0257j$e) {
        AbstractC0350j$s0.A(this, interfaceC0257j$e);
    }

    @Override // g.j$U0, g.j$B0
    public final j$A0 c(int i6) {
        throw new IndexOutOfBoundsException();
    }

    @Override // g.j$U0, g.j$B0
    public final /* bridge */ /* synthetic */ j$B0 c(int i6) {
        c(i6);
        throw null;
    }

    @Override // g.j$A0
    public final Object k() {
        return AbstractC0350j$s0.f10473f;
    }

    @Override // g.j$U0, g.j$B0
    public final /* synthetic */ j$B0 r(long j6, long j7, InterfaceC0274j$v interfaceC0274j$v) {
        return AbstractC0350j$s0.D(this, j6, j7);
    }

    @Override // g.j$B0
    public final e.j$H spliterator() {
        return e.j$X.d();
    }

    @Override // g.j$B0
    public final e.j$J spliterator() {
        return e.j$X.d();
    }
}
