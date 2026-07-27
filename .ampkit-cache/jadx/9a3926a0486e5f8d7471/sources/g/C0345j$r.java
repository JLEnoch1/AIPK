package g;

import f.C0264j$l;
import f.C0265j$m;
import f.C0268j$p;
import f.InterfaceC0261j$i;
import f.InterfaceC0263j$k;
import f.InterfaceC0267j$o;

/* JADX INFO: renamed from: g.j$r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0345j$r extends j$U1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC0285j$c f10459c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0345j$r(AbstractC0285j$c abstractC0285j$c, InterfaceC0284j$b2 interfaceC0284j$b2, int i6) {
        super(interfaceC0284j$b2);
        this.f10458b = i6;
        this.f10459c = abstractC0285j$c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // g.InterfaceC0284j$b2
    public final void d(double d6) {
        int i6 = this.f10458b;
        InterfaceC0284j$b2 interfaceC0284j$b2 = this.f10300a;
        AbstractC0285j$c abstractC0285j$c = this.f10459c;
        switch (i6) {
            case 0:
                interfaceC0284j$b2.d(((C0268j$p) ((C0349j$s) abstractC0285j$c).f10467u).f9927a.applyAsDouble(d6));
                return;
            case 1:
                interfaceC0284j$b2.s(((InterfaceC0263j$k) ((C0353j$t) abstractC0285j$c).f10480u).u(d6));
                return;
            case 2:
                interfaceC0284j$b2.e(((C0265j$m) ((C0357j$u) abstractC0285j$c).f10488u).f9925a.applyAsInt(d6));
                return;
            case 3:
                interfaceC0284j$b2.f(((InterfaceC0267j$o) ((C0361j$v) abstractC0285j$c).f10495u).d(d6));
                return;
            case 4:
                j$C j_c = (j$C) ((InterfaceC0263j$k) ((C0349j$s) abstractC0285j$c).f10467u).u(d6);
                if (j_c != 0) {
                    try {
                        j_c.sequential().d(new C0341j$q(1, this));
                    } catch (Throwable th) {
                        try {
                            ((AbstractC0285j$c) j_c).close();
                            break;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                    break;
                }
                if (j_c != 0) {
                    ((AbstractC0285j$c) j_c).close();
                    return;
                }
                return;
            case 5:
                if (((C0264j$l) ((C0349j$s) abstractC0285j$c).f10467u).f9924a.test(d6)) {
                    interfaceC0284j$b2.d(d6);
                    return;
                }
                return;
            default:
                ((InterfaceC0261j$i) ((C0349j$s) abstractC0285j$c).f10467u).d(d6);
                interfaceC0284j$b2.d(d6);
                return;
        }
    }

    @Override // g.InterfaceC0284j$b2
    public final void i(long j6) {
        int i6 = this.f10458b;
        InterfaceC0284j$b2 interfaceC0284j$b2 = this.f10300a;
        switch (i6) {
            case 4:
                interfaceC0284j$b2.i(-1L);
                break;
            case 5:
                interfaceC0284j$b2.i(-1L);
                break;
            default:
                interfaceC0284j$b2.i(j6);
                break;
        }
    }
}
