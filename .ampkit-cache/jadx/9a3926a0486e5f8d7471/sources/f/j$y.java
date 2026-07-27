package f;

import java.util.function.IntToLongFunction;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j$y implements j$z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IntToLongFunction f9933a;

    private /* synthetic */ j$y(IntToLongFunction intToLongFunction) {
        this.f9933a = intToLongFunction;
    }

    public static /* synthetic */ j$y a(IntToLongFunction intToLongFunction) {
        if (intToLongFunction == null) {
            return null;
        }
        return new j$y(intToLongFunction);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof j$y) {
            obj = ((j$y) obj).f9933a;
        }
        return this.f9933a.equals(obj);
    }

    @Override // f.j$z
    public final /* synthetic */ long h(int i6) {
        return this.f9933a.applyAsLong(i6);
    }

    public final /* synthetic */ int hashCode() {
        return this.f9933a.hashCode();
    }
}
