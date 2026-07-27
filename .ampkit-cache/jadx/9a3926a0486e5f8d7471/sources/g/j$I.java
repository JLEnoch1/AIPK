package g;

/* JADX INFO: loaded from: classes2.dex */
abstract class j$I implements j$y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f10204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f10205b;

    j$I() {
    }

    @Override // g.InterfaceC0284j$b2
    public /* synthetic */ void d(double d6) {
        AbstractC0350j$s0.j();
        throw null;
    }

    @Override // g.InterfaceC0284j$b2
    public /* synthetic */ void e(int i6) {
        AbstractC0350j$s0.s();
        throw null;
    }

    @Override // g.InterfaceC0284j$b2
    public /* synthetic */ void f(long j6) {
        AbstractC0350j$s0.t();
        throw null;
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void h() {
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void i(long j6) {
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void s(Object obj) {
        if (this.f10204a) {
            return;
        }
        this.f10204a = true;
        this.f10205b = obj;
    }

    @Override // g.InterfaceC0284j$b2
    public final boolean o() {
        return this.f10204a;
    }
}
