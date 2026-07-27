package g;

import e.C0242j$p;

/* JADX INFO: loaded from: classes2.dex */
final class j$J1 implements j$K1, InterfaceC0279j$a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f10216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f10217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ f.j$C f10218c;

    j$J1(f.j$C j_c) {
        this.f10218c = j_c;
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
        if (this.f10216a) {
            this.f10216a = false;
        } else {
            j6 = this.f10218c.k(this.f10217b, j6);
        }
        this.f10217b = j6;
    }

    @Override // f.j$V
    public final Object get() {
        return this.f10216a ? C0242j$p.a() : C0242j$p.d(this.f10217b);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void h() {
    }

    @Override // g.InterfaceC0284j$b2
    public final void i(long j6) {
        this.f10216a = true;
        this.f10217b = 0L;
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
        j$J1 j_j1 = (j$J1) j_k1;
        if (j_j1.f10216a) {
            return;
        }
        f(j_j1.f10217b);
    }
}
