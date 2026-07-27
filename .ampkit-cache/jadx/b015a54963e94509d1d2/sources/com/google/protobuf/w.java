package com.google.protobuf;

import com.google.protobuf.x;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class w extends c<Integer> implements x.g, RandomAccess, s0 {
    private static final w d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f11774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11775c;

    static {
        w wVar = new w(new int[0], 0);
        d = wVar;
        wVar.q();
    }

    w() {
        this(new int[10], 0);
    }

    private void f(int i, int i2) {
        int i3;
        a();
        if (i < 0 || i > (i3 = this.f11775c)) {
            throw new IndexOutOfBoundsException(m(i));
        }
        int[] iArr = this.f11774b;
        if (i3 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i3 - i);
        } else {
            int[] iArr2 = new int[((i3 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.f11774b, i, iArr2, i + 1, this.f11775c - i);
            this.f11774b = iArr2;
        }
        this.f11774b[i] = i2;
        this.f11775c++;
        ((AbstractList) this).modCount++;
    }

    public static w i() {
        return d;
    }

    private void j(int i) {
        if (i < 0 || i >= this.f11775c) {
            throw new IndexOutOfBoundsException(m(i));
        }
    }

    private String m(int i) {
        return "Index:" + i + ", Size:" + this.f11775c;
    }

    @Override // com.google.protobuf.x.g
    public void H(int i) {
        a();
        int i2 = this.f11775c;
        int[] iArr = this.f11774b;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f11774b = iArr2;
        }
        int[] iArr3 = this.f11774b;
        int i3 = this.f11775c;
        this.f11775c = i3 + 1;
        iArr3[i3] = i;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        a();
        x.a(collection);
        if (!(collection instanceof w)) {
            return super.addAll(collection);
        }
        w wVar = (w) collection;
        int i = wVar.f11775c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f11775c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.f11774b;
        if (i3 > iArr.length) {
            this.f11774b = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(wVar.f11774b, 0, this.f11774b, this.f11775c, wVar.f11775c);
        this.f11775c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i, Integer num) {
        f(i, num.intValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        H(num.intValue());
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return super.equals(obj);
        }
        w wVar = (w) obj;
        if (this.f11775c != wVar.f11775c) {
            return false;
        }
        int[] iArr = wVar.f11774b;
        for (int i = 0; i < this.f11775c; i++) {
            if (this.f11774b[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f11775c; i2++) {
            i = (i * 31) + this.f11774b[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Integer get(int i) {
        return Integer.valueOf(l(i));
    }

    public int l(int i) {
        j(i);
        return this.f11774b[i];
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i) {
        a();
        j(i);
        int[] iArr = this.f11774b;
        int i2 = iArr[i];
        if (i < this.f11775c - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (r2 - i) - 1);
        }
        this.f11775c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Integer set(int i, Integer num) {
        return Integer.valueOf(p(i, num.intValue()));
    }

    public int p(int i, int i2) {
        a();
        j(i);
        int[] iArr = this.f11774b;
        int i3 = iArr[i];
        iArr[i] = i2;
        return i3;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f11774b;
        System.arraycopy(iArr, i2, iArr, i, this.f11775c - i2);
        this.f11775c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11775c;
    }

    private w(int[] iArr, int i) {
        this.f11774b = iArr;
        this.f11775c = i;
    }

    @Override // com.google.protobuf.x.j
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x.j<Integer> b2(int i) {
        if (i >= this.f11775c) {
            return new w(Arrays.copyOf(this.f11774b, i), this.f11775c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        a();
        for (int i = 0; i < this.f11775c; i++) {
            if (obj.equals(Integer.valueOf(this.f11774b[i]))) {
                int[] iArr = this.f11774b;
                System.arraycopy(iArr, i + 1, iArr, i, (this.f11775c - i) - 1);
                this.f11775c--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
