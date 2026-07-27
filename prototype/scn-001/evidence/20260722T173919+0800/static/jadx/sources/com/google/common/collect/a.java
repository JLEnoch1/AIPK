package com.google.common.collect;

import defpackage.nz2;
import defpackage.t34;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
abstract class a<E> extends t34<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11407b;

    protected a(int i) {
        this(i, 0);
    }

    protected abstract E a(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f11407b < this.f11406a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f11407b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f11407b;
        this.f11407b = i + 1;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f11407b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f11407b - 1;
        this.f11407b = i;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f11407b - 1;
    }

    protected a(int i, int i2) {
        nz2.s(i2, i);
        this.f11406a = i;
        this.f11407b = i2;
    }
}
