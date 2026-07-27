package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.C;
import defpackage.mf;
import defpackage.p54;
import io.flutter.embedding.android.KeyboardMap;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
final class d {
    private long A;
    private long B;
    private long C;
    private long D;
    private boolean E;
    private long F;
    private long G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f9317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private AudioTrack f9318c;
    private int d;
    private int e;

    @Nullable
    private c f;
    private int g;
    private boolean h;
    private long i;
    private float j;
    private boolean k;
    private long l;
    private long m;

    @Nullable
    private Method n;
    private long o;
    private boolean p;
    private boolean q;
    private long r;
    private long s;
    private long t;
    private long u;
    private long v;
    private int w;
    private int x;
    private long y;
    private long z;

    public interface a {
        void b(long j);

        void onInvalidLatency(long j);

        void onPositionFramesMismatch(long j, long j2, long j3, long j4);

        void onSystemTimeUsMismatch(long j, long j2, long j3, long j4);

        void onUnderrun(int i, long j);
    }

    public d(a aVar) {
        this.f9316a = (a) mf.e(aVar);
        if (p54.f25124a >= 18) {
            try {
                this.n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f9317b = new long[10];
    }

    private boolean a() {
        return this.h && ((AudioTrack) mf.e(this.f9318c)).getPlayState() == 2 && e() == 0;
    }

    private long b(long j) {
        return (j * C.MICROS_PER_SECOND) / ((long) this.g);
    }

    private long e() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.y;
        if (j != -9223372036854775807L) {
            return Math.min(this.B, this.A + ((p54.a0((jElapsedRealtime * 1000) - j, this.j) * ((long) this.g)) / C.MICROS_PER_SECOND));
        }
        if (jElapsedRealtime - this.s >= 5) {
            v(jElapsedRealtime);
            this.s = jElapsedRealtime;
        }
        return this.t + (this.u << 32);
    }

    private long f() {
        return b(e());
    }

    private void l(long j) {
        c cVar = (c) mf.e(this.f);
        if (cVar.e(j)) {
            long jC = cVar.c();
            long jB = cVar.b();
            long jF = f();
            if (Math.abs(jC - j) > 5000000) {
                this.f9316a.onSystemTimeUsMismatch(jB, jC, j, jF);
                cVar.f();
            } else if (Math.abs(b(jB) - jF) <= 5000000) {
                cVar.a();
            } else {
                this.f9316a.onPositionFramesMismatch(jB, jC, j, jF);
                cVar.f();
            }
        }
    }

    private void m() {
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.m >= 30000) {
            long jF = f();
            if (jF != 0) {
                this.f9317b[this.w] = p54.f0(jF, this.j) - jNanoTime;
                this.w = (this.w + 1) % 10;
                int i = this.x;
                if (i < 10) {
                    this.x = i + 1;
                }
                this.m = jNanoTime;
                this.l = 0L;
                int i2 = 0;
                while (true) {
                    int i3 = this.x;
                    if (i2 >= i3) {
                        break;
                    }
                    this.l += this.f9317b[i2] / ((long) i3);
                    i2++;
                }
            } else {
                return;
            }
        }
        if (this.h) {
            return;
        }
        l(jNanoTime);
        n(jNanoTime);
    }

