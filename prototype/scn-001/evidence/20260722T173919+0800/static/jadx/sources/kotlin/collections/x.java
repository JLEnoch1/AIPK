package kotlin.collections;

import defpackage.e31;
import defpackage.pn1;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
final class x<K, V> implements w<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<K, V> f23457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e31<K, V> f23458b;

    /* JADX WARN: Multi-variable type inference failed */
    public x(Map<K, ? extends V> map, e31<? super K, ? extends V> e31Var) {
        pn1.f(map, "map");
        pn1.f(e31Var, "default");
        this.f23457a = map;
        this.f23458b = e31Var;
    }

    @Override // kotlin.collections.w
    public Map<K, V> A() {
        return this.f23457a;
    }

    @Override // kotlin.collections.w
    public V I(K k) {
        Map<K, V> mapA = A();
        V v = mapA.get(k);
        return (v != null || mapA.containsKey(k)) ? v : this.f23458b.invoke(k);
    }

    public Set<Map.Entry<K, V>> a() {
        return A().entrySet();
    }

    public Set<K> b() {
        return A().keySet();
    }

    public int c() {
        return A().size();
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return A().containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return A().containsValue(obj);
    }

    public Collection<V> d() {
        return A().values();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return a();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return A().equals(obj);
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return A().get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return A().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return A().isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return b();
    }

    @Override // java.util.Map
    public V put(K k, V v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return c();
    }

    public String toString() {
        return A().toString();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return d();
    }
}
