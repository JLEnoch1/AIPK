package com.google.protobuf;

import com.google.protobuf.x;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class g extends c<Boolean> implements x.a, RandomAccess, s0 {
    private static final g d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f11720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11721c;

    static {
        g gVar = new g(new boolean[0], 0);
        d = gVar;
        gVar.q();
    }

    g() {
        this(new boolean[10], 0);
    }

    private void f(int i, boolean z) {
        int i2;
        a();
        if (i < 0 || i > (i2 = this.f11721c)) {
            throw new IndexOutOfBoundsException(m(i));
        }
        boolean[] zArr = this.f11720b;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[((i2 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.f11720b, i, zArr2, i + 1, this.f11721c - i);
            this.f11720b = zArr2;
        }
        this.f11720b[i] = z;
        this.f11721c++;
        ((AbstractList) this).modCount++;
    }

    private void j(int i) {
        if (i < 0 || i >= this.f11721c) {
            throw new IndexOutOfBoundsException(m(i));
        }
    }

    private String m(int i) {
        return "Index:" + i + ", Size:" + this.f11721c;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        a();
        x.a(collection);
        if (!(collection instanceof g)) {
            return super.addAll(collection);
        }
        g gVar = (g) collection;
        int i = gVar.f11721c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f11721c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.f11720b;
        if (i3 > zArr.length) {
            this.f11720b = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(gVar.f11720b, 0, this.f11720b, this.f11721c, gVar.f11721c);
        this.f11721c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i, Boolean bool) {
        f(i, bool.booleanValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        i(bool.booleanValue());
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return super.equals(obj);
        }
        g gVar = (g) obj;
        if (this.f11721c != gVar.f11721c) {
            return false;
        }
        boolean[] zArr = gVar.f11720b;
        for (int i = 0; i < this.f11721c; i++) {
            if (this.f11720b[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iC = 1;
        for (int i = 0; i < this.f11721c; i++) {
            iC = (iC * 31) + x.c(this.f11720b[i]);
        }
        return iC;
    }

    public void i(boolean z) {
        a();
        int i = this.f11721c;
        boolean[] zArr = this.f11720b;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[((i * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.f11720b = zArr2;
        }
        boolean[] zArr3 = this.f11720b;
        int i2 = this.f11721c;
        this.f11721c = i2 + 1;
        zArr3[i2] = z;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i) {
        return Boolean.valueOf(l(i));
    }

    public boolean l(int i) {
        j(i);
        return this.f11720b[i];
    }

    @Override // com.google.protobuf.x.j
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public x.a b(int i) {
        if (i >= this.f11721c) {
            return new g(Arrays.copyOf(this.f11720b, i), this.f11721c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i) {
        a();
        j(i);
        boolean[] zArr = this.f11720b;
        boolean z = zArr[i];
        if (i < this.f11721c - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (r2 - i) - 1);
        }
        this.f11721c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i, Boolean bool) {
        return Boolean.valueOf(s(i, bool.booleanValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f11720b;
        System.arraycopy(zArr, i2, zArr, i, this.f11721c - i2);
        this.f11721c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    public boolean s(int i, boolean z) {
        a();
        j(i);
        boolean[] zArr = this.f11720b;
        boolean z2 = zArr[i];
        zArr[i] = z;
        return z2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11721c;
    }

    private g(boolean[] zArr, int i) {
        this.f11720b = zArr;
        this.f11721c = i;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        a();
        for (int i = 0; i < this.f11721c; i++) {
            if (obj.equals(Boolean.valueOf(this.f11720b[i]))) {
                boolean[] zArr = this.f11720b;
                System.arraycopy(zArr, i + 1, zArr, i, (this.f11721c - i) - 1);
                this.f11721c--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
