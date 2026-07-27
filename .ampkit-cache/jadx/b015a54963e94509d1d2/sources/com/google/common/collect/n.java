package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.c0;
import com.google.common.collect.n0;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
abstract class n<E> extends t<E> implements m0<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @CheckForNull
    private transient Comparator<? super E> f11431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @CheckForNull
    private transient NavigableSet<E> f11432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @CheckForNull
    private transient Set<c0.a<E>> f11433c;

    class a extends Multisets.d<E> {
        a() {
        }

        @Override // com.google.common.collect.Multisets.d
        c0<E> a() {
            return n.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<c0.a<E>> iterator() {
            return n.this.j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return n.this.k().entrySet().size();
        }
    }

    n() {
    }

    @Override // com.google.common.collect.m0, com.google.common.collect.k0
    public Comparator<? super E> comparator() {
        Comparator<? super E> comparator = this.f11431a;
        if (comparator != null) {
            return comparator;
        }
        Ordering orderingReverse = Ordering.from(k().comparator()).reverse();
        this.f11431a = orderingReverse;
        return orderingReverse;
    }

    @Override // com.google.common.collect.m0
    public m0<E> descendingMultiset() {
        return k();
    }

    @Override // com.google.common.collect.t, com.google.common.collect.c0
    public Set<c0.a<E>> entrySet() {
        Set<c0.a<E>> set = this.f11433c;
        if (set != null) {
            return set;
        }
        Set<c0.a<E>> setI = i();
        this.f11433c = setI;
        return setI;
    }

    @Override // com.google.common.collect.m0
    @CheckForNull
    public c0.a<E> firstEntry() {
        return k().lastEntry();
    }

    @Override // com.google.common.collect.m0
    public m0<E> headMultiset(E e, BoundType boundType) {
        return k().tailMultiset(e, boundType).descendingMultiset();
    }

    Set<c0.a<E>> i() {
        return new a();
    }

    abstract Iterator<c0.a<E>> j();

    abstract m0<E> k();

    @Override // com.google.common.collect.m0
    @CheckForNull
    public c0.a<E> lastEntry() {
        return k().firstEntry();
    }

    @Override // com.google.common.collect.m0
    @CheckForNull
    public c0.a<E> pollFirstEntry() {
        return k().pollLastEntry();
    }

    @Override // com.google.common.collect.m0
    @CheckForNull
    public c0.a<E> pollLastEntry() {
        return k().pollFirstEntry();
    }

    @Override // com.google.common.collect.m0
    public m0<E> subMultiset(E e, BoundType boundType, E e2, BoundType boundType2) {
        return k().subMultiset(e2, boundType2, e, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.m0
    public m0<E> tailMultiset(E e, BoundType boundType) {
        return k().headMultiset(e, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.p, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return standardToArray();
    }

    @Override // com.google.common.collect.u
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.t, com.google.common.collect.c0
    public NavigableSet<E> elementSet() {
        NavigableSet<E> navigableSet = this.f11432b;
        if (navigableSet != null) {
            return navigableSet;
        }
        n0.b bVar = new n0.b(this);
        this.f11432b = bVar;
        return bVar;
    }

    @Override // com.google.common.collect.p, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) standardToArray(tArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.t, com.google.common.collect.p, com.google.common.collect.u
    public c0<E> delegate() {
        return k();
    }
}
