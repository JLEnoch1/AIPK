package com.google.android.exoplayer2.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f4760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f4761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4763d;

    public j0() {
        this(10);
    }

    private void b(long j6, Object obj) {
        int i6 = this.f4762c;
        int i7 = this.f4763d;
        Object[] objArr = this.f4761b;
        int length = (i6 + i7) % objArr.length;
        this.f4760a[length] = j6;
        objArr[length] = obj;
        this.f4763d = i7 + 1;
    }

    private void d(long j6) {
        if (this.f4763d > 0) {
            if (j6 <= this.f4760a[((this.f4762c + r0) - 1) % this.f4761b.length]) {
                c();
            }
        }
    }

    private void e() {
        int length = this.f4761b.length;
        if (this.f4763d < length) {
            return;
        }
        int i6 = length * 2;
        long[] jArr = new long[i6];
        Object[] objArrF = f(i6);
        int i7 = this.f4762c;
        int i8 = length - i7;
        System.arraycopy(this.f4760a, i7, jArr, 0, i8);
        System.arraycopy(this.f4761b, this.f4762c, objArrF, 0, i8);
        int i9 = this.f4762c;
        if (i9 > 0) {
            System.arraycopy(this.f4760a, 0, jArr, i8, i9);
            System.arraycopy(this.f4761b, 0, objArrF, i8, this.f4762c);
        }
        this.f4760a = jArr;
        this.f4761b = objArrF;
        this.f4762c = 0;
    }

    private static Object[] f(int i6) {
        return new Object[i6];
    }

    private Object g(long j6, boolean z5) {
        Object objJ = null;
        long j7 = Long.MAX_VALUE;
        while (this.f4763d > 0) {
            long j8 = j6 - this.f4760a[this.f4762c];
            if (j8 < 0 && (z5 || (-j8) >= j7)) {
                break;
            }
            objJ = j();
            j7 = j8;
        }
        return objJ;
    }

    private Object j() {
        a.g(this.f4763d > 0);
        Object[] objArr = this.f4761b;
        int i6 = this.f4762c;
        Object obj = objArr[i6];
        objArr[i6] = null;
        this.f4762c = (i6 + 1) % objArr.length;
        this.f4763d--;
        return obj;
    }

    public synchronized void a(long j6, Object obj) {
        d(j6);
        e();
        b(j6, obj);
    }

    public synchronized void c() {
        this.f4762c = 0;
        this.f4763d = 0;
        Arrays.fill(this.f4761b, (Object) null);
    }

    public synchronized Object h() {
        return this.f4763d == 0 ? null : j();
    }

    public synchronized Object i(long j6) {
        return g(j6, true);
    }

    public synchronized int k() {
        return this.f4763d;
    }

    public j0(int i6) {
        this.f4760a = new long[i6];
        this.f4761b = f(i6);
    }
}
