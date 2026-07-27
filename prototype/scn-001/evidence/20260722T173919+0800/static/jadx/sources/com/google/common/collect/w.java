package com.google.common.collect;

import defpackage.nz2;
import java.util.Collection;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w<E> extends p<E> implements Set<E> {
    protected w() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.p, com.google.common.collect.u
    public abstract Set<E> delegate();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return delegate().hashCode();
    }

    protected boolean standardEquals(@CheckForNull Object obj) {
        return Sets.a(this, obj);
    }

    protected int standardHashCode() {
        return Sets.d(this);
    }

    @Override // com.google.common.collect.p
    protected boolean standardRemoveAll(Collection<?> collection) {
        return Sets.j(this, (Collection) nz2.p(collection));
    }
}
