package g;

import f.C0275j$w;
import f.InterfaceC0272j$t;
import f.InterfaceC0274j$v;

/* JADX INFO: loaded from: classes2.dex */
final class j$T extends j$V1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC0285j$c f10296c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j$T(AbstractC0285j$c abstractC0285j$c, InterfaceC0284j$b2 interfaceC0284j$b2, int i6) {
        super(interfaceC0284j$b2);
        this.f10295b = i6;
        this.f10296c = abstractC0285j$c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // g.InterfaceC0284j$b2
    public final void e(int i6) {
        int i7 = this.f10295b;
        AbstractC0285j$c abstractC0285j$c = this.f10296c;
        InterfaceC0284j$b2 interfaceC0284j$b2 = this.f10302a;
        switch (i7) {
            case 0:
                interfaceC0284j$b2.f(i6);
                return;
            case 1:
                ((InterfaceC0272j$t) ((C0357j$u) abstractC0285j$c).f10488u).e(i6);
                interfaceC0284j$b2.e(i6);
                return;
            case 2:
                interfaceC0284j$b2.d(i6);
                return;
            case 3:
                interfaceC0284j$b2.e(((f.j$A) ((C0357j$u) abstractC0285j$c).f10488u).f9903a.applyAsInt(i6));
                return;
            case 4:
                interfaceC0284j$b2.s(((InterfaceC0274j$v) ((C0353j$t) abstractC0285j$c).f10480u).r(i6));
                return;
            case 5:
                interfaceC0284j$b2.f(((f.j$z) ((C0361j$v) abstractC0285j$c).f10495u).h(i6));
                return;
            case 6:
                interfaceC0284j$b2.d(((f.j$x) ((C0349j$s) abstractC0285j$c).f10467u).f9932a.applyAsDouble(i6));
                return;
            case 7:
                InterfaceC0282j$b0 interfaceC0282j$b0 = (InterfaceC0282j$b0) ((InterfaceC0274j$v) ((C0357j$u) abstractC0285j$c).f10488u).r(i6);
                if (interfaceC0282j$b0 != 0) {
                    try {
                        interfaceC0282j$b0.sequential().i(new j$R(1, this));
                    } catch (Throwable th) {
                        try {
                            ((AbstractC0285j$c) interfaceC0282j$b0).close();
                            break;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                    break;
                }
                if (interfaceC0282j$b0 != 0) {
                    ((AbstractC0285j$c) interfaceC0282j$b0).close();
                    return;
                }
                return;
            default:
                if (((C0275j$w) ((C0357j$u) abstractC0285j$c).f10488u).f9931a.test(i6)) {
                    interfaceC0284j$b2.e(i6);
                    return;
                }
                return;
        }
    }

    @Override // g.InterfaceC0284j$b2
    public final void i(long j6) {
        int i6 = this.f10295b;
        InterfaceC0284j$b2 interfaceC0284j$b2 = this.f10302a;
        switch (i6) {
            case 7:
                interfaceC0284j$b2.i(-1L);
                break;
            case 8:
                interfaceC0284j$b2.i(-1L);
                break;
            default:
                interfaceC0284j$b2.i(j6);
                break;
        }
    }
}
