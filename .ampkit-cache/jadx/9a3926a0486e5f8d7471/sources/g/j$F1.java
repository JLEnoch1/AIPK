package g;

import e.C0241j$o;
import f.InterfaceC0270j$r;

/* JADX INFO: loaded from: classes2.dex */
final class j$F1 implements j$K1, j$Z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f10191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ InterfaceC0270j$r f10193c;

    j$F1(InterfaceC0270j$r interfaceC0270j$r) {
        this.f10193c = interfaceC0270j$r;
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void d(double d6) {
        AbstractC0350j$s0.j();
        throw null;
    }

    @Override // g.InterfaceC0284j$b2
    public final void e(int i6) {
        if (this.f10191a) {
            this.f10191a = false;
        } else {
            i6 = this.f10193c.g(this.f10192b, i6);
        }
        this.f10192b = i6;
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void f(long j6) {
        AbstractC0350j$s0.t();
        throw null;
    }

    @Override // f.j$V
    public final Object get() {
        return this.f10191a ? C0241j$o.a() : C0241j$o.d(this.f10192b);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void h() {
    }

    @Override // g.InterfaceC0284j$b2
    public final void i(long j6) {
        this.f10191a = true;
        this.f10192b = 0;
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
        j$F1 j_f1 = (j$F1) j_k1;
        if (j_f1.f10191a) {
            return;
        }
        e(j_f1.f10192b);
    }
}
