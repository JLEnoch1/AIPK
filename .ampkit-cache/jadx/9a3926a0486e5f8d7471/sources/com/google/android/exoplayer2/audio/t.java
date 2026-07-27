package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
final class t {
    private long A;
    private long B;
    private long C;
    private boolean D;
    private long E;
    private long F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f3641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AudioTrack f3642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s f3645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3647h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f3648i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f3649j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3650k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f3651l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f3652m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Method f3653n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f3654o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f3655p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f3656q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f3657r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f3658s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f3659t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f3660u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f3661v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f3662w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f3663x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f3664y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f3665z;

    public interface a {
        void a(int i6, long j6);

        void b(long j6, long j7, long j8, long j9);

        void c(long j6);

        void d(long j6, long j7, long j8, long j9);

        void e(long j6);
    }

    public t(a aVar) {
        this.f3640a = (a) com.google.android.exoplayer2.util.a.e(aVar);
        if (com.google.android.exoplayer2.util.s0.f4801a >= 18) {
            try {
                this.f3653n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f3641b = new long[10];
    }

    private boolean a() {
        return this.f3647h && ((AudioTrack) com.google.android.exoplayer2.util.a.e(this.f3642c)).getPlayState() == 2 && f() == 0;
    }

    private long b(long j6) {
        return (j6 * 1000000) / ((long) this.f3646g);
    }

    private long f() {
        AudioTrack audioTrack = (AudioTrack) com.google.android.exoplayer2.util.a.e(this.f3642c);
        if (this.f3663x != -9223372036854775807L) {
            return Math.min(this.A, this.f3665z + ((((SystemClock.elapsedRealtime() * 1000) - this.f3663x) * ((long) this.f3646g)) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f3647h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f3660u = this.f3658s;
            }
            playbackHeadPosition += this.f3660u;
        }
        if (com.google.android.exoplayer2.util.s0.f4801a <= 29) {
            if (playbackHeadPosition == 0 && this.f3658s > 0 && playState == 3) {
                if (this.f3664y == -9223372036854775807L) {
                    this.f3664y = SystemClock.elapsedRealtime();
                }
                return this.f3658s;
            }
            this.f3664y = -9223372036854775807L;
        }
        if (this.f3658s > playbackHeadPosition) {
            this.f3659t++;
        }
        this.f3658s = playbackHeadPosition;
        return playbackHeadPosition + (this.f3659t << 32);
    }

    private long g() {
        return b(f());
    }

    private void m(long j6, long j7) {
        s sVar = (s) com.google.android.exoplayer2.util.a.e(this.f3645f);
        if (sVar.e(j6)) {
            long jC = sVar.c();
            long jB = sVar.b();
            if (Math.abs(jC - j6) > 5000000) {
                this.f3640a.d(jB, jC, j6, j7);
            } else {
                if (Math.abs(b(jB) - j7) <= 5000000) {
                    sVar.a();
                    return;
                }
                this.f3640a.b(jB, jC, j6, j7);
            }
            sVar.f();
        }
    }

    private void n() {
        long jG = g();
        if (jG == 0) {
            return;
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.f3652m >= 30000) {
            long[] jArr = this.f3641b;
            int i6 = this.f3661v;
            jArr[i6] = jG - jNanoTime;
            this.f3661v = (i6 + 1) % 10;
            int i7 = this.f3662w;
            if (i7 < 10) {
                this.f3662w = i7 + 1;
            }
            this.f3652m = jNanoTime;
            this.f3651l = 0L;
            int i8 = 0;
            while (true) {
                int i9 = this.f3662w;
                if (i8 >= i9) {
                    break;
                }
                this.f3651l += this.f3641b[i8] / ((long) i9);
                i8++;
            }
        }
        if (this.f3647h) {
            return;
        }
        m(jNanoTime, jG);
        o(jNanoTime);
    }

    private void o(long j6) {
        Method method;
        if (!this.f3656q || (method = this.f3653n) == null || j6 - this.f3657r < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) com.google.android.exoplayer2.util.s0.j((Integer) method.invoke(com.google.android.exoplayer2.util.a.e(this.f3642c), new Object[0]))).intValue()) * 1000) - this.f3648i;
            this.f3654o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f3654o = jMax;
            if (jMax > 5000000) {
                this.f3640a.e(jMax);
                this.f3654o = 0L;
            }
        } catch (Exception unused) {
            this.f3653n = null;
        }
        this.f3657r = j6;
    }

    private static boolean p(int i6) {
        return com.google.android.exoplayer2.util.s0.f4801a < 23 && (i6 == 5 || i6 == 6);
    }

    private void s() {
        this.f3651l = 0L;
        this.f3662w = 0;
        this.f3661v = 0;
        this.f3652m = 0L;
        this.C = 0L;
        this.F = 0L;
        this.f3650k = false;
    }

    public int c(long j6) {
        return this.f3644e - ((int) (j6 - (f() * ((long) this.f3643d))));
    }

    public long d(boolean z5) {
        long jG;
        if (((AudioTrack) com.google.android.exoplayer2.util.a.e(this.f3642c)).getPlayState() == 3) {
            n();
        }
        long jNanoTime = System.nanoTime() / 1000;
        s sVar = (s) com.google.android.exoplayer2.util.a.e(this.f3645f);
        boolean zD = sVar.d();
        if (zD) {
            jG = b(sVar.b()) + com.google.android.exoplayer2.util.s0.U(jNanoTime - sVar.c(), this.f3649j);
        } else {
            jG = this.f3662w == 0 ? g() : this.f3651l + jNanoTime;
            if (!z5) {
                jG = Math.max(0L, jG - this.f3654o);
            }
        }
        if (this.D != zD) {
            this.F = this.C;
            this.E = this.B;
        }
        long j6 = jNanoTime - this.F;
        if (j6 < 1000000) {
            long jU = this.E + com.google.android.exoplayer2.util.s0.U(j6, this.f3649j);
            long j7 = (j6 * 1000) / 1000000;
            jG = ((jG * j7) + ((1000 - j7) * jU)) / 1000;
        }
        if (!this.f3650k) {
            long j8 = this.B;
            if (jG > j8) {
                this.f3650k = true;
                this.f3640a.c(System.currentTimeMillis() - com.google.android.exoplayer2.p.b(com.google.android.exoplayer2.util.s0.b0(com.google.android.exoplayer2.p.b(jG - j8), this.f3649j)));
            }
        }
        this.C = jNanoTime;
        this.B = jG;
        this.D = zD;
        return jG;
    }

    public long e(long j6) {
        return com.google.android.exoplayer2.p.b(b(j6 - f()));
    }

    public void h(long j6) {
        this.f3665z = f();
        this.f3663x = SystemClock.elapsedRealtime() * 1000;
        this.A = j6;
    }

    public boolean i(long j6) {
        return j6 > f() || a();
    }

    public boolean j() {
        return ((AudioTrack) com.google.android.exoplayer2.util.a.e(this.f3642c)).getPlayState() == 3;
    }

    public boolean k(long j6) {
        return this.f3664y != -9223372036854775807L && j6 > 0 && SystemClock.elapsedRealtime() - this.f3664y >= 200;
    }

    public boolean l(long j6) {
        int playState = ((AudioTrack) com.google.android.exoplayer2.util.a.e(this.f3642c)).getPlayState();
        if (this.f3647h) {
            if (playState == 2) {
                this.f3655p = false;
                return false;
            }
            if (playState == 1 && f() == 0) {
                return false;
            }
        }
        boolean z5 = this.f3655p;
        boolean zI = i(j6);
        this.f3655p = zI;
        if (z5 && !zI && playState != 1) {
            this.f3640a.a(this.f3644e, com.google.android.exoplayer2.p.b(this.f3648i));
        }
        return true;
    }

    public boolean q() {
        s();
        if (this.f3663x != -9223372036854775807L) {
            return false;
        }
        ((s) com.google.android.exoplayer2.util.a.e(this.f3645f)).g();
        return true;
    }

    public void r() {
        s();
        this.f3642c = null;
        this.f3645f = null;
    }

    public void t(AudioTrack audioTrack, boolean z5, int i6, int i7, int i8) {
        this.f3642c = audioTrack;
        this.f3643d = i7;
        this.f3644e = i8;
        this.f3645f = new s(audioTrack);
        this.f3646g = audioTrack.getSampleRate();
        this.f3647h = z5 && p(i6);
        boolean zN0 = com.google.android.exoplayer2.util.s0.n0(i6);
        this.f3656q = zN0;
        this.f3648i = zN0 ? b(i8 / i7) : -9223372036854775807L;
        this.f3658s = 0L;
        this.f3659t = 0L;
        this.f3660u = 0L;
        this.f3655p = false;
        this.f3663x = -9223372036854775807L;
        this.f3664y = -9223372036854775807L;
        this.f3657r = 0L;
        this.f3654o = 0L;
        this.f3649j = 1.0f;
    }

    public void u(float f6) {
        this.f3649j = f6;
        s sVar = this.f3645f;
        if (sVar != null) {
            sVar.g();
        }
    }

    public void v() {
        ((s) com.google.android.exoplayer2.util.a.e(this.f3645f)).g();
    }
}
