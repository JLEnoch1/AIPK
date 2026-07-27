package f;

import java.util.function.IntUnaryOperator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j$A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IntUnaryOperator f9903a;

    private /* synthetic */ j$A(IntUnaryOperator intUnaryOperator) {
        this.f9903a = intUnaryOperator;
    }

    public static /* synthetic */ j$A a(IntUnaryOperator intUnaryOperator) {
        if (intUnaryOperator == null) {
            return null;
        }
        return new j$A(intUnaryOperator);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof j$A) {
            obj = ((j$A) obj).f9903a;
        }
        return this.f9903a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f9903a.hashCode();
    }
}
