package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.fq3;
import defpackage.pn1;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class dd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f8795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8797c;
    private int d;
    private boolean e;
    private final double f;

    public dd() {
        this(0, 1);
    }

    public dd(int i) {
        this.f8795a = new long[0];
        this.f = 0.75d;
        a(i);
    }

    public final boolean a(long j) {
        if (j == 0) {
            boolean z = !this.e;
            this.e = true;
            return z;
        }
        long[] jArr = this.f8795a;
        int i = this.f8797c;
        int iA = cx.f8772a.a(j) & i;
        long j2 = jArr[iA];
        while (j2 != 0) {
            if (j2 == j) {
                return false;
            }
            iA = (iA + 1) & i;
            j2 = jArr[iA];
        }
        if (this.f8796b == this.d) {
            a(iA, j);
        } else {
            jArr[iA] = j;
        }
        this.f8796b++;
        return true;
    }

    public final boolean b(long j) {
        if (j == 0) {
            return this.e;
        }
        long[] jArr = this.f8795a;
        int i = this.f8797c;
        int iA = cx.f8772a.a(j) & i;
        long j2 = jArr[iA];
        while (j2 != 0) {
            if (j2 == j) {
                return true;
            }
            iA = (iA + 1) & i;
            j2 = jArr[iA];
        }
        return false;
    }

    public final boolean c(long j) {
        if (j == 0) {
            boolean z = this.e;
            this.e = false;
            return z;
        }
        long[] jArr = this.f8795a;
        int i = this.f8797c;
        int iA = cx.f8772a.a(j) & i;
        long j2 = jArr[iA];
        while (j2 != 0) {
            if (j2 == j) {
                b(iA);
                return true;
            }
            iA = (iA + 1) & i;
            j2 = jArr[iA];
        }
        return false;
    }

    public /* synthetic */ dd(int i, int i2) {
        this((i2 & 1) != 0 ? 4 : i);
    }

    private final void b(int i) {
        int i2;
        long j;
        long[] jArr = this.f8795a;
        int i3 = this.f8797c;
        while (true) {
            int i4 = 0;
            do {
                i4++;
                i2 = (i + i4) & i3;
                j = jArr[i2];
                if (j == 0) {
                    jArr[i] = 0;
                    this.f8796b--;
                    return;
                }
            } while (((i2 - cx.f8772a.a(j)) & i3) < i4);
            jArr[i] = j;
            i = i2;
        }
    }

    private final void c(int i) {
        long[] jArr = this.f8795a;
        try {
            this.f8795a = new long[i + 1];
            this.d = cx.f8772a.b(i, this.f);
            this.f8797c = i - 1;
        } catch (OutOfMemoryError e) {
            this.f8795a = jArr;
            fq3 fq3Var = fq3.f20885a;
            String str = String.format(Locale.ROOT, "Not enough memory to allocate buffers for rehashing: %,d -> %,d", Arrays.copyOf(new Object[]{Integer.valueOf(a()), Integer.valueOf(i)}, 2));
            pn1.e(str, "java.lang.String.format(locale, format, *args)");
            throw new RuntimeException(str, e);
        }
    }

    public final void a(int i) {
        if (i > this.d) {
            long[] jArr = this.f8795a;
            c(cx.f8772a.a(i, this.f));
            if (a() != 0) {
                a(jArr);
            }
        }
    }

    public final int a() {
        return this.f8796b + (this.e ? 1 : 0);
    }

    private final void a(long[] jArr) {
        int i;
        long[] jArr2 = this.f8795a;
        int i2 = this.f8797c;
        int length = jArr.length - 1;
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            long j = jArr[length];
            if (j != 0) {
                int iA = cx.f8772a.a(j);
                while (true) {
                    i = iA & i2;
                    if (jArr2[i] == 0) {
                        break;
                    } else {
                        iA = i + 1;
                    }
                }
                jArr2[i] = j;
            }
        }
    }

    private final void a(int i, long j) {
        long[] jArr = this.f8795a;
        c(cx.f8772a.a(this.f8797c + 1, a(), this.f));
        jArr[i] = j;
        a(jArr);
    }
}
