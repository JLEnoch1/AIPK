package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.c0;
import java.util.Comparator;
import java.util.NavigableSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
final class UnmodifiableSortedMultiset<E> extends Multisets.UnmodifiableMultiset<E> implements m0<E> {
    private static final long serialVersionUID = 0;

    @CheckForNull
    private transient UnmodifiableSortedMultiset<E> descendingMultiset;

    UnmodifiableSortedMultiset(m0<E> m0Var) {
        super(m0Var);
    }

    @Override // com.google.common.collect.m0, com.google.common.collect.k0
    public Comparator<? super E> comparator() {
        return delegate().comparator();
    }

    @Override // com.google.common.collect.m0
    public m0<E> descendingMultiset() {
        UnmodifiableSortedMultiset<E> unmodifiableSortedMultiset = this.descendingMultiset;
        if (unmodifiableSortedMultiset != null) {
            return unmodifiableSortedMultiset;
        }
        UnmodifiableSortedMultiset<E> unmodifiableSortedMultiset2 = new UnmodifiableSortedMultiset<>(delegate().descendingMultiset());
        unmodifiableSortedMultiset2.descendingMultiset = this;
        this.descendingMultiset = unmodifiableSortedMultiset2;
        return unmodifiableSortedMultiset2;
    }

    @Override // com.google.common.collect.m0
    @CheckForNull
    public c0.a<E> firstEntry() {
        return delegate().firstEntry();
    }

    @Override // com.google.common.collect.m0
    public m0<E> headMultiset(E e, BoundType boundType) {
        return Multisets.p(delegate().headMultiset(e, boundType));
    }

    @Override // com.google.common.collect.m0
    @CheckForNull
    public c0.a<E> lastEntry() {
        return delegate().lastEntry();
    }

    @Override // com.google.common.collect.m0
    @CheckForNull
    public c0.a<E> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.m0
    @CheckForNull
    public c0.a<E> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.m0
    public m0<E> subMultiset(E e, BoundType boundType, E e2, BoundType boundType2) {
        return Multisets.p(delegate().subMultiset(e, boundType, e2, boundType2));
    }

    @Override // com.google.common.collect.m0
    public m0<E> tailMultiset(E e, BoundType boundType) {
        return Multisets.p(delegate().tailMultiset(e, boundType));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset
    public NavigableSet<E> createElementSet() {
        return Sets.l(delegate().elementSet());
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.t, com.google.common.collect.c0
    public NavigableSet<E> elementSet() {
        return (NavigableSet) super.elementSet();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.t, com.google.common.collect.p, com.google.common.collect.u
    public m0<E> delegate() {
        return (m0) super.delegate();
    }
}
