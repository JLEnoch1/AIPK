package kotlin.collections;

import com.alibaba.mtl.appmonitor.AppMonitorDelegate;
import defpackage.e31;
import defpackage.pn1;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class z {
    public static <K, V> V a(Map<K, ? extends V> map, K k) {
        pn1.f(map, "<this>");
        if (map instanceof w) {
            return (V) ((w) map).I(k);
        }
        V v = map.get(k);
        if (v != null || map.containsKey(k)) {
            return v;
        }
        throw new NoSuchElementException("Key " + k + " is missing in the map.");
    }

    public static <K, V> Map<K, V> b(Map<K, ? extends V> map, e31<? super K, ? extends V> e31Var) {
        pn1.f(map, "<this>");
        pn1.f(e31Var, AppMonitorDelegate.DEFAULT_VALUE);
        return map instanceof w ? b(((w) map).A(), e31Var) : new x(map, e31Var);
    }
}
