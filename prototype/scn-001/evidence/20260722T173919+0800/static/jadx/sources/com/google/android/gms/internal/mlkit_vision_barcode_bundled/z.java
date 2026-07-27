package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.r06;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class z extends v implements RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f10886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10887c;

    static {
        new z(new boolean[0], 0, false);
    }

    z() {
        this(new boolean[10], 0, true);
    }

    private final String f(int i) {
        return "Index:" + i + ", Size:" + this.f10887c;
    }

    private final void i(int i) {
        if (i < 0 || i >= this.f10887c) {
            throw new IndexOutOfBoundsException(f(i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        if (i < 0 || i > (i2 = this.f10887c)) {
            throw new IndexOutOfBoundsException(f(i));
        }
        int i3 = i + 1;
        boolean[] zArr = this.f10886b;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i3, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[((i2 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.f10886b, i, zArr2, i3, this.f10887c - i);
            this.f10886b = zArr2;
        }
        this.f10886b[i] = zBooleanValue;
        this.f10887c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = z0.f10889b;
        collection.getClass();
        if (!(collection instanceof z)) {
            return super.addAll(collection);
        }
        z zVar = (z) collection;
        int i = zVar.f10887c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f10887c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.f10886b;
        if (i3 > zArr.length) {
            this.f10886b = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(zVar.f10886b, 0, this.f10886b, this.f10887c, zVar.f10887c);
        this.f10887c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(boolean z) {
        a();
        int i = this.f10887c;
        boolean[] zArr = this.f10886b;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[((i * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.f10886b = zArr2;
        }
        boolean[] zArr3 = this.f10886b;
        int i2 = this.f10887c;
        this.f10887c = i2 + 1;
        zArr3[i2] = z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.r06
    public final /* bridge */ /* synthetic */ r06 d(int i) {
        if (i >= this.f10887c) {
            return new z(Arrays.copyOf(this.f10886b, i), this.f10887c, true);
        }
        throw new IllegalArgumentException();
    }

    public final boolean e(int i) {
        i(i);
        return this.f10886b[i];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return super.equals(obj);
        }
        z zVar = (z) obj;
        if (this.f10887c != zVar.f10887c) {
            return false;
        }
        boolean[] zArr = zVar.f10886b;
        for (int i = 0; i < this.f10887c; i++) {
            if (this.f10886b[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        i(i);
        return Boolean.valueOf(this.f10886b[i]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.f10887c; i++) {
            iA = (iA * 31) + z0.a(this.f10886b[i]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = this.f10887c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f10886b[i2] == zBooleanValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        a();
        i(i);
        boolean[] zArr = this.f10886b;
        boolean z = zArr[i];
        if (i < this.f10887c - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (r2 - i) - 1);
        }
        this.f10887c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f10886b;
        System.arraycopy(zArr, i2, zArr, i, this.f10887c - i2);
        this.f10887c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        i(i);
        boolean[] zArr = this.f10886b;
        boolean z = zArr[i];
        zArr[i] = zBooleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10887c;
    }

    private z(boolean[] zArr, int i, boolean z) {
        super(z);
        this.f10886b = zArr;
        this.f10887c = i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        c(((Boolean) obj).booleanValue());
        return true;
    }
}
