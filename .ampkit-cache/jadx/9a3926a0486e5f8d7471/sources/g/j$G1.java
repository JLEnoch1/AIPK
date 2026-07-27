package g;

import f.InterfaceC0255j$c;

/* JADX INFO: loaded from: classes2.dex */
final class j$G1 extends j$L1 implements j$K1, j$Z1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f.j$V f10195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ f.j$P f10196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ InterfaceC0255j$c f10197d;

    j$G1(f.j$V j_v, f.j$P j_p, InterfaceC0255j$c interfaceC0255j$c) {
        this.f10195b = j_v;
        this.f10196c = j_p;
        this.f10197d = interfaceC0255j$c;
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void d(double d6) {
        AbstractC0350j$s0.j();
        throw null;
    }

    @Override // g.InterfaceC0284j$b2
    public final void e(int i6) {
        this.f10196c.p(i6, this.f10225a);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void f(long j6) {
        AbstractC0350j$s0.t();
        throw null;
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void h() {
    }

    @Override // g.InterfaceC0284j$b2
    public final void i(long j6) {
        this.f10225a = this.f10195b.get();
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ void s(Object obj) {
        m((Integer) obj);
    }

    @Override // g.j$Z1
    public final /* synthetic */ void m(Integer num) {
        AbstractC0350j$s0.o(this, num);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ boolean o() {
        return false;
    }

    @Override // g.j$K1
    public final void v(j$K1 j_k1) {
        this.f10225a = this.f10197d.p(this.f10225a, ((j$G1) j_k1).f10225a);
    }
}
