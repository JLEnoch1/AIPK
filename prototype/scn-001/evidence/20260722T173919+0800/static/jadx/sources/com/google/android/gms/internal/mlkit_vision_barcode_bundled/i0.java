package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.r06;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class i0 extends v implements RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f10809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10810c;

    static {
        new i0(new double[0], 0, false);
    }

    i0() {
        this(new double[10], 0, true);
    }

    private final String f(int i) {
        return "Index:" + i + ", Size:" + this.f10810c;
    }

    private final void i(int i) {
        if (i < 0 || i >= this.f10810c) {
            throw new IndexOutOfBoundsException(f(i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        if (i < 0 || i > (i2 = this.f10810c)) {
            throw new IndexOutOfBoundsException(f(i));
        }
        int i3 = i + 1;
        double[] dArr = this.f10809b;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i3, i2 - i);
        } else {
            double[] dArr2 = new double[((i2 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.f10809b, i, dArr2, i3, this.f10810c - i);
            this.f10809b = dArr2;
        }
        this.f10809b[i] = dDoubleValue;
        this.f10810c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = z0.f10889b;
        collection.getClass();
        if (!(collection instanceof i0)) {
            return super.addAll(collection);
        }
        i0 i0Var = (i0) collection;
        int i = i0Var.f10810c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f10810c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.f10809b;
        if (i3 > dArr.length) {
            this.f10809b = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(i0Var.f10809b, 0, this.f10809b, this.f10810c, i0Var.f10810c);
        this.f10810c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final double c(int i) {
        i(i);
        return this.f10809b[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.r06
    public final /* bridge */ /* synthetic */ r06 d(int i) {
        if (i >= this.f10810c) {
            return new i0(Arrays.copyOf(this.f10809b, i), this.f10810c, true);
        }
        throw new IllegalArgumentException();
    }

    public final void e(double d) {
        a();
        int i = this.f10810c;
        double[] dArr = this.f10809b;
        if (i == dArr.length) {
            double[] dArr2 = new double[((i * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.f10809b = dArr2;
        }
        double[] dArr3 = this.f10809b;
        int i2 = this.f10810c;
        this.f10810c = i2 + 1;
        dArr3[i2] = d;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return super.equals(obj);
        }
        i0 i0Var = (i0) obj;
        if (this.f10810c != i0Var.f10810c) {
            return false;
        }
        double[] dArr = i0Var.f10809b;
        for (int i = 0; i < this.f10810c; i++) {
            if (Double.doubleToLongBits(this.f10809b[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        i(i);
        return Double.valueOf(this.f10809b[i]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f10810c; i2++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f10809b[i2]);
            byte[] bArr = z0.f10889b;
            i = (i * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i = this.f10810c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f10809b[i2] == dDoubleValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        a();
        i(i);
        double[] dArr = this.f10809b;
        double d = dArr[i];
        if (i < this.f10810c - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (r3 - i) - 1);
        }
        this.f10810c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f10809b;
        System.arraycopy(dArr, i2, dArr, i, this.f10810c - i2);
        this.f10810c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        i(i);
        double[] dArr = this.f10809b;
        double d = dArr[i];
        dArr[i] = dDoubleValue;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10810c;
    }

    private i0(double[] dArr, int i, boolean z) {
        super(z);
        this.f10809b = dArr;
        this.f10810c = i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        e(((Double) obj).doubleValue());
        return true;
    }
}
