package f;

import java.util.function.LongToIntFunction;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j$J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LongToIntFunction f9909a;

    private /* synthetic */ j$J(LongToIntFunction longToIntFunction) {
        this.f9909a = longToIntFunction;
    }

    public static /* synthetic */ j$J a(LongToIntFunction longToIntFunction) {
        if (longToIntFunction == null) {
            return null;
        }
        return new j$J(longToIntFunction);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof j$J) {
            obj = ((j$J) obj).f9909a;
        }
        return this.f9909a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f9909a.hashCode();
    }
}
