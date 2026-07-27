package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class wj4<E> extends xj4<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<E> f27439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<E> f27440b;

    private class b implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator<E> f27441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<E> f27442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f27443c;

        private b() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (!this.f27443c) {
                if (this.f27441a == null) {
                    this.f27441a = wj4.this.f27439a.iterator();
                }
                if (this.f27441a.hasNext()) {
                    return true;
                }
                this.f27442b = wj4.this.f27440b.iterator();
                this.f27441a = null;
                this.f27443c = true;
            }
            return this.f27442b.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (!this.f27443c) {
                if (this.f27441a == null) {
                    this.f27441a = wj4.this.f27439a.iterator();
                }
                if (this.f27441a.hasNext()) {
                    return this.f27441a.next();
                }
                this.f27442b = wj4.this.f27440b.iterator();
                this.f27441a = null;
                this.f27443c = true;
            }
            return this.f27442b.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public wj4(Set<E> set, Set<E> set2) {
        this.f27439a = set;
        this.f27440b = set2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f27439a.contains(obj) || this.f27440b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new b();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f27439a.size() + this.f27440b.size();
    }
}
