package f;

import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j$U implements j$V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Supplier f9915a;

    private /* synthetic */ j$U(Supplier supplier) {
        this.f9915a = supplier;
    }

    public static /* synthetic */ j$U a(Supplier supplier) {
        if (supplier == null) {
            return null;
        }
        return new j$U(supplier);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof j$U) {
            obj = ((j$U) obj).f9915a;
        }
        return this.f9915a.equals(obj);
    }

    @Override // f.j$V
    public final /* synthetic */ Object get() {
        return this.f9915a.get();
    }

    public final /* synthetic */ int hashCode() {
        return this.f9915a.hashCode();
    }
}
