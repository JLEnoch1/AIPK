package com.google.android.gms.internal.mlkit_common;

import defpackage.tr6;
import defpackage.vs5;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
abstract class g extends vs5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10655b;

    protected g(int i, int i2) {
        tr6.b(i2, i, "index");
        this.f10654a = i;
        this.f10655b = i2;
    }

    protected abstract Object a(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f10655b < this.f10654a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f10655b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f10655b;
        this.f10655b = i + 1;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f10655b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f10655b - 1;
        this.f10655b = i;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f10655b - 1;
    }
}
