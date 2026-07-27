package e;

import j$.util.function.Function;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: renamed from: e.j$d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0230j$d implements Comparator, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Comparator f9489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9490c;

    public /* synthetic */ C0230j$d(Comparator comparator, Object obj, int i6) {
        this.f9488a = i6;
        this.f9489b = comparator;
        this.f9490c = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f9488a) {
            case 0:
                Comparator comparator = this.f9489b;
                Comparator comparator2 = (Comparator) this.f9490c;
                int iCompare = comparator.compare(obj, obj2);
                return iCompare != 0 ? iCompare : comparator2.compare(obj, obj2);
            default:
                Comparator comparator3 = this.f9489b;
                Function function = (Function) this.f9490c;
                return comparator3.compare(function.a(obj), function.a(obj2));
        }
    }
}
