package g;

import f.InterfaceC0255j$c;
import j$.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
final class j$B1 extends j$L1 implements j$K1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f.j$V f10161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ BiConsumer f10162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ InterfaceC0255j$c f10163d;

    j$B1(f.j$V j_v, BiConsumer biConsumer, InterfaceC0255j$c interfaceC0255j$c) {
        this.f10161b = j_v;
        this.f10162c = biConsumer;
        this.f10163d = interfaceC0255j$c;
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
        this.f10225a = this.f10161b.get();
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final void s(Object obj) {
        this.f10162c.n(this.f10225a, obj);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ boolean o() {
        return false;
    }

    @Override // g.j$K1
    public final void v(j$K1 j_k1) {
        this.f10225a = this.f10163d.p(this.f10225a, ((j$B1) j_k1).f10225a);
    }
}
