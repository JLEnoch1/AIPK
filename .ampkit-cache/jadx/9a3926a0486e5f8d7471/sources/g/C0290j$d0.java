package g;

/* JADX INFO: renamed from: g.j$d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0290j$d0 extends j$W1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC0285j$c f10342c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0290j$d0(AbstractC0285j$c abstractC0285j$c, InterfaceC0284j$b2 interfaceC0284j$b2, int i6) {
        super(interfaceC0284j$b2);
        this.f10341b = i6;
        this.f10342c = abstractC0285j$c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // g.InterfaceC0284j$b2
    public final void f(long j6) {
        int i6 = this.f10341b;
        AbstractC0285j$c abstractC0285j$c = this.f10342c;
        InterfaceC0284j$b2 interfaceC0284j$b2 = this.f10306a;
        switch (i6) {
            case 0:
                interfaceC0284j$b2.d(j6);
                return;
            case 1:
                interfaceC0284j$b2.f(((f.j$L) ((C0361j$v) abstractC0285j$c).f10495u).f(j6));
                return;
            case 2:
                interfaceC0284j$b2.s(((f.j$G) ((C0353j$t) abstractC0285j$c).f10480u).t(j6));
                return;
            case 3:
                interfaceC0284j$b2.e(((f.j$J) ((C0357j$u) abstractC0285j$c).f10488u).f9909a.applyAsInt(j6));
                return;
            case 4:
                interfaceC0284j$b2.d(((f.j$I) ((C0349j$s) abstractC0285j$c).f10467u).f9908a.applyAsDouble(j6));
                return;
            case 5:
                InterfaceC0314j$j0 interfaceC0314j$j0 = (InterfaceC0314j$j0) ((f.j$G) ((C0361j$v) abstractC0285j$c).f10495u).t(j6);
                if (interfaceC0314j$j0 != 0) {
                    try {
                        interfaceC0314j$j0.sequential().c(new C0286j$c0(1, this));
                    } catch (Throwable th) {
                        try {
                            ((AbstractC0285j$c) interfaceC0314j$j0).close();
                            break;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                    break;
                }
                if (interfaceC0314j$j0 != 0) {
                    ((AbstractC0285j$c) interfaceC0314j$j0).close();
                    return;
                }
                return;
            case 6:
                if (((f.j$H) ((C0361j$v) abstractC0285j$c).f10495u).f9907a.test(j6)) {
                    interfaceC0284j$b2.f(j6);
                    return;
                }
                return;
            default:
                ((f.j$E) ((C0361j$v) abstractC0285j$c).f10495u).f(j6);
                interfaceC0284j$b2.f(j6);
                return;
        }
    }

    @Override // g.InterfaceC0284j$b2
    public final void i(long j6) {
        int i6 = this.f10341b;
        InterfaceC0284j$b2 interfaceC0284j$b2 = this.f10306a;
        switch (i6) {
            case 5:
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
}
