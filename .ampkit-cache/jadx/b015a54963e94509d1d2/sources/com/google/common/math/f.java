package com.google.common.math;

import com.google.common.primitives.Doubles;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f11482a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f11483b = 0.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f11484c = 0.0d;
    private double d = Double.NaN;
    private double e = Double.NaN;

    static double g(double d, double d2) {
        if (Doubles.f(d)) {
            return d2;
        }
        if (Doubles.f(d2) || d == d2) {
            return d;
        }
        return Double.NaN;
    }

    public void a(double d) {
        long j = this.f11482a;
        if (j == 0) {
            this.f11482a = 1L;
            this.f11483b = d;
            this.d = d;
            this.e = d;
            if (Doubles.f(d)) {
                return;
            }
            this.f11484c = Double.NaN;
            return;
        }
        this.f11482a = j + 1;
        if (Doubles.f(d) && Doubles.f(this.f11483b)) {
            double d2 = this.f11483b;
            double d3 = d - d2;
            double d4 = d2 + (d3 / this.f11482a);
            this.f11483b = d4;
            this.f11484c += d3 * (d - d4);
        } else {
            this.f11483b = g(this.f11483b, d);
            this.f11484c = Double.NaN;
        }
        this.d = Math.min(this.d, d);
        this.e = Math.max(this.e, d);
    }

    public void b(Iterable<? extends Number> iterable) {
        Iterator<? extends Number> it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next().doubleValue());
        }
    }

    public void c(Iterator<? extends Number> it) {
        while (it.hasNext()) {
            a(it.next().doubleValue());
        }
    }

    public void d(double... dArr) {
        for (double d : dArr) {
            a(d);
        }
    }

    public void e(int... iArr) {
        for (int i : iArr) {
            a(i);
        }
    }

    public void f(long... jArr) {
        for (long j : jArr) {
            a(j);
        }
    }

    public Stats h() {
        return new Stats(this.f11482a, this.f11483b, this.f11484c, this.d, this.e);
    }
}
