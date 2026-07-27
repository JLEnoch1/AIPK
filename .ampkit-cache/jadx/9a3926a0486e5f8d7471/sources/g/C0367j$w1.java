package g;

import e.C0240j$n;
import f.InterfaceC0259j$g;

/* JADX INFO: renamed from: g.j$w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0367j$w1 implements j$K1, j$Y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f10501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f10502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ InterfaceC0259j$g f10503c;

    C0367j$w1(InterfaceC0259j$g interfaceC0259j$g) {
        this.f10503c = interfaceC0259j$g;
    }

    @Override // g.InterfaceC0284j$b2
    public final void d(double d6) {
        if (this.f10501a) {
            this.f10501a = false;
        } else {
            d6 = this.f10503c.k(this.f10502b, d6);
        }
        this.f10502b = d6;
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
        return this.f10501a ? C0240j$n.a() : C0240j$n.d(this.f10502b);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void h() {
    }

    @Override // g.InterfaceC0284j$b2
    public final void i(long j6) {
        this.f10501a = true;
        this.f10502b = 0.0d;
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
        C0367j$w1 c0367j$w1 = (C0367j$w1) j_k1;
        if (c0367j$w1.f10501a) {
            return;
        }
        d(c0367j$w1.f10502b);
    }
}
