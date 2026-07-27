package g;

import f.InterfaceC0261j$i;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j$Z2 implements j$Y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0261j$i f10316b;

    public /* synthetic */ j$Z2(InterfaceC0261j$i interfaceC0261j$i, int i6) {
        this.f10315a = i6;
        this.f10316b = interfaceC0261j$i;
    }

    @Override // g.InterfaceC0284j$b2
    public final void d(double d6) {
        int i6 = this.f10315a;
        InterfaceC0261j$i interfaceC0261j$i = this.f10316b;
        switch (i6) {
            case 0:
                ((j$D2) interfaceC0261j$i).d(d6);
                break;
            default:
                interfaceC0261j$i.d(d6);
                break;
        }
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void e(int i6) {
        switch (this.f10315a) {
            case 0:
                AbstractC0350j$s0.s();
                throw null;
            default:
                AbstractC0350j$s0.s();
                throw null;
        }
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void f(long j6) {
        switch (this.f10315a) {
            case 0:
                AbstractC0350j$s0.t();
                throw null;
            default:
                AbstractC0350j$s0.t();
                throw null;
        }
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void h() {
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void i(long j6) {
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ void s(Object obj) {
        switch (this.f10315a) {
            case 0:
                s((Double) obj);
                break;
            default:
                s((Double) obj);
                break;
        }
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ boolean o() {
        return false;
    }

    @Override // g.j$Y1
    public final /* synthetic */ void s(Double d6) {
        switch (this.f10315a) {
            case 0:
                AbstractC0350j$s0.m(this, d6);
                break;
            default:
                AbstractC0350j$s0.m(this, d6);
                break;
        }
    }
}
