package xyz.adscope.common.network.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class ListMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<K, List<V>> f28200a;

    public ListMap(Map<K, List<V>> map) {
        this.f28200a = map;
    }

    public void add(K k, V v) {
        try {
            if (!this.f28200a.containsKey(k)) {
                this.f28200a.put(k, new ArrayList());
            }
            List<V> list = this.f28200a.get(k);
            if (list != null) {
                list.add(v);
            }
        } catch (Throwable unused) {
        }
    }

    public void clear() {
        this.f28200a.clear();
    }

    public boolean containsKey(K k) {
        return this.f28200a.containsKey(k);
    }

    public Set<Map.Entry<K, List<V>>> entrySet() {
        return this.f28200a.entrySet();
    }

    public List<V> get(K k) {
        return this.f28200a.get(k);
    }

    public V getFirst(K k) {
        List<V> list = this.f28200a.get(k);
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    public boolean isEmpty() {
        return this.f28200a.isEmpty();
    }

    public Set<K> keySet() {
        return this.f28200a.keySet();
    }

    public List<V> remove(K k) {
        return this.f28200a.remove(k);
    }

    public void set(K k, V v) {
        this.f28200a.remove(k);
        add(k, v);
    }

    public int size() {
        return this.f28200a.size();
    }

    public Map<K, List<V>> toMap() {
        return this.f28200a;
    }

    public void set(K k, List<V> list) {
        this.f28200a.put(k, list);
    }

    public void add(K k, List<V> list) {
        Iterator<V> it = list.iterator();
        while (it.hasNext()) {
            add(k, it.next());
        }
    }
}
