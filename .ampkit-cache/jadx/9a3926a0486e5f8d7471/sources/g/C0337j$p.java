package g;

import f.InterfaceC0255j$c;
import j$.util.function.BiConsumer;

/* JADX INFO: renamed from: g.j$p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0337j$p implements InterfaceC0255j$c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BiConsumer f10439b;

    public /* synthetic */ C0337j$p(BiConsumer biConsumer, int i6) {
        this.f10438a = i6;
        this.f10439b = biConsumer;
    }

    @Override // j$.util.function.BiFunction
    public final Object p(Object obj, Object obj2) {
        int i6 = this.f10438a;
        BiConsumer biConsumer = this.f10439b;
        switch (i6) {
            case 0:
                biConsumer.n(obj, obj2);
                break;
            case 1:
                int i7 = j$Z.f10314s;
                biConsumer.n(obj, obj2);
                break;
            default:
                int i8 = AbstractC0306j$h0.f10375s;
                biConsumer.n(obj, obj2);
                break;
        }
        return obj;
    }
}
