package g;

import j$.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
final class j$C1 extends j$L1 implements j$K1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f.j$V f10173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ BiConsumer f10174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ BiConsumer f10175d;

    j$C1(f.j$V j_v, BiConsumer biConsumer, BiConsumer biConsumer2) {
        this.f10173b = j_v;
        this.f10174c = biConsumer;
        this.f10175d = biConsumer2;
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void d(double d6) {
        AbstractC0350j$s0.j();
        throw null;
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
        this.f10225a = this.f10173b.get();
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final void s(Object obj) {
        this.f10174c.n(this.f10225a, obj);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ boolean o() {
        return false;
    }

    @Override // g.j$K1
    public final void v(j$K1 j_k1) {
        this.f10175d.n(this.f10225a, ((j$C1) j_k1).f10225a);
    }
}
