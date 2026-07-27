package g;

import f.C0264j$l;
import f.C0275j$w;
import f.InterfaceC0257j$e;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.function.BiConsumer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: g.j$l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0321j$l implements InterfaceC0257j$e, f.j$V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10405c;

    public /* synthetic */ C0321j$l(int i6, Object obj, Object obj2) {
        this.f10403a = i6;
        this.f10404b = obj;
        this.f10405c = obj2;
    }

    @Override // f.j$V
    public final Object get() {
        int i6 = this.f10403a;
        Object obj = this.f10405c;
        Object obj2 = this.f10404b;
        switch (i6) {
            case 1:
                return new C0322j$l0((C0275j$w) obj, (EnumC0338j$p0) obj2);
            case 2:
                final EnumC0338j$p0 enumC0338j$p0 = (EnumC0338j$p0) obj2;
                final f.j$T j_t = (f.j$T) obj;
                return new AbstractC0334j$o0(j_t, enumC0338j$p0) { // from class: g.j$k0

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ EnumC0338j$p0 f10394c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    final /* synthetic */ f.j$T f10395d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(enumC0338j$p0);
                        this.f10394c = enumC0338j$p0;
                    }

                    @Override // f.InterfaceC0257j$e
                    /* JADX INFO: renamed from: j */
                    public final void s(Object obj3) {
                        if (this.f10433a) {
                            return;
                        }
                        boolean zL = this.f10395d.l(obj3);
                        EnumC0338j$p0 enumC0338j$p02 = this.f10394c;
                        if (zL == enumC0338j$p02.f10444a) {
                            this.f10433a = true;
                            this.f10434b = enumC0338j$p02.f10445b;
                        }
                    }
                };
            case 3:
                return new C0330j$n0((C0264j$l) obj, (EnumC0338j$p0) obj2);
            default:
                return new C0326j$m0((f.j$H) obj, (EnumC0338j$p0) obj2);
        }
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final void s(Object obj) {
        int i6 = this.f10403a;
        Object obj2 = this.f10405c;
        Object obj3 = this.f10404b;
        switch (i6) {
            case 0:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) obj2;
                if (obj != null) {
                    concurrentHashMap.putIfAbsent(obj, Boolean.TRUE);
                } else {
                    atomicBoolean.set(true);
                }
                break;
            case 5:
                ((BiConsumer) obj3).n(obj2, obj);
                break;
            default:
                ((j$Y2) obj3).t((InterfaceC0257j$e) obj2, obj);
                break;
        }
    }
}
