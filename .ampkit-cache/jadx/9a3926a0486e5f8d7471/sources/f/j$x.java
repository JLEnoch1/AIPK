package f;

import java.util.function.IntToDoubleFunction;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j$x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IntToDoubleFunction f9932a;

    private /* synthetic */ j$x(IntToDoubleFunction intToDoubleFunction) {
        this.f9932a = intToDoubleFunction;
    }

    public static /* synthetic */ j$x a(IntToDoubleFunction intToDoubleFunction) {
        if (intToDoubleFunction == null) {
            return null;
        }
        return new j$x(intToDoubleFunction);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof j$x) {
            obj = ((j$x) obj).f9932a;
        }
        return this.f9932a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f9932a.hashCode();
    }
}
