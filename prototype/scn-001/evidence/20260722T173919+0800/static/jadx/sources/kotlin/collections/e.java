package kotlin.collections;

import defpackage.bf;
import defpackage.ly;
import defpackage.os1;
import defpackage.pn1;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
final class e<T> implements Collection<T>, os1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T[] f23448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23449b;

    public e(T[] tArr, boolean z) {
        pn1.f(tArr, "values");
        this.f23448a = tArr;
        this.f23449b = z;
    }

    public int a() {
        return this.f23448a.length;
    }

    @Override // java.util.Collection
    public boolean add(T t) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return k.p(this.f23448a, obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        pn1.f(collection, "elements");
        Collection<? extends Object> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f23448a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return bf.a(this.f23448a);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return a();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return n.b(this.f23448a, this.f23449b);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        pn1.f(tArr, "array");
        return (T[]) ly.b(this, tArr);
    }
}
