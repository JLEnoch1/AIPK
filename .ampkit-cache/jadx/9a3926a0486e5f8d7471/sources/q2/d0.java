package q2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.google.android.exoplayer2.util.l0;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f12954d = h(false, -9223372036854775807L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f12955e = h(true, -9223372036854775807L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f12956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f12957g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f12958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f12959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOException f12960c;

    public interface b {
        c k(e eVar, long j6, long j7, IOException iOException, int i6);

        void m(e eVar, long j6, long j7);

        void p(e eVar, long j6, long j7, boolean z5);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f12961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f12962b;

        private c(int i6, long j6) {
            this.f12961a = i6;
            this.f12962b = j6;
        }

        public boolean c() {
            int i6 = this.f12961a;
            return i6 == 0 || i6 == 1;
        }
    }

    private final class d extends Handler implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f12964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f12965c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b f12966d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private IOException f12967e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f12968f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Thread f12969g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f12970h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private volatile boolean f12971k;

        public d(Looper looper, e eVar, b bVar, int i6, long j6) {
            super(looper);
            this.f12964b = eVar;
            this.f12966d = bVar;
            this.f12963a = i6;
            this.f12965c = j6;
        }

        private void b() {
            this.f12967e = null;
            d0.this.f12958a.execute((Runnable) com.google.android.exoplayer2.util.a.e(d0.this.f12959b));
        }

        private void c() {
            d0.this.f12959b = null;
        }

        private long d() {
            return Math.min((this.f12968f - 1) * 1000, 5000);
        }

        public void a(boolean z5) {
            this.f12971k = z5;
            this.f12967e = null;
            if (hasMessages(0)) {
                this.f12970h = true;
                removeMessages(0);
                if (!z5) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    this.f12970h = true;
                    this.f12964b.c();
                    Thread thread = this.f12969g;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (z5) {
                c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) com.google.android.exoplayer2.util.a.e(this.f12966d)).p(this.f12964b, jElapsedRealtime, jElapsedRealtime - this.f12965c, true);
                this.f12966d = null;
            }
        }

        public void e(int i6) throws IOException {
            IOException iOException = this.f12967e;
            if (iOException != null && this.f12968f > i6) {
                throw iOException;
            }
        }

        public void f(long j6) {
            com.google.android.exoplayer2.util.a.g(d0.this.f12959b == null);
            d0.this.f12959b = this;
            if (j6 > 0) {
                sendEmptyMessageDelayed(0, j6);
            } else {
                b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f12971k) {
                return;
            }
            int i6 = message.what;
            if (i6 == 0) {
                b();
                return;
            }
            if (i6 == 3) {
                throw ((Error) message.obj);
            }
            c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j6 = jElapsedRealtime - this.f12965c;
            b bVar = (b) com.google.android.exoplayer2.util.a.e(this.f12966d);
            if (this.f12970h) {
                bVar.p(this.f12964b, jElapsedRealtime, j6, false);
                return;
            }
            int i7 = message.what;
            if (i7 == 1) {
                try {
                    bVar.m(this.f12964b, jElapsedRealtime, j6);
                    return;
                } catch (RuntimeException e6) {
                    com.google.android.exoplayer2.util.n.d("LoadTask", "Unexpected exception handling load completed", e6);
                    d0.this.f12960c = new h(e6);
                    return;
                }
            }
            if (i7 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f12967e = iOException;
            int i8 = this.f12968f + 1;
            this.f12968f = i8;
            c cVarK = bVar.k(this.f12964b, jElapsedRealtime, j6, iOException, i8);
            if (cVarK.f12961a == 3) {
                d0.this.f12960c = this.f12967e;
            } else if (cVarK.f12961a != 2) {
                if (cVarK.f12961a == 1) {
                    this.f12968f = 1;
                }
                f(cVarK.f12962b != -9223372036854775807L ? cVarK.f12962b : d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Object hVar;
            Message messageObtainMessage;
            boolean z5;
            try {
                synchronized (this) {
                    z5 = !this.f12970h;
                    this.f12969g = Thread.currentThread();
                }
                if (z5) {
                    String simpleName = this.f12964b.getClass().getSimpleName();
                    l0.a(simpleName.length() != 0 ? "load:".concat(simpleName) : new String("load:"));
                    try {
                        this.f12964b.a();
                        l0.c();
                    } catch (Throwable th) {
                        l0.c();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f12969g = null;
                    Thread.interrupted();
                }
                if (this.f12971k) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e6) {
                if (this.f12971k) {
                    return;
                }
                messageObtainMessage = obtainMessage(2, e6);
                messageObtainMessage.sendToTarget();
            } catch (Error e7) {
                com.google.android.exoplayer2.util.n.d("LoadTask", "Unexpected error loading stream", e7);
                if (!this.f12971k) {
                    obtainMessage(3, e7).sendToTarget();
                }
                throw e7;
            } catch (Exception e8) {
                com.google.android.exoplayer2.util.n.d("LoadTask", "Unexpected exception loading stream", e8);
                if (this.f12971k) {
                    return;
                }
                hVar = new h(e8);
                messageObtainMessage = obtainMessage(2, hVar);
                messageObtainMessage.sendToTarget();
            } catch (OutOfMemoryError e9) {
                com.google.android.exoplayer2.util.n.d("LoadTask", "OutOfMemory error loading stream", e9);
                if (this.f12971k) {
                    return;
                }
                hVar = new h(e9);
                messageObtainMessage = obtainMessage(2, hVar);
                messageObtainMessage.sendToTarget();
            }
        }
    }

    public interface e {
        void a();

        void c();
    }

    public interface f {
        void j();
    }

    private static final class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f12973a;

        public g(f fVar) {
            this.f12973a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f12973a.j();
        }
    }

    public static final class h extends IOException {
        public h(Throwable th) {
            String simpleName = th.getClass().getSimpleName();
            String message = th.getMessage();
            StringBuilder sb = new StringBuilder(simpleName.length() + 13 + String.valueOf(message).length());
            sb.append("Unexpected ");
            sb.append(simpleName);
            sb.append(": ");
            sb.append(message);
            super(sb.toString(), th);
        }
    }

    static {
        long j6 = -9223372036854775807L;
        f12956f = new c(2, j6);
        f12957g = new c(3, j6);
    }

    public d0(String str) {
        this.f12958a = s0.u0(str);
    }

    public static c h(boolean z5, long j6) {
        return new c(z5 ? 1 : 0, j6);
    }

    @Override // q2.e0
    public void b() throws IOException {
        k(Integer.MIN_VALUE);
    }

    public void f() {
        ((d) com.google.android.exoplayer2.util.a.i(this.f12959b)).a(false);
    }

    public void g() {
        this.f12960c = null;
    }

    public boolean i() {
        return this.f12960c != null;
    }

    public boolean j() {
        return this.f12959b != null;
    }

    public void k(int i6) throws IOException {
        IOException iOException = this.f12960c;
        if (iOException != null) {
            throw iOException;
        }
        d dVar = this.f12959b;
        if (dVar != null) {
            if (i6 == Integer.MIN_VALUE) {
                i6 = dVar.f12963a;
            }
            dVar.e(i6);
        }
    }

    public void l() {
        m(null);
    }

    public void m(f fVar) {
        d dVar = this.f12959b;
        if (dVar != null) {
            dVar.a(true);
        }
        if (fVar != null) {
            this.f12958a.execute(new g(fVar));
        }
        this.f12958a.shutdown();
    }

    public long n(e eVar, b bVar, int i6) {
        Looper looper = (Looper) com.google.android.exoplayer2.util.a.i(Looper.myLooper());
        this.f12960c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, eVar, bVar, i6, jElapsedRealtime).f(0L);
        return jElapsedRealtime;
    }
}
