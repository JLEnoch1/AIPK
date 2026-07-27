package f;

import java.util.function.LongPredicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j$H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LongPredicate f9907a;

    private /* synthetic */ j$H(LongPredicate longPredicate) {
        this.f9907a = longPredicate;
    }

    public static /* synthetic */ j$H a(LongPredicate longPredicate) {
        if (longPredicate == null) {
            return null;
        }
        return new j$H(longPredicate);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof j$H) {
            obj = ((j$H) obj).f9907a;
        }
        return this.f9907a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f9907a.hashCode();
    }
}
