package g;

import f.InterfaceC0257j$e;
import f.InterfaceC0274j$v;
import java.util.List;

/* JADX INFO: renamed from: g.j$a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0276j$a implements f.j$V, f.j$G, InterfaceC0257j$e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10318b;

    public /* synthetic */ C0276j$a(int i6, Object obj) {
        this.f10317a = i6;
        this.f10318b = obj;
    }

    @Override // f.j$V
    public final Object get() {
        int i6 = this.f10317a;
        Object obj = this.f10318b;
        switch (i6) {
            case 0:
                return (e.j$J) obj;
            default:
                return ((AbstractC0285j$c) obj).C0();
        }
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final void s(Object obj) {
        int i6 = this.f10317a;
        Object obj2 = this.f10318b;
        switch (i6) {
            case 3:
                ((InterfaceC0284j$b2) obj2).s(obj);
                break;
            default:
                ((List) obj2).add(obj);
                break;
        }
    }

    @Override // f.j$G
    public final Object t(long j6) {
        InterfaceC0274j$v interfaceC0274j$v = (InterfaceC0274j$v) this.f10318b;
        int i6 = j$G0.f10194k;
        return AbstractC0350j$s0.L(j6, interfaceC0274j$v);
    }
}
