package kotlin.collections;

import defpackage.pn1;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class i0 extends h0 {
    public static <T> Set<T> g(Set<? extends T> set, Iterable<? extends T> iterable) {
        pn1.f(set, "<this>");
        pn1.f(iterable, "elements");
        Collection<?> collectionY = t.y(iterable);
        if (collectionY.isEmpty()) {
            return CollectionsKt___CollectionsKt.m0(set);
        }
        if (!(collectionY instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionY);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (T t : set) {
            if (!collectionY.contains(t)) {
                linkedHashSet2.add(t);
            }
        }
        return linkedHashSet2;
    }

    public static <T> Set<T> h(Set<? extends T> set, Iterable<? extends T> iterable) {
        int size;
        pn1.f(set, "<this>");
        pn1.f(iterable, "elements");
        Integer numT = p.t(iterable);
        if (numT != null) {
            size = set.size() + numT.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(a0.e(size));
        linkedHashSet.addAll(set);
        t.w(linkedHashSet, iterable);
        return linkedHashSet;
    }
}
