package com.google.android.gms.internal.common;

import defpackage.cq6;
import defpackage.xr5;
import java.util.NoSuchElementException;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: loaded from: classes3.dex */
@NullMarked
abstract class f extends xr5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10621b;

    protected f(int i, int i2) {
        cq6.b(i2, i, "index");
        this.f10620a = i;
        this.f10621b = i2;
    }

    protected abstract Object a(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f10621b < this.f10620a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f10621b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f10621b;
        this.f10621b = i + 1;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f10621b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f10621b - 1;
        this.f10621b = i;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f10621b - 1;
    }
}
