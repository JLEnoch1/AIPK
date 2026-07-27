package com.google.android.exoplayer2;

import android.os.SystemClock;
import com.google.android.exoplayer2.z0;
import com.google.common.primitives.Longs;
import defpackage.p54;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f9444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f9445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f9446c;
    private final float d;
    private final long e;
    private final long f;
    private final float g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;
    private long m;
    private float n;
    private float o;
    private float p;
    private long q;
    private long r;
    private long s;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f9447a = 0.97f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f9448b = 1.03f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f9449c = 1000;
        private float d = 1.0E-7f;
        private long e = p54.E0(20);
        private long f = p54.E0(500);
        private float g = 0.999f;

        public h a() {
            return new h(this.f9447a, this.f9448b, this.f9449c, this.d, this.e, this.f, this.g);
        }
    }

    private void f(long j) {
        long j2 = this.r + (this.s * 3);
        if (this.m > j2) {
            float fE0 = p54.E0(this.f9446c);
            this.m = Longs.h(j2, this.j, this.m - (((long) ((this.p - 1.0f) * fE0)) + ((long) ((this.n - 1.0f) * fE0))));
            return;
        }
        long jR = p54.r(j - ((long) (Math.max(0.0f, this.p - 1.0f) / this.d)), this.m, j2);
        this.m = jR;
        long j3 = this.l;
        if (j3 == -9223372036854775807L || jR <= j3) {
            return;
        }
        this.m = j3;
    }

    private void g() {
        long j = this.h;
        if (j != -9223372036854775807L) {
            long j2 = this.i;
            if (j2 != -9223372036854775807L) {
                j = j2;
            }
            long j3 = this.k;
            if (j3 != -9223372036854775807L && j < j3) {
                j = j3;
            }
            long j4 = this.l;
            if (j4 != -9223372036854775807L && j > j4) {
                j = j4;
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.j == j) {
            return;
        }
        this.j = j;
        this.m = j;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
        this.q = -9223372036854775807L;
    }

    private static long h(long j, long j2, float f) {
        return (long) ((j * f) + ((1.0f - f) * j2));
    }

    private void i(long j, long j2) {
        long j3 = j - j2;
        long j4 = this.r;
        if (j4 == -9223372036854775807L) {
            this.r = j3;
            this.s = 0L;
        } else {
            long jMax = Math.max(j3, h(j4, j3, this.g));
            this.r = jMax;
            this.s = h(this.s, Math.abs(j3 - jMax), this.g);
        }
    }

    @Override // com.google.android.exoplayer2.y0
    public void a(z0.g gVar) {
        this.h = p54.E0(gVar.f10289a);
        this.k = p54.E0(gVar.f10290b);
        this.l = p54.E0(gVar.f10291c);
        float f = gVar.d;
        if (f == -3.4028235E38f) {
            f = this.f9444a;
        }
        this.o = f;
        float f2 = gVar.e;
        if (f2 == -3.4028235E38f) {
            f2 = this.f9445b;
        }
        this.n = f2;
        if (f == 1.0f && f2 == 1.0f) {
            this.h = -9223372036854775807L;
        }
        g();
    }

    @Override // com.google.android.exoplayer2.y0
    public float b(long j, long j2) {
        if (this.h == -9223372036854775807L) {
            return 1.0f;
        }
        i(j, j2);
        if (this.q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.q < this.f9446c) {
            return this.p;
        }
        this.q = SystemClock.elapsedRealtime();
        f(j);
        long j3 = j - this.m;
        if (Math.abs(j3) < this.e) {
            this.p = 1.0f;
        } else {
            this.p = p54.p((this.d * j3) + 1.0f, this.o, this.n);
        }
        return this.p;
    }

    @Override // com.google.android.exoplayer2.y0
    public long c() {
        return this.m;
    }

    @Override // com.google.android.exoplayer2.y0
    public void d() {
        long j = this.m;
        if (j == -9223372036854775807L) {
            return;
        }
        long j2 = j + this.f;
        this.m = j2;
        long j3 = this.l;
        if (j3 != -9223372036854775807L && j2 > j3) {
            this.m = j3;
        }
        this.q = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.y0
    public void e(long j) {
        this.i = j;
        g();
    }

    private h(float f, float f2, long j, float f3, long j2, long j3, float f4) {
        this.f9444a = f;
        this.f9445b = f2;
        this.f9446c = j;
        this.d = f3;
        this.e = j2;
        this.f = j3;
        this.g = f4;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        this.k = -9223372036854775807L;
        this.l = -9223372036854775807L;
        this.o = f;
        this.n = f2;
        this.p = 1.0f;
        this.q = -9223372036854775807L;
        this.j = -9223372036854775807L;
        this.m = -9223372036854775807L;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
    }
}
