package com.google.android.exoplayer2.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import defpackage.mf;
import defpackage.ny3;
import defpackage.p54;
import defpackage.uv1;
import defpackage.yy1;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class Loader implements uv1 {
    public static final c d = h(false, -9223372036854775807L);
    public static final c e = h(true, -9223372036854775807L);
    public static final c f;
    public static final c g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f10122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private d<? extends e> f10123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private IOException f10124c;

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    public interface b<T extends e> {
        void i(T t, long j, long j2, boolean z);

        void k(T t, long j, long j2);

        c o(T t, long j, long j2, IOException iOException, int i);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f10126b;

        public boolean c() {
            int i = this.f10125a;
            return i == 0 || i == 1;
        }

        private c(int i, long j) {
            this.f10125a = i;
            this.f10126b = j;
        }
    }

    @SuppressLint({"HandlerLeak"})
    private final class d<T extends e> extends Handler implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f10128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f10129c;

        @Nullable
        private b<T> d;

        @Nullable
        private IOException e;
        private int f;

        @Nullable
        private Thread g;
        private boolean h;
        private volatile boolean i;

        public d(Looper looper, T t, b<T> bVar, int i, long j) {
            super(looper);
            this.f10128b = t;
            this.d = bVar;
            this.f10127a = i;
            this.f10129c = j;
        }

        private void b() {
            this.e = null;
            Loader.this.f10122a.execute((Runnable) mf.e(Loader.this.f10123b));
        }

        private void c() {
            Loader.this.f10123b = null;
        }

        private long d() {
            return Math.min((this.f - 1) * 1000, 5000);
        }

        public void a(boolean z) {
            this.i = z;
            this.e = null;
            if (hasMessages(0)) {
                this.h = true;
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    this.h = true;
                    this.f10128b.c();
                    Thread thread = this.g;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (z) {
                c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) mf.e(this.d)).i(this.f10128b, jElapsedRealtime, jElapsedRealtime - this.f10129c, true);
                this.d = null;
            }
        }

        public void e(int i) throws IOException {
            IOException iOException = this.e;
            if (iOException != null && this.f > i) {
                throw iOException;
            }
        }

        public void f(long j) {
            mf.g(Loader.this.f10123b == null);
            Loader.this.f10123b = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.i) {
                return;
            }
            int i = message.what;
            if (i == 0) {
                b();
                return;
            }
            if (i == 3) {
                throw ((Error) message.obj);
            }
            c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.f10129c;
            b bVar = (b) mf.e(this.d);
            if (this.h) {
                bVar.i(this.f10128b, jElapsedRealtime, j, false);
                return;
            }
            int i2 = message.what;
            if (i2 == 1) {
                try {
                    bVar.k(this.f10128b, jElapsedRealtime, j);
                    return;
                } catch (RuntimeException e) {
                    yy1.d("LoadTask", "Unexpected exception handling load completed", e);
                    Loader.this.f10124c = new UnexpectedLoaderException(e);
                    return;
                }
            }
            if (i2 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.e = iOException;
            int i3 = this.f + 1;
            this.f = i3;
            c cVarO = bVar.o(this.f10128b, jElapsedRealtime, j, iOException, i3);
            if (cVarO.f10125a == 3) {
                Loader.this.f10124c = this.e;
            } else if (cVarO.f10125a != 2) {
                if (cVarO.f10125a == 1) {
                    this.f = 1;
                }
                f(cVarO.f10126b != -9223372036854775807L ? cVarO.f10126b : d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            try {
                synchronized (this) {
                    z = !this.h;
                    this.g = Thread.currentThread();
                }
                if (z) {
                    ny3.a("load:" + this.f10128b.getClass().getSimpleName());
                    try {
                        this.f10128b.a();
                        ny3.c();
                    } catch (Throwable th) {
                        ny3.c();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.g = null;
                    Thread.interrupted();
                }
                if (this.i) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e) {
                if (this.i) {
                    return;
                }
                obtainMessage(2, e).sendToTarget();
            } catch (Error e2) {
                if (!this.i) {
                    yy1.d("LoadTask", "Unexpected error loading stream", e2);
                    obtainMessage(3, e2).sendToTarget();
                }
                throw e2;
            } catch (Exception e3) {
                if (this.i) {
                    return;
                }
                yy1.d("LoadTask", "Unexpected exception loading stream", e3);
                obtainMessage(2, new UnexpectedLoaderException(e3)).sendToTarget();
            } catch (OutOfMemoryError e4) {
                if (this.i) {
                    return;
                }
                yy1.d("LoadTask", "OutOfMemory error loading stream", e4);
                obtainMessage(2, new UnexpectedLoaderException(e4)).sendToTarget();
            }
        }
    }

    public interface e {
        void a() throws IOException;

        void c();
    }

    public interface f {
        void q();
    }

    private static final class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f10130a;

        public g(f fVar) {
            this.f10130a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10130a.q();
        }
    }

    static {
        long j = -9223372036854775807L;
        f = new c(2, j);
        g = new c(3, j);
    }

    public Loader(String str) {
        this.f10122a = p54.F0("ExoPlayer:Loader:" + str);
    }

    public static c h(boolean z, long j) {
        return new c(z ? 1 : 0, j);
    }

    @Override // defpackage.uv1
    public void a() throws IOException {
        k(Integer.MIN_VALUE);
    }

    public void f() {
        ((d) mf.i(this.f10123b)).a(false);
    }

    public void g() {
        this.f10124c = null;
    }

    public boolean i() {
        return this.f10124c != null;
    }

    public boolean j() {
        return this.f10123b != null;
    }

    public void k(int i) throws IOException {
        IOException iOException = this.f10124c;
        if (iOException != null) {
            throw iOException;
        }
        d<? extends e> dVar = this.f10123b;
        if (dVar != null) {
            if (i == Integer.MIN_VALUE) {
                i = dVar.f10127a;
            }
            dVar.e(i);
        }
    }

    public void l() {
        m(null);
    }

    public void m(@Nullable f fVar) {
        d<? extends e> dVar = this.f10123b;
        if (dVar != null) {
            dVar.a(true);
        }
        if (fVar != null) {
            this.f10122a.execute(new g(fVar));
        }
        this.f10122a.shutdown();
    }

    public <T extends e> long n(T t, b<T> bVar, int i) {
        Looper looper = (Looper) mf.i(Looper.myLooper());
        this.f10124c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, t, bVar, i, jElapsedRealtime).f(0L);
        return jElapsedRealtime;
    }
}
