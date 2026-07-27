package com.google.common.collect;

import com.google.common.collect.c0;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.sl2;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t<E> extends p<E> implements c0<E> {
    protected t() {
    }

    @CanIgnoreReturnValue
    public int add(E e, int i) {
        return delegate().add(e, i);
    }

    @Override // com.google.common.collect.c0
    public int count(@CheckForNull Object obj) {
        return delegate().count(obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.p, com.google.common.collect.u
    public abstract c0<E> delegate();

    public Set<E> elementSet() {
        return delegate().elementSet();
    }

    public Set<c0.a<E>> entrySet() {
        return delegate().entrySet();
    }

    @Override // java.util.Collection, com.google.common.collect.c0
    public boolean equals(@CheckForNull Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, com.google.common.collect.c0
    public int hashCode() {
        return delegate().hashCode();
    }

    @CanIgnoreReturnValue
    public int remove(@CheckForNull Object obj, int i) {
        return delegate().remove(obj, i);
    }

    @CanIgnoreReturnValue
    public int setCount(E e, int i) {
        return delegate().setCount(e, i);
    }

    protected boolean standardAdd(E e) {
        add(e, 1);
        return true;
    }

    @Override // com.google.common.collect.p
    protected boolean standardAddAll(Collection<? extends E> collection) {
        return Multisets.c(this, collection);
    }

    @Override // com.google.common.collect.p
    protected void standardClear() {
        Iterators.e(entrySet().iterator());
    }

    @Override // com.google.common.collect.p
    protected boolean standardContains(@CheckForNull Object obj) {
        return count(obj) > 0;
    }

    protected int standardCount(@CheckForNull Object obj) {
        for (c0.a<E> aVar : entrySet()) {
            if (sl2.a(aVar.getElement(), obj)) {
                return aVar.getCount();
            }
        }
        return 0;
    }

    protected boolean standardEquals(@CheckForNull Object obj) {
        return Multisets.f(this, obj);
    }

    protected int standardHashCode() {
        return entrySet().hashCode();
    }

    protected Iterator<E> standardIterator() {
        return Multisets.i(this);
    }

    @Override // com.google.common.collect.p
    protected boolean standardRemove(@CheckForNull Object obj) {
        return remove(obj, 1) > 0;
    }

    @Override // com.google.common.collect.p
    protected boolean standardRemoveAll(Collection<?> collection) {
        return Multisets.k(this, collection);
    }

    @Override // com.google.common.collect.p
    protected boolean standardRetainAll(Collection<?> collection) {
        return Multisets.l(this, collection);
    }

    protected int standardSetCount(E e, int i) {
        return Multisets.m(this, e, i);
    }

    protected int standardSize() {
        return Multisets.j(this);
    }

    @Override // com.google.common.collect.p
    protected String standardToString() {
        return entrySet().toString();
    }

    @CanIgnoreReturnValue
    public boolean setCount(E e, int i, int i2) {
        return delegate().setCount(e, i, i2);
    }

    protected boolean standardSetCount(E e, int i, int i2) {
        return Multisets.n(this, e, i, i2);
    }
}
