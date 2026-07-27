package f;

import java.util.function.DoubleToLongFunction;

/* JADX INFO: renamed from: f.j$n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0266j$n implements InterfaceC0267j$o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DoubleToLongFunction f9926a;

    private /* synthetic */ C0266j$n(DoubleToLongFunction doubleToLongFunction) {
        this.f9926a = doubleToLongFunction;
    }

    public static /* synthetic */ C0266j$n a(DoubleToLongFunction doubleToLongFunction) {
        if (doubleToLongFunction == null) {
            return null;
        }
        return new C0266j$n(doubleToLongFunction);
    }

    @Override // f.InterfaceC0267j$o
    public final /* synthetic */ long d(double d6) {
        return this.f9926a.applyAsLong(d6);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof C0266j$n) {
            obj = ((C0266j$n) obj).f9926a;
        }
        return this.f9926a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f9926a.hashCode();
    }
}
