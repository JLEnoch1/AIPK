package g;

import f.InterfaceC0255j$c;

/* JADX INFO: renamed from: g.j$s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0351j$s1 extends j$L1 implements j$K1, InterfaceC0279j$a2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f.j$V f10475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ f.j$R f10476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ InterfaceC0255j$c f10477d;

    C0351j$s1(f.j$V j_v, f.j$R j_r, InterfaceC0255j$c interfaceC0255j$c) {
        this.f10475b = j_v;
        this.f10476c = j_r;
        this.f10477d = interfaceC0255j$c;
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
    public final void f(long j6) {
        this.f10476c.l(this.f10225a, j6);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void h() {
    }

    @Override // g.InterfaceC0284j$b2
    public final void i(long j6) {
        this.f10225a = this.f10475b.get();
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ void s(Object obj) {
        q((Long) obj);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ boolean o() {
        return false;
    }

    @Override // g.InterfaceC0279j$a2
    public final /* synthetic */ void q(Long l6) {
        AbstractC0350j$s0.q(this, l6);
    }

    @Override // g.j$K1
    public final void v(j$K1 j_k1) {
        this.f10225a = this.f10477d.p(this.f10225a, ((C0351j$s1) j_k1).f10225a);
    }
}
