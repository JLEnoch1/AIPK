package com.google.common.collect;

import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Comparator f5817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f5818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f5820e;

    private q1(Comparator comparator, int i6) {
        this.f5817b = (Comparator) com.google.common.base.j.k(comparator, "comparator");
        this.f5816a = i6;
        com.google.common.base.j.f(i6 >= 0, "k must be nonnegative, was %s", i6);
        this.f5818c = new Object[i6 * 2];
        this.f5819d = 0;
        this.f5820e = null;
    }

    public static q1 a(int i6, Comparator comparator) {
        return new q1(comparator, i6);
    }

    private int d(int i6, int i7, int i8) {
        Object[] objArr = this.f5818c;
        Object obj = objArr[i8];
        objArr[i8] = objArr[i7];
        int i9 = i6;
        while (i6 < i7) {
            if (this.f5817b.compare(this.f5818c[i6], obj) < 0) {
                e(i9, i6);
                i9++;
            }
            i6++;
        }
        Object[] objArr2 = this.f5818c;
        objArr2[i7] = objArr2[i9];
        objArr2[i9] = obj;
        return i9;
    }

    private void e(int i6, int i7) {
        Object[] objArr = this.f5818c;
        Object obj = objArr[i6];
        objArr[i6] = objArr[i7];
        objArr[i7] = obj;
    }

    private void g() {
        int i6 = (this.f5816a * 2) - 1;
        int iC = j3.a.c(i6 + 0, RoundingMode.CEILING) * 3;
        int iMax = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (iMax >= i6) {
                break;
            }
            int iD = d(iMax, i6, ((iMax + i6) + 1) >>> 1);
            int i9 = this.f5816a;
            if (iD <= i9) {
                if (iD >= i9) {
                    break;
                }
                iMax = Math.max(iD, iMax + 1);
                i8 = iD;
            } else {
                i6 = iD - 1;
            }
            i7++;
            if (i7 >= iC) {
                Arrays.sort(this.f5818c, iMax, i6, this.f5817b);
                break;
            }
        }
        this.f5819d = this.f5816a;
        this.f5820e = this.f5818c[i8];
        while (true) {
            i8++;
            if (i8 >= this.f5816a) {
                return;
            }
            if (this.f5817b.compare(this.f5818c[i8], this.f5820e) > 0) {
                this.f5820e = this.f5818c[i8];
            }
        }
    }

    public void b(Object obj) {
        int i6 = this.f5816a;
        if (i6 == 0) {
            return;
        }
        int i7 = this.f5819d;
        if (i7 == 0) {
            this.f5818c[0] = obj;
            this.f5820e = obj;
            this.f5819d = 1;
            return;
        }
        if (i7 < i6) {
            Object[] objArr = this.f5818c;
            this.f5819d = i7 + 1;
            objArr[i7] = obj;
            if (this.f5817b.compare(obj, this.f5820e) > 0) {
                this.f5820e = obj;
                return;
            }
            return;
        }
        if (this.f5817b.compare(obj, this.f5820e) < 0) {
            Object[] objArr2 = this.f5818c;
            int i8 = this.f5819d;
            int i9 = i8 + 1;
            this.f5819d = i9;
            objArr2[i8] = obj;
            if (i9 == this.f5816a * 2) {
                g();
            }
        }
    }

    public void c(Iterator it) {
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public List f() {
        Arrays.sort(this.f5818c, 0, this.f5819d, this.f5817b);
        int i6 = this.f5819d;
        int i7 = this.f5816a;
        if (i6 > i7) {
            Object[] objArr = this.f5818c;
            Arrays.fill(objArr, i7, objArr.length, (Object) null);
            int i8 = this.f5816a;
            this.f5819d = i8;
            this.f5820e = this.f5818c[i8 - 1];
        }
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(this.f5818c, this.f5819d)));
    }
}
