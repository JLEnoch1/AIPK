package f;

import java.util.Comparator;

/* JADX INFO: renamed from: f.j$a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0253j$a implements InterfaceC0255j$c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Comparator f9918b;

    public /* synthetic */ C0253j$a(Comparator comparator, int i6) {
        this.f9917a = i6;
        this.f9918b = comparator;
    }

    @Override // j$.util.function.BiFunction
    public final Object p(Object obj, Object obj2) {
        int i6 = this.f9917a;
        Comparator comparator = this.f9918b;
        switch (i6) {
            case 0:
                if (comparator.compare(obj, obj2) < 0) {
                    break;
                }
                break;
            default:
                if (comparator.compare(obj, obj2) > 0) {
                    break;
                }
                break;
        }
        return obj2;
    }
}
