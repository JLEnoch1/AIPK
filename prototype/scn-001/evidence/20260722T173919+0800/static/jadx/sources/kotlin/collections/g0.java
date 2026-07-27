package kotlin.collections;

import defpackage.pn1;
import java.util.Collections;
import java.util.Set;
import kotlin.collections.builders.SetBuilder;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class g0 {
    public static <E> Set<E> a(Set<E> set) {
        pn1.f(set, "builder");
        return ((SetBuilder) set).build();
    }

    public static <E> Set<E> b(int i) {
        return new SetBuilder(i);
    }

    public static <T> Set<T> c(T t) {
        Set<T> setSingleton = Collections.singleton(t);
        pn1.e(setSingleton, "singleton(element)");
        return setSingleton;
    }
}
