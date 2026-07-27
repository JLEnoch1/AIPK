package com.google.protobuf;

import com.google.protobuf.x;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class c0 extends c<Long> implements x.i, RandomAccess, s0 {
    private static final c0 d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f11692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11693c;

    static {
        c0 c0Var = new c0(new long[0], 0);
        d = c0Var;
        c0Var.q();
    }

    c0() {
        this(new long[10], 0);
    }

    private void f(int i, long j) {
        int i2;
        a();
        if (i < 0 || i > (i2 = this.f11693c)) {
            throw new IndexOutOfBoundsException(m(i));
        }
        long[] jArr = this.f11692b;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.f11692b, i, jArr2, i + 1, this.f11693c - i);
            this.f11692b = jArr2;
        }
        this.f11692b[i] = j;
        this.f11693c++;
        ((AbstractList) this).modCount++;
    }

    private void j(int i) {
        if (i < 0 || i >= this.f11693c) {
            throw new IndexOutOfBoundsException(m(i));
        }
    }

    private String m(int i) {
        return "Index:" + i + ", Size:" + this.f11693c;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        a();
        x.a(collection);
        if (!(collection instanceof c0)) {
            return super.addAll(collection);
        }
        c0 c0Var = (c0) collection;
        int i = c0Var.f11693c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f11693c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.f11692b;
        if (i3 > jArr.length) {
            this.f11692b = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(c0Var.f11692b, 0, this.f11692b, this.f11693c, c0Var.f11693c);
        this.f11693c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i, Long l) {
        f(i, l.longValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l) {
        i(l.longValue());
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return super.equals(obj);
        }
        c0 c0Var = (c0) obj;
        if (this.f11693c != c0Var.f11693c) {
            return false;
        }
        long[] jArr = c0Var.f11692b;
        for (int i = 0; i < this.f11693c; i++) {
            if (this.f11692b[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iF = 1;
        for (int i = 0; i < this.f11693c; i++) {
            iF = (iF * 31) + x.f(this.f11692b[i]);
        }
        return iF;
    }

    public void i(long j) {
        a();
        int i = this.f11693c;
        long[] jArr = this.f11692b;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.f11692b = jArr2;
        }
        long[] jArr3 = this.f11692b;
        int i2 = this.f11693c;
        this.f11693c = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Long get(int i) {
        return Long.valueOf(l(i));
    }

    public long l(int i) {
        j(i);
        return this.f11692b[i];
    }

    @Override // com.google.protobuf.x.j
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public x.i b(int i) {
        if (i >= this.f11693c) {
            return new c0(Arrays.copyOf(this.f11692b, i), this.f11693c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Long remove(int i) {
        a();
        j(i);
        long[] jArr = this.f11692b;
        long j = jArr[i];
        if (i < this.f11693c - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (r3 - i) - 1);
        }
        this.f11693c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Long set(int i, Long l) {
        return Long.valueOf(s(i, l.longValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f11692b;
        System.arraycopy(jArr, i2, jArr, i, this.f11693c - i2);
        this.f11693c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    public long s(int i, long j) {
        a();
        j(i);
        long[] jArr = this.f11692b;
        long j2 = jArr[i];
        jArr[i] = j;
        return j2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11693c;
    }

    private c0(long[] jArr, int i) {
        this.f11692b = jArr;
        this.f11693c = i;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        a();
        for (int i = 0; i < this.f11693c; i++) {
            if (obj.equals(Long.valueOf(this.f11692b[i]))) {
                long[] jArr = this.f11692b;
                System.arraycopy(jArr, i + 1, jArr, i, (this.f11693c - i) - 1);
                this.f11693c--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
