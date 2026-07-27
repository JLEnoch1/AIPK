package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.r06;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class u1 extends v implements RandomAccess {
    private static final u1 d = new u1(new Object[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f10857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10858c;

    private u1(Object[] objArr, int i, boolean z) {
        super(z);
        this.f10857b = objArr;
        this.f10858c = i;
    }

    public static u1 c() {
        return d;
    }

    private final String e(int i) {
        return "Index:" + i + ", Size:" + this.f10858c;
    }

    private final void f(int i) {
        if (i < 0 || i >= this.f10858c) {
            throw new IndexOutOfBoundsException(e(i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        a();
        if (i < 0 || i > (i2 = this.f10858c)) {
            throw new IndexOutOfBoundsException(e(i));
        }
        int i3 = i + 1;
        Object[] objArr = this.f10857b;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i3, i2 - i);
        } else {
            Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.f10857b, i, objArr2, i3, this.f10858c - i);
            this.f10857b = objArr2;
        }
        this.f10857b[i] = obj;
        this.f10858c++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.r06
    public final /* bridge */ /* synthetic */ r06 d(int i) {
        if (i >= this.f10858c) {
            return new u1(Arrays.copyOf(this.f10857b, i), this.f10858c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        f(i);
        return this.f10857b[i];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        a();
        f(i);
        Object[] objArr = this.f10857b;
        Object obj = objArr[i];
        if (i < this.f10858c - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (r2 - i) - 1);
        }
        this.f10858c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        a();
        f(i);
        Object[] objArr = this.f10857b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10858c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i = this.f10858c;
        Object[] objArr = this.f10857b;
        if (i == objArr.length) {
            this.f10857b = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f10857b;
        int i2 = this.f10858c;
        this.f10858c = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
