package defpackage;

import com.google.common.collect.u;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d21<K, V> extends u implements Map.Entry<K, V> {
    protected d21() {
    }

    public boolean equals(@CheckForNull Object obj) {
        return i().equals(obj);
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return i().getKey();
    }

    public V getValue() {
        return i().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return i().hashCode();
    }

    protected abstract Map.Entry<K, V> i();

    public V setValue(V v) {
        return i().setValue(v);
    }

    protected boolean standardEquals(@CheckForNull Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return sl2.a(getKey(), entry.getKey()) && sl2.a(getValue(), entry.getValue());
    }
}
