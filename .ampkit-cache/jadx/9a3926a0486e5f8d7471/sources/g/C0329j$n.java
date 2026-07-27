package g;

import f.InterfaceC0261j$i;
import f.InterfaceC0272j$t;
import j$.util.function.Function;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: g.j$n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0329j$n extends j$X1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10422b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object f10423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ AbstractC0285j$c f10424d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0329j$n(C0333j$o c0333j$o, InterfaceC0284j$b2 interfaceC0284j$b2) {
        super(interfaceC0284j$b2);
        this.f10424d = c0333j$o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0329j$n(C0349j$s c0349j$s, InterfaceC0284j$b2 interfaceC0284j$b2) {
        super(interfaceC0284j$b2);
        this.f10424d = c0349j$s;
        this.f10423c = new C0341j$q(0, interfaceC0284j$b2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0329j$n(C0357j$u c0357j$u, InterfaceC0284j$b2 interfaceC0284j$b2) {
        super(interfaceC0284j$b2);
        this.f10424d = c0357j$u;
        this.f10423c = new j$R(0, interfaceC0284j$b2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0329j$n(C0361j$v c0361j$v, InterfaceC0284j$b2 interfaceC0284j$b2) {
        super(interfaceC0284j$b2);
        this.f10424d = c0361j$v;
        this.f10423c = new C0286j$c0(0, interfaceC0284j$b2);
    }

    @Override // g.j$X1, g.InterfaceC0284j$b2
    public final void h() {
        switch (this.f10422b) {
            case 0:
                this.f10423c = null;
                this.f10308a.h();
                break;
            default:
                super.h();
                break;
        }
    }

    @Override // g.InterfaceC0284j$b2
    public final void i(long j6) {
        int i6 = this.f10422b;
        InterfaceC0284j$b2 interfaceC0284j$b2 = this.f10308a;
        switch (i6) {
            case 0:
                this.f10423c = new HashSet();
                interfaceC0284j$b2.i(-1L);
                break;
            case 1:
                interfaceC0284j$b2.i(-1L);
                break;
            case 2:
                interfaceC0284j$b2.i(-1L);
                break;
            default:
                interfaceC0284j$b2.i(-1L);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final void s(Object obj) {
        int i6 = this.f10422b;
        AbstractC0285j$c abstractC0285j$c = this.f10424d;
        switch (i6) {
            case 0:
                if (((Set) this.f10423c).contains(obj)) {
                    return;
                }
                ((Set) this.f10423c).add(obj);
                this.f10308a.s(obj);
                return;
            case 1:
                InterfaceC0314j$j0 interfaceC0314j$j0 = (InterfaceC0314j$j0) ((Function) ((C0361j$v) abstractC0285j$c).f10495u).a(obj);
                if (interfaceC0314j$j0 != 0) {
                    try {
                        interfaceC0314j$j0.sequential().c((f.j$E) this.f10423c);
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
            case 2:
                InterfaceC0282j$b0 interfaceC0282j$b0 = (InterfaceC0282j$b0) ((Function) ((C0357j$u) abstractC0285j$c).f10488u).a(obj);
                if (interfaceC0282j$b0 != 0) {
                    try {
                        interfaceC0282j$b0.sequential().i((InterfaceC0272j$t) this.f10423c);
                    } catch (Throwable th3) {
                        try {
                            ((AbstractC0285j$c) interfaceC0282j$b0).close();
                            break;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                    break;
                }
                if (interfaceC0282j$b0 != 0) {
                    ((AbstractC0285j$c) interfaceC0282j$b0).close();
                    return;
                }
                return;
            default:
                j$C j_c = (j$C) ((Function) ((C0349j$s) abstractC0285j$c).f10467u).a(obj);
                if (j_c != 0) {
                    try {
                        j_c.sequential().d((InterfaceC0261j$i) this.f10423c);
                    } catch (Throwable th5) {
                        try {
                            ((AbstractC0285j$c) j_c).close();
                            break;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                    break;
                }
                if (j_c != 0) {
                    ((AbstractC0285j$c) j_c).close();
                    return;
                }
                return;
        }
    }
}
