package j$.util.concurrent;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class k implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f11291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f11292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ConcurrentHashMap f11293c;

    k(Object obj, Object obj2, ConcurrentHashMap concurrentHashMap) {
        this.f11291a = obj;
        this.f11292b = obj2;
        this.f11293c = concurrentHashMap;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry;
        Object key;
        Object value;
        Object obj2;
        Object obj3;
        return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (value = entry.getValue()) != null && (key == (obj2 = this.f11291a) || key.equals(obj2)) && (value == (obj3 = this.f11292b) || value.equals(obj3));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f11291a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f11292b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f11291a.hashCode() ^ this.f11292b.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        obj.getClass();
        Object obj2 = this.f11292b;
        this.f11292b = obj;
        this.f11293c.put(this.f11291a, obj);
        return obj2;
    }

    public final String toString() {
        return this.f11291a + "=" + this.f11292b;
    }
}
