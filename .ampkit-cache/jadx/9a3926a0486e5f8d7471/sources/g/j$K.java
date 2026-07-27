package g;

import f.InterfaceC0261j$i;

/* JADX INFO: loaded from: classes2.dex */
final class j$K extends j$O implements j$Y1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final InterfaceC0261j$i f10221b;

    j$K(InterfaceC0261j$i interfaceC0261j$i, boolean z5) {
        super(z5);
        this.f10221b = interfaceC0261j$i;
    }

    @Override // g.j$O, g.InterfaceC0284j$b2
    public final void d(double d6) {
        this.f10221b.d(d6);
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ void s(Object obj) {
        s((Double) obj);
    }

    @Override // g.j$Y1
    public final /* synthetic */ void s(Double d6) {
        AbstractC0350j$s0.m(this, d6);
    }
}
