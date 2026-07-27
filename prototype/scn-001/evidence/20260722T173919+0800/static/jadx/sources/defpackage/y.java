package defpackage;

import java.util.Map;
import java.util.Map.Entry;
import kotlin.collections.d;

/* JADX INFO: loaded from: classes5.dex */
public abstract class y<E extends Map.Entry<? extends K, ? extends V>, K, V> extends d<E> {
    public final boolean a(E e) {
        pn1.f(e, "element");
        return c(e);
    }

    public abstract boolean c(Map.Entry<? extends K, ? extends V> entry);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return a((Map.Entry) obj);
        }
        return false;
    }

    public abstract /* bridge */ boolean e(Map.Entry<?, ?> entry);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return e((Map.Entry) obj);
        }
        return false;
    }
}
