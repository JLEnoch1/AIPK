package g;

import f.InterfaceC0270j$r;

/* JADX INFO: loaded from: classes2.dex */
final class j$E1 implements j$K1, j$Z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f10187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ InterfaceC0270j$r f10188c;

    j$E1(int i6, InterfaceC0270j$r interfaceC0270j$r) {
        this.f10187b = i6;
        this.f10188c = interfaceC0270j$r;
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void d(double d6) {
        AbstractC0350j$s0.j();
        throw null;
    }

    @Override // g.InterfaceC0284j$b2
    public final void e(int i6) {
        this.f10186a = this.f10188c.g(this.f10186a, i6);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void f(long j6) {
        AbstractC0350j$s0.t();
        throw null;
    }

    @Override // f.j$V
    public final Object get() {
        return Integer.valueOf(this.f10186a);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void h() {
    }

    @Override // g.InterfaceC0284j$b2
    public final void i(long j6) {
        this.f10186a = this.f10187b;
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
        e(((j$E1) j_k1).f10186a);
    }
}
