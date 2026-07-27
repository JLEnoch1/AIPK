package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.m06;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class p0 extends v implements RandomAccess, m06 {
    private static final p0 d = new p0(new float[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f10835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10836c;

    p0() {
        this(new float[10], 0, true);
    }

    public static p0 e() {
        return d;
    }

    private final String f(int i) {
        return "Index:" + i + ", Size:" + this.f10836c;
    }

    private final void i(int i) {
        if (i < 0 || i >= this.f10836c) {
            throw new IndexOutOfBoundsException(f(i));
        }
    }

    @Override // defpackage.r06
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final m06 d(int i) {
        if (i >= this.f10836c) {
            return new p0(Arrays.copyOf(this.f10835b, i), this.f10836c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.m06
    public final void E(float f) {
        a();
        int i = this.f10836c;
        float[] fArr = this.f10835b;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.f10835b = fArr2;
        }
        float[] fArr3 = this.f10835b;
        int i2 = this.f10836c;
        this.f10836c = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        float fFloatValue = ((Float) obj).floatValue();
        a();
        if (i < 0 || i > (i2 = this.f10836c)) {
            throw new IndexOutOfBoundsException(f(i));
        }
        int i3 = i + 1;
        float[] fArr = this.f10835b;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i3, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.f10835b, i, fArr2, i3, this.f10836c - i);
            this.f10835b = fArr2;
        }
        this.f10835b[i] = fFloatValue;
        this.f10836c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = z0.f10889b;
        collection.getClass();
        if (!(collection instanceof p0)) {
            return super.addAll(collection);
        }
        p0 p0Var = (p0) collection;
        int i = p0Var.f10836c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f10836c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.f10835b;
        if (i3 > fArr.length) {
            this.f10835b = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(p0Var.f10835b, 0, this.f10835b, this.f10836c, p0Var.f10836c);
        this.f10836c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final float c(int i) {
        i(i);
        return this.f10835b[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return super.equals(obj);
        }
        p0 p0Var = (p0) obj;
        if (this.f10836c != p0Var.f10836c) {
            return false;
        }
        float[] fArr = p0Var.f10835b;
        for (int i = 0; i < this.f10836c; i++) {
            if (Float.floatToIntBits(this.f10835b[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        i(i);
        return Float.valueOf(this.f10835b[i]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.f10836c; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f10835b[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i = this.f10836c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f10835b[i2] == fFloatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        a();
        i(i);
        float[] fArr = this.f10835b;
        float f = fArr[i];
        if (i < this.f10836c - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (r2 - i) - 1);
        }
        this.f10836c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f10835b;
        System.arraycopy(fArr, i2, fArr, i, this.f10836c - i2);
        this.f10836c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        a();
        i(i);
        float[] fArr = this.f10835b;
        float f = fArr[i];
        fArr[i] = fFloatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10836c;
    }

    private p0(float[] fArr, int i, boolean z) {
        super(z);
        this.f10835b = fArr;
        this.f10836c = i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        E(((Float) obj).floatValue());
        return true;
    }
}
