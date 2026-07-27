package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: loaded from: classes5.dex */
public final class a12<K, V> extends y<Map.Entry<K, V>, K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MapBuilder<K, V> f1150a;

    public a12(MapBuilder<K, V> mapBuilder) {
        pn1.f(mapBuilder, "backing");
        this.f1150a = mapBuilder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
        pn1.f(collection, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.y
    public boolean c(Map.Entry<? extends K, ? extends V> entry) {
        pn1.f(entry, "element");
        return this.f1150a.containsEntry$kotlin_stdlib(entry);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f1150a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<? extends Object> collection) {
        pn1.f(collection, "elements");
        return this.f1150a.containsAllEntries$kotlin_stdlib(collection);
    }

    @Override // defpackage.y
    public boolean e(Map.Entry entry) {
        pn1.f(entry, "element");
        return this.f1150a.removeEntry$kotlin_stdlib(entry);
    }

    @Override // kotlin.collections.d, java.util.AbstractCollection, java.util.Collection, java.util.Set
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean add(Map.Entry<K, V> entry) {
        pn1.f(entry, "element");
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.collections.d
    public int getSize() {
        return this.f1150a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f1150a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<Map.Entry<K, V>> iterator() {
        return this.f1150a.entriesIterator$kotlin_stdlib();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection<? extends Object> collection) {
        pn1.f(collection, "elements");
        this.f1150a.checkIsMutable$kotlin_stdlib();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection<? extends Object> collection) {
        pn1.f(collection, "elements");
        this.f1150a.checkIsMutable$kotlin_stdlib();
        return super.retainAll(collection);
    }
}
