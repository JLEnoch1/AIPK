package com.google.android.gms.internal.mlkit_vision_barcode;

import defpackage.et5;
import defpackage.iz5;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
abstract class a extends iz5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10657b;

    protected a(int i, int i2) {
        et5.b(i2, i, "index");
        this.f10656a = i;
        this.f10657b = i2;
    }

    protected abstract Object a(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f10657b < this.f10656a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f10657b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f10657b;
        this.f10657b = i + 1;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f10657b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f10657b - 1;
        this.f10657b = i;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f10657b - 1;
    }
}
