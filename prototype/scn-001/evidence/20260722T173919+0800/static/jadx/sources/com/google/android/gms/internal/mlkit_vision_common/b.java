package com.google.android.gms.internal.mlkit_vision_common;

import defpackage.jq5;
import defpackage.p16;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
abstract class b extends jq5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10943b;

    protected b(int i, int i2) {
        p16.b(i2, i, "index");
        this.f10942a = i;
        this.f10943b = i2;
    }

    protected abstract Object a(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f10943b < this.f10942a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f10943b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f10943b;
        this.f10943b = i + 1;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f10943b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f10943b - 1;
        this.f10943b = i;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f10943b - 1;
    }
}
