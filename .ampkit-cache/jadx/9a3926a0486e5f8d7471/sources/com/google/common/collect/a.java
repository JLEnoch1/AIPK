package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
abstract class a extends t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5725b;

    protected a(int i6, int i7) {
        com.google.common.base.j.l(i7, i6);
        this.f5724a = i6;
        this.f5725b = i7;
    }

    protected abstract Object a(int i6);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f5725b < this.f5724a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f5725b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i6 = this.f5725b;
        this.f5725b = i6 + 1;
        return a(i6);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f5725b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i6 = this.f5725b - 1;
        this.f5725b = i6;
        return a(i6);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f5725b - 1;
    }
}
