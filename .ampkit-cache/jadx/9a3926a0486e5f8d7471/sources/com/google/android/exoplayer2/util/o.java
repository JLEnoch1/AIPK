package com.google.android.exoplayer2.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f4775b;

    public o() {
        this(32);
    }

    public void a(long j6) {
        int i6 = this.f4774a;
        long[] jArr = this.f4775b;
        if (i6 == jArr.length) {
            this.f4775b = Arrays.copyOf(jArr, i6 * 2);
        }
        long[] jArr2 = this.f4775b;
        int i7 = this.f4774a;
        this.f4774a = i7 + 1;
        jArr2[i7] = j6;
    }

    public long b(int i6) {
        if (i6 >= 0 && i6 < this.f4774a) {
            return this.f4775b[i6];
        }
        int i7 = this.f4774a;
        StringBuilder sb = new StringBuilder(46);
        sb.append("Invalid index ");
        sb.append(i6);
        sb.append(", size is ");
        sb.append(i7);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public int c() {
        return this.f4774a;
    }

    public long[] d() {
        return Arrays.copyOf(this.f4775b, this.f4774a);
    }

    public o(int i6) {
        this.f4775b = new long[i6];
    }
}
