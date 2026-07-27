package kotlin.collections;

import defpackage.pn1;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class h0 extends g0 {
    public static <T> Set<T> d() {
        return EmptySet.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Set<T> e(Set<? extends T> set) {
        pn1.f(set, "<this>");
        int size = set.size();
        return size != 0 ? size != 1 ? set : g0.c(set.iterator().next()) : d();
    }

    public static <T> Set<T> f(T... tArr) {
        pn1.f(tArr, "elements");
        return tArr.length > 0 ? k.E(tArr) : d();
    }
}
