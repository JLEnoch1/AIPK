package g;

import f.InterfaceC0255j$c;
import j$.util.function.BiFunction;

/* JADX INFO: renamed from: g.j$y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0375j$y1 extends j$L1 implements j$K1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f10512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ BiFunction f10513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ InterfaceC0255j$c f10514d;

    C0375j$y1(Object obj, BiFunction biFunction, InterfaceC0255j$c interfaceC0255j$c) {
        this.f10512b = obj;
        this.f10513c = biFunction;
        this.f10514d = interfaceC0255j$c;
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
        this.f10225a = this.f10512b;
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final void s(Object obj) {
        this.f10225a = this.f10513c.p(this.f10225a, obj);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ boolean o() {
        return false;
    }

    @Override // g.j$K1
    public final void v(j$K1 j_k1) {
        this.f10225a = this.f10514d.p(this.f10225a, ((C0375j$y1) j_k1).f10225a);
    }
}
