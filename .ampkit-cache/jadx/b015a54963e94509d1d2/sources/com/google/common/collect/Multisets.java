package com.google.common.collect;

import com.google.common.collect.Sets;
import com.google.common.collect.c0;
import com.google.common.primitives.Ints;
import defpackage.nz2;
import defpackage.sl2;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class Multisets {

    static class ImmutableEntry<E> extends b<E> implements Serializable {
        private static final long serialVersionUID = 0;
        private final int count;
        private final E element;

        ImmutableEntry(E e, int i) {
            this.element = e;
            this.count = i;
            k.b(i, "count");
        }

        @Override // com.google.common.collect.c0.a
        public final int getCount() {
            return this.count;
        }

        @Override // com.google.common.collect.c0.a
        public final E getElement() {
            return this.element;
        }

        @CheckForNull
        public ImmutableEntry<E> nextInBucket() {
            return null;
        }
    }

    static class UnmodifiableMultiset<E> extends t<E> implements Serializable {
        private static final long serialVersionUID = 0;
        final c0<? extends E> delegate;

        @CheckForNull
        transient Set<E> elementSet;

        @CheckForNull
        transient Set<c0.a<E>> entrySet;

        UnmodifiableMultiset(c0<? extends E> c0Var) {
            this.delegate = c0Var;
        }

        @Override // com.google.common.collect.p, java.util.Collection, java.util.Queue
        public boolean add(E e) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.p, java.util.Collection
        public boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.p, java.util.Collection, java.util.Set
        public void clear() {
            throw new UnsupportedOperationException();
        }

        Set<E> createElementSet() {
            return Collections.unmodifiableSet(this.delegate.elementSet());
        }

        @Override // com.google.common.collect.t, com.google.common.collect.c0
        public Set<E> elementSet() {
            Set<E> set = this.elementSet;
            if (set != null) {
                return set;
            }
            Set<E> setCreateElementSet = createElementSet();
            this.elementSet = setCreateElementSet;
            return setCreateElementSet;
        }

        @Override // com.google.common.collect.t, com.google.common.collect.c0
        public Set<c0.a<E>> entrySet() {
            Set<c0.a<E>> set = this.entrySet;
            if (set != null) {
                return set;
            }
            Set<c0.a<E>> setUnmodifiableSet = Collections.unmodifiableSet(this.delegate.entrySet());
            this.entrySet = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // com.google.common.collect.p, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return Iterators.C(this.delegate.iterator());
        }

        @Override // com.google.common.collect.p, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.p, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.p, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.t, com.google.common.collect.c0
        public int setCount(E e, int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.t, com.google.common.collect.c0
        public int add(E e, int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.t, com.google.common.collect.c0
        public int remove(@CheckForNull Object obj, int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.t, com.google.common.collect.c0
        public boolean setCount(E e, int i, int i2) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.t, com.google.common.collect.p, com.google.common.collect.u
        public c0<E> delegate() {
            return this.delegate;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    class a<E> extends q0<c0.a<E>, E> {
        a(Iterator it) {
            super(it);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.q0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public E a(c0.a<E> aVar) {
            return aVar.getElement();
        }
    }

    static abstract class b<E> implements c0.a<E> {
        b() {
        }

        public boolean equals(@CheckForNull Object obj) {
            if (!(obj instanceof c0.a)) {
                return false;
            }
            c0.a aVar = (c0.a) obj;
            return getCount() == aVar.getCount() && sl2.a(getElement(), aVar.getElement());
        }

        public int hashCode() {
            E element = getElement();
            return (element == null ? 0 : element.hashCode()) ^ getCount();
        }

        @Override // com.google.common.collect.c0.a
        public String toString() {
            String strValueOf = String.valueOf(getElement());
            int count = getCount();
            if (count == 1) {
                return strValueOf;
            }
            StringBuilder sb = new StringBuilder(strValueOf.length() + 14);
            sb.append(strValueOf);
            sb.append(" x ");
            sb.append(count);
            return sb.toString();
        }
    }

    static abstract class c<E> extends Sets.d<E> {
        c() {
        }

        abstract c0<E> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object obj) {
            return a().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return a().containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object obj) {
            return a().remove(obj, Integer.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().entrySet().size();
        }
    }

    static abstract class d<E> extends Sets.d<c0.a<E>> {
        d() {
        }

        abstract c0<E> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object obj) {
            if (!(obj instanceof c0.a)) {
                return false;
            }
            c0.a aVar = (c0.a) obj;
            return aVar.getCount() > 0 && a().count(aVar.getElement()) == aVar.getCount();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object obj) {
            if (obj instanceof c0.a) {
                c0.a aVar = (c0.a) obj;
                Object element = aVar.getElement();
                int count = aVar.getCount();
                if (count != 0) {
                    return a().setCount(element, count, 0);
                }
            }
            return false;
        }
    }

    static final class e<E> implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c0<E> f11327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator<c0.a<E>> f11328b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @CheckForNull
        private c0.a<E> f11329c;
        private int d;
        private int e;
        private boolean f;

        e(c0<E> c0Var, Iterator<c0.a<E>> it) {
            this.f11327a = c0Var;
            this.f11328b = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.d > 0 || this.f11328b.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            if (this.d == 0) {
                c0.a<E> next = this.f11328b.next();
                this.f11329c = next;
                int count = next.getCount();
                this.d = count;
                this.e = count;
            }
            this.d--;
            this.f = true;
            c0.a<E> aVar = this.f11329c;
            Objects.requireNonNull(aVar);
            return aVar.getElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            k.e(this.f);
            if (this.e == 1) {
                this.f11328b.remove();
            } else {
                c0<E> c0Var = this.f11327a;
                c0.a<E> aVar = this.f11329c;
                Objects.requireNonNull(aVar);
                c0Var.remove(aVar.getElement());
            }
            this.e--;
            this.f = false;
        }
    }

    private static <E> boolean a(c0<E> c0Var, AbstractMapBasedMultiset<? extends E> abstractMapBasedMultiset) {
        if (abstractMapBasedMultiset.isEmpty()) {
            return false;
        }
        abstractMapBasedMultiset.addTo(c0Var);
        return true;
    }

    private static <E> boolean b(c0<E> c0Var, c0<? extends E> c0Var2) {
        if (c0Var2 instanceof AbstractMapBasedMultiset) {
            return a(c0Var, (AbstractMapBasedMultiset) c0Var2);
        }
        if (c0Var2.isEmpty()) {
            return false;
        }
        for (c0.a<? extends E> aVar : c0Var2.entrySet()) {
            c0Var.add(aVar.getElement(), aVar.getCount());
        }
        return true;
    }

    static <E> boolean c(c0<E> c0Var, Collection<? extends E> collection) {
        nz2.p(c0Var);
        nz2.p(collection);
        if (collection instanceof c0) {
            return b(c0Var, d(collection));
        }
        if (collection.isEmpty()) {
            return false;
        }
        return Iterators.a(c0Var, collection.iterator());
    }

    static <T> c0<T> d(Iterable<T> iterable) {
        return (c0) iterable;
    }

    static <E> Iterator<E> e(Iterator<c0.a<E>> it) {
        return new a(it);
    }

    static boolean f(c0<?> c0Var, @CheckForNull Object obj) {
        if (obj == c0Var) {
            return true;
        }
        if (obj instanceof c0) {
            c0 c0Var2 = (c0) obj;
            if (c0Var.size() == c0Var2.size() && c0Var.entrySet().size() == c0Var2.entrySet().size()) {
                for (c0.a aVar : c0Var2.entrySet()) {
                    if (c0Var.count(aVar.getElement()) != aVar.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static <E> c0.a<E> g(E e2, int i) {
        return new ImmutableEntry(e2, i);
    }

    static int h(Iterable<?> iterable) {
        if (iterable instanceof c0) {
            return ((c0) iterable).elementSet().size();
        }
        return 11;
    }

    static <E> Iterator<E> i(c0<E> c0Var) {
        return new e(c0Var, c0Var.entrySet().iterator());
    }

    static int j(c0<?> c0Var) {
        Iterator<c0.a<?>> it = c0Var.entrySet().iterator();
        long count = 0;
        while (it.hasNext()) {
            count += (long) it.next().getCount();
        }
        return Ints.m(count);
    }

    static boolean k(c0<?> c0Var, Collection<?> collection) {
        if (collection instanceof c0) {
            collection = ((c0) collection).elementSet();
        }
        return c0Var.elementSet().removeAll(collection);
    }

    static boolean l(c0<?> c0Var, Collection<?> collection) {
        nz2.p(collection);
        if (collection instanceof c0) {
            collection = ((c0) collection).elementSet();
        }
        return c0Var.elementSet().retainAll(collection);
    }

    static <E> int m(c0<E> c0Var, E e2, int i) {
        k.b(i, "count");
        int iCount = c0Var.count(e2);
        int i2 = i - iCount;
        if (i2 > 0) {
            c0Var.add(e2, i2);
        } else if (i2 < 0) {
            c0Var.remove(e2, -i2);
        }
        return iCount;
    }

    static <E> boolean n(c0<E> c0Var, E e2, int i, int i2) {
        k.b(i, "oldCount");
        k.b(i2, "newCount");
        if (c0Var.count(e2) != i) {
            return false;
        }
        c0Var.setCount(e2, i2);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> c0<E> o(c0<? extends E> c0Var) {
        return ((c0Var instanceof UnmodifiableMultiset) || (c0Var instanceof ImmutableMultiset)) ? c0Var : new UnmodifiableMultiset((c0) nz2.p(c0Var));
    }

    public static <E> m0<E> p(m0<E> m0Var) {
        return new UnmodifiableSortedMultiset((m0) nz2.p(m0Var));
    }
}
