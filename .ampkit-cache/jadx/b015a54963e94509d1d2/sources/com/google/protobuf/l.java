package com.google.protobuf;

import com.google.protobuf.x;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class l extends c<Double> implements x.b, RandomAccess, s0 {
    private static final l d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f11736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11737c;

    static {
        l lVar = new l(new double[0], 0);
        d = lVar;
        lVar.q();
    }

    l() {
        this(new double[10], 0);
    }

    private void i(int i, double d2) {
        int i2;
        a();
        if (i < 0 || i > (i2 = this.f11737c)) {
            throw new IndexOutOfBoundsException(m(i));
        }
        double[] dArr = this.f11736b;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[((i2 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.f11736b, i, dArr2, i + 1, this.f11737c - i);
            this.f11736b = dArr2;
        }
        this.f11736b[i] = d2;
        this.f11737c++;
        ((AbstractList) this).modCount++;
    }

    private void j(int i) {
        if (i < 0 || i >= this.f11737c) {
            throw new IndexOutOfBoundsException(m(i));
        }
    }

    private String m(int i) {
        return "Index:" + i + ", Size:" + this.f11737c;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        a();
        x.a(collection);
        if (!(collection instanceof l)) {
            return super.addAll(collection);
        }
        l lVar = (l) collection;
        int i = lVar.f11737c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f11737c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.f11736b;
        if (i3 > dArr.length) {
            this.f11736b = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(lVar.f11736b, 0, this.f11736b, this.f11737c, lVar.f11737c);
        this.f11737c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i, Double d2) {
        i(i, d2.doubleValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d2) {
        f(d2.doubleValue());
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return super.equals(obj);
        }
        l lVar = (l) obj;
        if (this.f11737c != lVar.f11737c) {
            return false;
        }
        double[] dArr = lVar.f11736b;
        for (int i = 0; i < this.f11737c; i++) {
            if (Double.doubleToLongBits(this.f11736b[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    public void f(double d2) {
        a();
        int i = this.f11737c;
        double[] dArr = this.f11736b;
        if (i == dArr.length) {
            double[] dArr2 = new double[((i * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.f11736b = dArr2;
        }
        double[] dArr3 = this.f11736b;
        int i2 = this.f11737c;
        this.f11737c = i2 + 1;
        dArr3[i2] = d2;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iF = 1;
        for (int i = 0; i < this.f11737c; i++) {
            iF = (iF * 31) + x.f(Double.doubleToLongBits(this.f11736b[i]));
        }
        return iF;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Double get(int i) {
        return Double.valueOf(l(i));
    }

    public double l(int i) {
        j(i);
        return this.f11736b[i];
    }

    @Override // com.google.protobuf.x.j
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public x.b b(int i) {
        if (i >= this.f11737c) {
            return new l(Arrays.copyOf(this.f11736b, i), this.f11737c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Double remove(int i) {
        a();
        j(i);
        double[] dArr = this.f11736b;
        double d2 = dArr[i];
        if (i < this.f11737c - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (r3 - i) - 1);
        }
        this.f11737c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Double set(int i, Double d2) {
        return Double.valueOf(s(i, d2.doubleValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f11736b;
        System.arraycopy(dArr, i2, dArr, i, this.f11737c - i2);
        this.f11737c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    public double s(int i, double d2) {
        a();
        j(i);
        double[] dArr = this.f11736b;
        double d3 = dArr[i];
        dArr[i] = d2;
        return d3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11737c;
    }

    private l(double[] dArr, int i) {
        this.f11736b = dArr;
        this.f11737c = i;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        a();
        for (int i = 0; i < this.f11737c; i++) {
            if (obj.equals(Double.valueOf(this.f11736b[i]))) {
                double[] dArr = this.f11736b;
                System.arraycopy(dArr, i + 1, dArr, i, (this.f11737c - i) - 1);
                this.f11737c--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
