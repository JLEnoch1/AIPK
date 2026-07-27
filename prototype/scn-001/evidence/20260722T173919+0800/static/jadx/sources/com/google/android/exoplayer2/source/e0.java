package com.google.android.exoplayer2.source;

import android.util.SparseArray;
import defpackage.mf;
import defpackage.v20;

/* JADX INFO: loaded from: classes3.dex */
final class e0<V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v20<V> f9756c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<V> f9755b = new SparseArray<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9754a = -1;

    public e0(v20<V> v20Var) {
        this.f9756c = v20Var;
    }

    public void a(int i, V v) {
        if (this.f9754a == -1) {
            mf.g(this.f9755b.size() == 0);
            this.f9754a = 0;
        }
        if (this.f9755b.size() > 0) {
            SparseArray<V> sparseArray = this.f9755b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            mf.a(i >= iKeyAt);
            if (iKeyAt == i) {
                v20<V> v20Var = this.f9756c;
                SparseArray<V> sparseArray2 = this.f9755b;
                v20Var.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f9755b.append(i, v);
    }

    public void b() {
        for (int i = 0; i < this.f9755b.size(); i++) {
            this.f9756c.accept(this.f9755b.valueAt(i));
        }
        this.f9754a = -1;
        this.f9755b.clear();
    }

    public void c(int i) {
        for (int size = this.f9755b.size() - 1; size >= 0 && i < this.f9755b.keyAt(size); size--) {
            this.f9756c.accept(this.f9755b.valueAt(size));
            this.f9755b.removeAt(size);
        }
        this.f9754a = this.f9755b.size() > 0 ? Math.min(this.f9754a, this.f9755b.size() - 1) : -1;
    }

    public void d(int i) {
        int i2 = 0;
        while (i2 < this.f9755b.size() - 1) {
            int i3 = i2 + 1;
            if (i < this.f9755b.keyAt(i3)) {
                return;
            }
            this.f9756c.accept(this.f9755b.valueAt(i2));
            this.f9755b.removeAt(i2);
            int i4 = this.f9754a;
            if (i4 > 0) {
                this.f9754a = i4 - 1;
            }
            i2 = i3;
        }
    }

    public V e(int i) {
        if (this.f9754a == -1) {
            this.f9754a = 0;
        }
        while (true) {
            int i2 = this.f9754a;
            if (i2 <= 0 || i >= this.f9755b.keyAt(i2)) {
                break;
            }
            this.f9754a--;
        }
        while (this.f9754a < this.f9755b.size() - 1 && i >= this.f9755b.keyAt(this.f9754a + 1)) {
            this.f9754a++;
        }
        return this.f9755b.valueAt(this.f9754a);
    }

    public V f() {
        return this.f9755b.valueAt(r0.size() - 1);
    }

    public boolean g() {
        return this.f9755b.size() == 0;
    }
}
