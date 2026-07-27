package kotlin.collections;

import defpackage.pn1;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class b0 extends a0 {
    public static <K, V> Map<K, V> h() {
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        pn1.d(emptyMap, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return emptyMap;
    }

    public static <K, V> V i(Map<K, ? extends V> map, K k) {
        pn1.f(map, "<this>");
        return (V) z.a(map, k);
    }

    public static <K, V> HashMap<K, V> j(Pair<? extends K, ? extends V>... pairArr) {
        pn1.f(pairArr, "pairs");
        HashMap<K, V> map = new HashMap<>(a0.e(pairArr.length));
        q(map, pairArr);
        return map;
    }

    public static <K, V> Map<K, V> k(Pair<? extends K, ? extends V>... pairArr) {
        pn1.f(pairArr, "pairs");
        return pairArr.length > 0 ? u(pairArr, new LinkedHashMap(a0.e(pairArr.length))) : h();
    }

    public static <K, V> Map<K, V> l(Pair<? extends K, ? extends V>... pairArr) {
        pn1.f(pairArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(a0.e(pairArr.length));
        q(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> m(Map<K, ? extends V> map) {
        pn1.f(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? map : a0.g(map) : h();
    }

    public static <K, V> Map<K, V> n(Map<? extends K, ? extends V> map, Map<? extends K, ? extends V> map2) {
        pn1.f(map, "<this>");
        pn1.f(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static <K, V> Map<K, V> o(Map<? extends K, ? extends V> map, Pair<? extends K, ? extends V> pair) {
        pn1.f(map, "<this>");
        pn1.f(pair, "pair");
        if (map.isEmpty()) {
            return a0.f(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.getFirst(), pair.getSecond());
        return linkedHashMap;
    }

    public static final <K, V> void p(Map<? super K, ? super V> map, Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        pn1.f(map, "<this>");
        pn1.f(iterable, "pairs");
        for (Pair<? extends K, ? extends V> pair : iterable) {
            map.put(pair.component1(), pair.component2());
        }
    }

    public static <K, V> void q(Map<? super K, ? super V> map, Pair<? extends K, ? extends V>[] pairArr) {
        pn1.f(map, "<this>");
        pn1.f(pairArr, "pairs");
        for (Pair<? extends K, ? extends V> pair : pairArr) {
            map.put(pair.component1(), pair.component2());
        }
    }

    public static <K, V> Map<K, V> r(Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        pn1.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return m(s(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return h();
        }
        if (size != 1) {
            return s(iterable, new LinkedHashMap(a0.e(collection.size())));
        }
        return a0.f(iterable instanceof List ? (Pair<? extends K, ? extends V>) ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M s(Iterable<? extends Pair<? extends K, ? extends V>> iterable, M m) {
        pn1.f(iterable, "<this>");
        pn1.f(m, "destination");
        p(m, iterable);
        return m;
    }

    public static <K, V> Map<K, V> t(Map<? extends K, ? extends V> map) {
        pn1.f(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? v(map) : a0.g(map) : h();
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M u(Pair<? extends K, ? extends V>[] pairArr, M m) {
        pn1.f(pairArr, "<this>");
        pn1.f(m, "destination");
        q(m, pairArr);
        return m;
    }

    public static <K, V> Map<K, V> v(Map<? extends K, ? extends V> map) {
        pn1.f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
