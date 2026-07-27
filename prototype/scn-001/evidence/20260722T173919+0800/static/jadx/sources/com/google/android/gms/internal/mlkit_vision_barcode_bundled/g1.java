package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.r06;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class g1 extends v implements RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f10800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10801c;

    static {
        new g1(new long[0], 0, false);
    }

    g1() {
        this(new long[10], 0, true);
    }

    private final String f(int i) {
        return "Index:" + i + ", Size:" + this.f10801c;
    }

    private final void i(int i) {
        if (i < 0 || i >= this.f10801c) {
            throw new IndexOutOfBoundsException(f(i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        a();
        if (i < 0 || i > (i2 = this.f10801c)) {
            throw new IndexOutOfBoundsException(f(i));
        }
        int i3 = i + 1;
        long[] jArr = this.f10800b;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i3, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.f10800b, i, jArr2, i3, this.f10801c - i);
            this.f10800b = jArr2;
        }
        this.f10800b[i] = jLongValue;
        this.f10801c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = z0.f10889b;
        collection.getClass();
        if (!(collection instanceof g1)) {
            return super.addAll(collection);
        }
        g1 g1Var = (g1) collection;
        int i = g1Var.f10801c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f10801c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.f10800b;
        if (i3 > jArr.length) {
            this.f10800b = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(g1Var.f10800b, 0, this.f10800b, this.f10801c, g1Var.f10801c);
        this.f10801c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final long c(int i) {
        i(i);
        return this.f10800b[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.r06
    public final /* bridge */ /* synthetic */ r06 d(int i) {
        if (i >= this.f10801c) {
            return new g1(Arrays.copyOf(this.f10800b, i), this.f10801c, true);
        }
        throw new IllegalArgumentException();
    }

    public final void e(long j) {
        a();
        int i = this.f10801c;
        long[] jArr = this.f10800b;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.f10800b = jArr2;
        }
        long[] jArr3 = this.f10800b;
        int i2 = this.f10801c;
        this.f10801c = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return super.equals(obj);
        }
        g1 g1Var = (g1) obj;
        if (this.f10801c != g1Var.f10801c) {
            return false;
        }
        long[] jArr = g1Var.f10800b;
        for (int i = 0; i < this.f10801c; i++) {
            if (this.f10800b[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        i(i);
        return Long.valueOf(this.f10800b[i]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f10801c; i2++) {
            long j = this.f10800b[i2];
            byte[] bArr = z0.f10889b;
            i = (i * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i = this.f10801c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f10800b[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        a();
        i(i);
        long[] jArr = this.f10800b;
        long j = jArr[i];
        if (i < this.f10801c - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (r3 - i) - 1);
        }
        this.f10801c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f10800b;
        System.arraycopy(jArr, i2, jArr, i, this.f10801c - i2);
        this.f10801c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        a();
        i(i);
        long[] jArr = this.f10800b;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10801c;
    }

    private g1(long[] jArr, int i, boolean z) {
        super(z);
        this.f10800b = jArr;
        this.f10801c = i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        e(((Long) obj).longValue());
        return true;
    }
}
