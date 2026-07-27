package g;

import f.InterfaceC0257j$e;
import j$.util.function.ToDoubleFunction;
import j$.util.function.ToIntFunction;
import j$.util.function.ToLongFunction;

/* JADX INFO: loaded from: classes2.dex */
final class j$N1 extends j$X1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC0285j$c f10233c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j$N1(AbstractC0285j$c abstractC0285j$c, InterfaceC0284j$b2 interfaceC0284j$b2, int i6) {
        super(interfaceC0284j$b2);
        this.f10232b = i6;
        this.f10233c = abstractC0285j$c;
    }

    @Override // g.InterfaceC0284j$b2
    public final void i(long j6) {
        int i6 = this.f10232b;
        InterfaceC0284j$b2 interfaceC0284j$b2 = this.f10308a;
        switch (i6) {
            case 1:
                interfaceC0284j$b2.i(-1L);
                break;
            case 6:
                interfaceC0284j$b2.i(-1L);
                break;
            default:
                interfaceC0284j$b2.i(j6);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final void s(Object obj) {
        int i6 = this.f10232b;
        InterfaceC0284j$b2 interfaceC0284j$b2 = this.f10308a;
        AbstractC0285j$c abstractC0285j$c = this.f10233c;
        switch (i6) {
            case 0:
                ((InterfaceC0257j$e) ((C0353j$t) abstractC0285j$c).f10480u).s(obj);
                interfaceC0284j$b2.s(obj);
                return;
            case 1:
                if (((f.j$T) ((C0353j$t) abstractC0285j$c).f10480u).l(obj)) {
                    interfaceC0284j$b2.s(obj);
                    return;
                }
                return;
            case 2:
                interfaceC0284j$b2.s(((j$P1) abstractC0285j$c).f10251u.a(obj));
                return;
            case 3:
                interfaceC0284j$b2.e(((ToIntFunction) ((C0357j$u) abstractC0285j$c).f10488u).a(obj));
                return;
            case 4:
                interfaceC0284j$b2.f(((ToLongFunction) ((C0361j$v) abstractC0285j$c).f10495u).c(obj));
                return;
            case 5:
                interfaceC0284j$b2.d(((ToDoubleFunction) ((C0349j$s) abstractC0285j$c).f10467u).e(obj));
                return;
            default:
                InterfaceC0305j$h interfaceC0305j$h = (j$M2) ((j$P1) abstractC0285j$c).f10251u.a(obj);
                if (interfaceC0305j$h != null) {
                    try {
                        AbstractC0285j$c abstractC0285j$c2 = (AbstractC0285j$c) interfaceC0305j$h;
                        abstractC0285j$c2.J0();
                        ((j$M2) abstractC0285j$c2).b(interfaceC0284j$b2);
                    } catch (Throwable th) {
                        try {
                            ((AbstractC0285j$c) interfaceC0305j$h).close();
                            break;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                    break;
                }
                if (interfaceC0305j$h != null) {
                    ((AbstractC0285j$c) interfaceC0305j$h).close();
                    return;
                }
                return;
        }
    }
}
