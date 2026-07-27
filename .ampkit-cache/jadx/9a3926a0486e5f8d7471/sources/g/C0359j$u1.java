package g;

import f.InterfaceC0259j$g;

/* JADX INFO: renamed from: g.j$u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0359j$u1 implements j$K1, j$Y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f10489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ double f10490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ InterfaceC0259j$g f10491c;

    C0359j$u1(double d6, InterfaceC0259j$g interfaceC0259j$g) {
        this.f10490b = d6;
        this.f10491c = interfaceC0259j$g;
    }

    @Override // g.InterfaceC0284j$b2
    public final void d(double d6) {
        this.f10489a = this.f10491c.k(this.f10489a, d6);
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

    @Override // f.j$V
    public final Object get() {
        return Double.valueOf(this.f10489a);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void h() {
    }

    @Override // g.InterfaceC0284j$b2
    public final void i(long j6) {
        this.f10489a = this.f10490b;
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
        d(((C0359j$u1) j_k1).f10489a);
    }
}