    private void n(long j) {
        Method method;
        if (!this.q || (method = this.n) == null || j - this.r < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) p54.j((Integer) method.invoke(mf.e(this.f9318c), new Object[0]))).intValue()) * 1000) - this.i;
            this.o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.o = jMax;
            if (jMax > 5000000) {
                this.f9316a.onInvalidLatency(jMax);
                this.o = 0L;
            }
        } catch (Exception unused) {
            this.n = null;
        }
        this.r = j;
    }

    private static boolean o(int i) {
        return p54.f25124a < 23 && (i == 5 || i == 6);
    }

    private void r() {
        this.l = 0L;
        this.x = 0;
        this.w = 0;
        this.m = 0L;
        this.D = 0L;
        this.G = 0L;
        this.k = false;
    }

    private void v(long j) {
        AudioTrack audioTrack = (AudioTrack) mf.e(this.f9318c);
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & KeyboardMap.kValueMask;
        if (this.h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.v = this.t;
            }
            playbackHeadPosition += this.v;
        }
        if (p54.f25124a <= 29) {
            if (playbackHeadPosition == 0 && this.t > 0 && playState == 3) {
                if (this.z == -9223372036854775807L) {
                    this.z = j;
                    return;
                }
                return;
            }
            this.z = -9223372036854775807L;
        }
        if (this.t > playbackHeadPosition) {
            this.u++;
        }
        this.t = playbackHeadPosition;
    }

    public int c(long j) {
        return this.e - ((int) (j - (e() * ((long) this.d))));
    }

    public long d(boolean z) {
        long jF;
        if (((AudioTrack) mf.e(this.f9318c)).getPlayState() == 3) {
            m();
        }
        long jNanoTime = System.nanoTime() / 1000;
        c cVar = (c) mf.e(this.f);
        boolean zD = cVar.d();
        if (zD) {
            jF = b(cVar.b()) + p54.a0(jNanoTime - cVar.c(), this.j);
        } else {
            jF = this.x == 0 ? f() : p54.a0(this.l + jNanoTime, this.j);
            if (!z) {
                jF = Math.max(0L, jF - this.o);
            }
        }
        if (this.E != zD) {
            this.G = this.D;
            this.F = this.C;
        }
        long j = jNanoTime - this.G;
        if (j < C.MICROS_PER_SECOND) {
            long jA0 = this.F + p54.a0(j, this.j);
            long j2 = (j * 1000) / C.MICROS_PER_SECOND;
            jF = ((jF * j2) + ((1000 - j2) * jA0)) / 1000;
        }
        if (!this.k) {
            long j3 = this.C;
            if (jF > j3) {
                this.k = true;
                this.f9316a.b(System.currentTimeMillis() - p54.i1(p54.f0(p54.i1(jF - j3), this.j)));
            }
        }
        this.D = jNanoTime;
        this.C = jF;
        this.E = zD;
        return jF;
    }

    public void g(long j) {
        this.A = e();
        this.y = SystemClock.elapsedRealtime() * 1000;
        this.B = j;
    }

    public boolean h(long j) {
        return j > e() || a();
    }

    public boolean i() {
        return ((AudioTrack) mf.e(this.f9318c)).getPlayState() == 3;
    }

    public boolean j(long j) {
        return this.z != -9223372036854775807L && j > 0 && SystemClock.elapsedRealtime() - this.z >= 200;
    }

    public boolean k(long j) {
        int playState = ((AudioTrack) mf.e(this.f9318c)).getPlayState();
        if (this.h) {
            if (playState == 2) {
                this.p = false;
                return false;
            }
            if (playState == 1 && e() == 0) {
                return false;
            }
        }
        boolean z = this.p;
        boolean zH = h(j);
        this.p = zH;
        if (z && !zH && playState != 1) {
            this.f9316a.onUnderrun(this.e, p54.i1(this.i));
        }
        return true;
    }

    public boolean p() {
        r();
        if (this.y != -9223372036854775807L) {
            return false;
        }
        ((c) mf.e(this.f)).g();
        return true;
    }

    public void q() {
        r();
        this.f9318c = null;
        this.f = null;
    }

    public void s(AudioTrack audioTrack, boolean z, int i, int i2, int i3) {
        this.f9318c = audioTrack;
        this.d = i2;
        this.e = i3;
        this.f = new c(audioTrack);
        this.g = audioTrack.getSampleRate();
        this.h = z && o(i);
        boolean zW0 = p54.w0(i);
        this.q = zW0;
        this.i = zW0 ? b(i3 / i2) : -9223372036854775807L;
        this.t = 0L;
        this.u = 0L;
        this.v = 0L;
        this.p = false;
        this.y = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.r = 0L;
        this.o = 0L;
        this.j = 1.0f;
    }

    public void t(float f) {
        this.j = f;
        c cVar = this.f;
        if (cVar != null) {
            cVar.g();
        }
        r();
    }

    public void u() {
        ((c) mf.e(this.f)).g();
    }
}
