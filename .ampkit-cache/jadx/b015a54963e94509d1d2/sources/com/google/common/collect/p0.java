package com.google.common.collect;

import defpackage.nz2;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
final class p0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Comparator<? super T> f11441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T[] f11442c;
    private int d;

    @CheckForNull
    private T e;

    private p0(Comparator<? super T> comparator, int i) {
        this.f11441b = (Comparator) nz2.q(comparator, "comparator");
        this.f11440a = i;
        nz2.f(i >= 0, "k (%s) must be >= 0", i);
        nz2.f(i <= 1073741823, "k (%s) must be <= Integer.MAX_VALUE / 2", i);
        this.f11442c = (T[]) new Object[com.google.common.math.c.b(i, 2)];
        this.d = 0;
        this.e = null;
    }

    public static <T> p0<T> a(int i, Comparator<? super T> comparator) {
        return new p0<>(comparator, i);
    }

    private int d(int i, int i2, int i3) {
        Object objA = d0.a(this.f11442c[i3]);
        T[] tArr = this.f11442c;
        tArr[i3] = tArr[i2];
        int i4 = i;
        while (i < i2) {
            if (this.f11441b.compare((Object) d0.a(this.f11442c[i]), objA) < 0) {
                e(i4, i);
                i4++;
            }
            i++;
        }
        T[] tArr2 = this.f11442c;
        tArr2[i2] = tArr2[i4];
        tArr2[i4] = objA;
        return i4;
    }

    private void e(int i, int i2) {
        T[] tArr = this.f11442c;
        T t = tArr[i];
        tArr[i] = tArr[i2];
        tArr[i2] = t;
    }

    private void g() {
        int i = (this.f11440a * 2) - 1;
        int iF = com.google.common.math.c.f(i + 0, RoundingMode.CEILING) * 3;
        int iMax = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (iMax >= i) {
                break;
            }
            int iD = d(iMax, i, ((iMax + i) + 1) >>> 1);
            int i4 = this.f11440a;
            if (iD <= i4) {
                if (iD >= i4) {
                    break;
                }
                iMax = Math.max(iD, iMax + 1);
                i3 = iD;
            } else {
                i = iD - 1;
            }
            i2++;
            if (i2 >= iF) {
                Arrays.sort(this.f11442c, iMax, i + 1, this.f11441b);
                break;
            }
        }
        this.d = this.f11440a;
        this.e = (T) d0.a(this.f11442c[i3]);
        while (true) {
            i3++;
            if (i3 >= this.f11440a) {
                return;
            }
            if (this.f11441b.compare((Object) d0.a(this.f11442c[i3]), (Object) d0.a(this.e)) > 0) {
                this.e = this.f11442c[i3];
            }
        }
    }

    public void b(T t) {
        int i = this.f11440a;
        if (i == 0) {
            return;
        }
        int i2 = this.d;
        if (i2 == 0) {
            this.f11442c[0] = t;
            this.e = t;
            this.d = 1;
            return;
        }
        if (i2 < i) {
            T[] tArr = this.f11442c;
            this.d = i2 + 1;
            tArr[i2] = t;
            if (this.f11441b.compare(t, (Object) d0.a(this.e)) > 0) {
                this.e = t;
                return;
            }
            return;
        }
        if (this.f11441b.compare(t, (Object) d0.a(this.e)) < 0) {
            T[] tArr2 = this.f11442c;
            int i3 = this.d;
            int i4 = i3 + 1;
            this.d = i4;
            tArr2[i3] = t;
            if (i4 == this.f11440a * 2) {
                g();
            }
        }
    }

    public void c(Iterator<? extends T> it) {
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public List<T> f() {
        Arrays.sort(this.f11442c, 0, this.d, this.f11441b);
        int i = this.d;
        int i2 = this.f11440a;
        if (i > i2) {
            T[] tArr = this.f11442c;
            Arrays.fill(tArr, i2, tArr.length, (Object) null);
            int i3 = this.f11440a;
            this.d = i3;
            this.e = this.f11442c[i3 - 1];
        }
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(this.f11442c, this.d)));
    }
}
