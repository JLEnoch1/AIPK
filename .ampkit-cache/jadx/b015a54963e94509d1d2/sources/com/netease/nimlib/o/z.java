package com.netease.nimlib.o;

import com.bykv.vk.component.ttvideo.player.C;

/* JADX INFO: loaded from: classes4.dex */
public class z {

    public interface a {
        void a(long j);
    }

    private static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f15896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f15897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a f15898c;
        final boolean d;
        long e;

        void a() {
            this.e = z.a();
        }

        void b() {
            z.a(this.e, this.f15897b, this.f15898c);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.d) {
                b();
            } else {
                a();
            }
            Runnable runnable = this.f15896a;
            if (runnable != null) {
                runnable.run();
            }
            if (this.d) {
                return;
            }
            b();
        }

        private b(Runnable runnable, long j, a aVar, boolean z) {
            this.f15896a = runnable;
            this.f15897b = j;
            this.f15898c = aVar;
            this.d = z;
            if (z) {
                a();
            }
        }
    }

    public static long a() {
        return System.nanoTime();
    }

    public static Runnable b(Runnable runnable, long j, a aVar) {
        return new b(runnable, j, aVar, false);
    }

    public static long a(long j, long j2) {
        long jNanoTime = (System.nanoTime() - j) / C.MICROS_PER_SECOND;
        if (jNanoTime >= j2) {
            return jNanoTime;
        }
        return 0L;
    }

    public static void a(long j, long j2, a aVar) {
        long jA = a(j, j2);
        if (jA <= 0 || aVar == null) {
            return;
        }
        try {
            aVar.a(jA);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.e("TraceUtil", th);
        }
    }

    public static Runnable a(Runnable runnable, long j, a aVar) {
        return new b(runnable, j, aVar, true);
    }
}
