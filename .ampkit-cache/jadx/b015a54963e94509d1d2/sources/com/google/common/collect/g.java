package com.google.common.collect;

import com.google.common.collect.c0;
import com.google.common.collect.n0;
import defpackage.nz2;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
abstract class g<E> extends d<E> implements m0<E> {
    final Comparator<? super E> comparator;

    @CheckForNull
    private transient m0<E> descendingMultiset;

    class a extends n<E> {
        a() {
        }

        @Override // com.google.common.collect.p, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return g.this.descendingIterator();
        }

        @Override // com.google.common.collect.n
        Iterator<c0.a<E>> j() {
            return g.this.descendingEntryIterator();
        }

        @Override // com.google.common.collect.n
        m0<E> k() {
            return g.this;
        }
    }

    g() {
        this(Ordering.natural());
    }

    public Comparator<? super E> comparator() {
        return this.comparator;
    }

    m0<E> createDescendingMultiset() {
        return new a();
    }

    abstract Iterator<c0.a<E>> descendingEntryIterator();

    Iterator<E> descendingIterator() {
        return Multisets.i(descendingMultiset());
    }

    public m0<E> descendingMultiset() {
        m0<E> m0Var = this.descendingMultiset;
        if (m0Var != null) {
            return m0Var;
        }
        m0<E> m0VarCreateDescendingMultiset = createDescendingMultiset();
        this.descendingMultiset = m0VarCreateDescendingMultiset;
        return m0VarCreateDescendingMultiset;
    }

    @CheckForNull
    public c0.a<E> firstEntry() {
        Iterator<c0.a<E>> itEntryIterator = entryIterator();
        if (itEntryIterator.hasNext()) {
            return itEntryIterator.next();
        }
        return null;
    }

    @CheckForNull
    public c0.a<E> lastEntry() {
        Iterator<c0.a<E>> itDescendingEntryIterator = descendingEntryIterator();
        if (itDescendingEntryIterator.hasNext()) {
            return itDescendingEntryIterator.next();
        }
        return null;
    }

    @CheckForNull
    public c0.a<E> pollFirstEntry() {
        Iterator<c0.a<E>> itEntryIterator = entryIterator();
        if (!itEntryIterator.hasNext()) {
            return null;
        }
        c0.a<E> next = itEntryIterator.next();
        c0.a<E> aVarG = Multisets.g(next.getElement(), next.getCount());
        itEntryIterator.remove();
        return aVarG;
    }

    @CheckForNull
    public c0.a<E> pollLastEntry() {
        Iterator<c0.a<E>> itDescendingEntryIterator = descendingEntryIterator();
        if (!itDescendingEntryIterator.hasNext()) {
            return null;
        }
        c0.a<E> next = itDescendingEntryIterator.next();
        c0.a<E> aVarG = Multisets.g(next.getElement(), next.getCount());
        itDescendingEntryIterator.remove();
        return aVarG;
    }

    public m0<E> subMultiset(E e, BoundType boundType, E e2, BoundType boundType2) {
        nz2.p(boundType);
        nz2.p(boundType2);
        return tailMultiset(e, boundType).headMultiset(e2, boundType2);
    }

    g(Comparator<? super E> comparator) {
        this.comparator = (Comparator) nz2.p(comparator);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.d
    public NavigableSet<E> createElementSet() {
        return new n0.b(this);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.c0
    public NavigableSet<E> elementSet() {
        return (NavigableSet) super.elementSet();
    }
}
