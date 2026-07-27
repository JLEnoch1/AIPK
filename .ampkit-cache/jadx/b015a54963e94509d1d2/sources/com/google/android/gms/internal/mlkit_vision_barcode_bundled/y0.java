package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.n06;
import defpackage.r06;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class y0 extends v implements RandomAccess, n06 {
    private static final y0 d = new y0(new int[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f10883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10884c;

    y0() {
        this(new int[10], 0, true);
    }

    public static y0 e() {
        return d;
    }

    private final String i(int i) {
        return "Index:" + i + ", Size:" + this.f10884c;
    }

    private final void j(int i) {
        if (i < 0 || i >= this.f10884c) {
            throw new IndexOutOfBoundsException(i(i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        a();
        if (i < 0 || i > (i2 = this.f10884c)) {
            throw new IndexOutOfBoundsException(i(i));
        }
        int i3 = i + 1;
        int[] iArr = this.f10883b;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i3, i2 - i);
        } else {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.f10883b, i, iArr2, i3, this.f10884c - i);
            this.f10883b = iArr2;
        }
        this.f10883b[i] = iIntValue;
        this.f10884c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = z0.f10889b;
        collection.getClass();
        if (!(collection instanceof y0)) {
            return super.addAll(collection);
        }
        y0 y0Var = (y0) collection;
        int i = y0Var.f10884c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f10884c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.f10883b;
        if (i3 > iArr.length) {
            this.f10883b = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(y0Var.f10883b, 0, this.f10883b, this.f10884c, y0Var.f10884c);
        this.f10884c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final int c(int i) {
        j(i);
        return this.f10883b[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.r06
    public final /* bridge */ /* synthetic */ r06 d(int i) {
        if (i >= this.f10884c) {
            return new y0(Arrays.copyOf(this.f10883b, i), this.f10884c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return super.equals(obj);
        }
        y0 y0Var = (y0) obj;
        if (this.f10884c != y0Var.f10884c) {
            return false;
        }
        int[] iArr = y0Var.f10883b;
        for (int i = 0; i < this.f10884c; i++) {
            if (this.f10883b[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i) {
        a();
        int i2 = this.f10884c;
        int[] iArr = this.f10883b;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f10883b = iArr2;
        }
        int[] iArr3 = this.f10883b;
        int i3 = this.f10884c;
        this.f10884c = i3 + 1;
        iArr3[i3] = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        j(i);
        return Integer.valueOf(this.f10883b[i]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f10884c; i2++) {
            i = (i * 31) + this.f10883b[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.f10884c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f10883b[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        a();
        j(i);
        int[] iArr = this.f10883b;
        int i2 = iArr[i];
        if (i < this.f10884c - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (r2 - i) - 1);
        }
        this.f10884c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f10883b;
        System.arraycopy(iArr, i2, iArr, i, this.f10884c - i2);
        this.f10884c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        j(i);
        int[] iArr = this.f10883b;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10884c;
    }

    private y0(int[] iArr, int i, boolean z) {
        super(z);
        this.f10883b = iArr;
        this.f10884c = i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        f(((Integer) obj).intValue());
        return true;
    }
}
