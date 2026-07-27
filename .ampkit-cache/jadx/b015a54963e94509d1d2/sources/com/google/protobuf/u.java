package com.google.protobuf;

import com.google.protobuf.x;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class u extends c<Float> implements x.f, RandomAccess, s0 {
    private static final u d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f11768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11769c;

    static {
        u uVar = new u(new float[0], 0);
        d = uVar;
        uVar.q();
    }

    u() {
        this(new float[10], 0);
    }

    private void i(int i, float f) {
        int i2;
        a();
        if (i < 0 || i > (i2 = this.f11769c)) {
            throw new IndexOutOfBoundsException(m(i));
        }
        float[] fArr = this.f11768b;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.f11768b, i, fArr2, i + 1, this.f11769c - i);
            this.f11768b = fArr2;
        }
        this.f11768b[i] = f;
        this.f11769c++;
        ((AbstractList) this).modCount++;
    }

    private void j(int i) {
        if (i < 0 || i >= this.f11769c) {
            throw new IndexOutOfBoundsException(m(i));
        }
    }

    private String m(int i) {
        return "Index:" + i + ", Size:" + this.f11769c;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        a();
        x.a(collection);
        if (!(collection instanceof u)) {
            return super.addAll(collection);
        }
        u uVar = (u) collection;
        int i = uVar.f11769c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f11769c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.f11768b;
        if (i3 > fArr.length) {
            this.f11768b = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(uVar.f11768b, 0, this.f11768b, this.f11769c, uVar.f11769c);
        this.f11769c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i, Float f) {
        i(i, f.floatValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f) {
        f(f.floatValue());
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return super.equals(obj);
        }
        u uVar = (u) obj;
        if (this.f11769c != uVar.f11769c) {
            return false;
        }
        float[] fArr = uVar.f11768b;
        for (int i = 0; i < this.f11769c; i++) {
            if (Float.floatToIntBits(this.f11768b[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    public void f(float f) {
        a();
        int i = this.f11769c;
        float[] fArr = this.f11768b;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.f11768b = fArr2;
        }
        float[] fArr3 = this.f11768b;
        int i2 = this.f11769c;
        this.f11769c = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.f11769c; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f11768b[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Float get(int i) {
        return Float.valueOf(l(i));
    }

    public float l(int i) {
        j(i);
        return this.f11768b[i];
    }

    @Override // com.google.protobuf.x.j
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public x.f b2(int i) {
        if (i >= this.f11769c) {
            return new u(Arrays.copyOf(this.f11768b, i), this.f11769c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Float remove(int i) {
        a();
        j(i);
        float[] fArr = this.f11768b;
        float f = fArr[i];
        if (i < this.f11769c - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (r2 - i) - 1);
        }
        this.f11769c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Float set(int i, Float f) {
        return Float.valueOf(s(i, f.floatValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f11768b;
        System.arraycopy(fArr, i2, fArr, i, this.f11769c - i2);
        this.f11769c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    public float s(int i, float f) {
        a();
        j(i);
        float[] fArr = this.f11768b;
        float f2 = fArr[i];
        fArr[i] = f;
        return f2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11769c;
    }

    private u(float[] fArr, int i) {
        this.f11768b = fArr;
        this.f11769c = i;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        a();
        for (int i = 0; i < this.f11769c; i++) {
            if (obj.equals(Float.valueOf(this.f11768b[i]))) {
                float[] fArr = this.f11768b;
                System.arraycopy(fArr, i + 1, fArr, i, (this.f11769c - i) - 1);
                this.f11769c--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
