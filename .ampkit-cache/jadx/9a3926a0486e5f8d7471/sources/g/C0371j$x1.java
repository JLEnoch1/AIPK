package g;

import f.InterfaceC0255j$c;

/* JADX INFO: renamed from: g.j$x1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0371j$x1 extends j$L1 implements j$K1, j$Y1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f.j$V f10507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ f.j$N f10508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ InterfaceC0255j$c f10509d;

    C0371j$x1(f.j$V j_v, f.j$N j_n, InterfaceC0255j$c interfaceC0255j$c) {
        this.f10507b = j_v;
        this.f10508c = j_n;
        this.f10509d = interfaceC0255j$c;
    }

    @Override // g.InterfaceC0284j$b2
    public final void d(double d6) {
        this.f10508c.b(this.f10225a, d6);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void e(int i6) {
        AbstractC0350j$s0.s();
        throw null;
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
        this.f10225a = this.f10507b.get();
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ void s(Object obj) {
        s((Double) obj);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ boolean o() {
        return false;
    }

    @Override // g.j$Y1
    public final /* synthetic */ void s(Double d6) {
        AbstractC0350j$s0.m(this, d6);
    }

    @Override // g.j$K1
    public final void v(j$K1 j_k1) {
        this.f10225a = this.f10509d.p(this.f10225a, ((C0371j$x1) j_k1).f10225a);
    }
}
