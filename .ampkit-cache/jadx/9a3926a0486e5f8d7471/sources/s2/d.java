package s2;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Surface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f13447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f13448e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f13450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13451c;

    private static class b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.exoplayer2.util.i f13452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Handler f13453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Error f13454c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private RuntimeException f13455d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f13456e;

        public b() {
            super("ExoPlayer:DummySurface");
        }

        private void b(int i6) {
            com.google.android.exoplayer2.util.a.e(this.f13452a);
            this.f13452a.h(i6);
            this.f13456e = new d(this, this.f13452a.g(), i6 != 0);
        }

        private void d() {
            com.google.android.exoplayer2.util.a.e(this.f13452a);
            this.f13452a.i();
        }

        public d a(int i6) {
            boolean z5;
            start();
            this.f13453b = new Handler(getLooper(), this);
            this.f13452a = new com.google.android.exoplayer2.util.i(this.f13453b);
            synchronized (this) {
                z5 = false;
                this.f13453b.obtainMessage(1, i6, 0).sendToTarget();
                while (this.f13456e == null && this.f13455d == null && this.f13454c == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z5 = true;
                    }
                }
            }
            if (z5) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f13455d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f13454c;
            if (error == null) {
                return (d) com.google.android.exoplayer2.util.a.e(this.f13456e);
            }
            throw error;
        }

        public void c() {
            com.google.android.exoplayer2.util.a.e(this.f13453b);
            this.f13453b.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i6 = message.what;
            try {
                if (i6 != 1) {
                    if (i6 != 2) {
                        return true;
                    }
                    try {
                        d();
                    } finally {
                        try {
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e6) {
                    com.google.android.exoplayer2.util.n.d("DummySurface", "Failed to initialize dummy surface", e6);
                    this.f13454c = e6;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e7) {
                    com.google.android.exoplayer2.util.n.d("DummySurface", "Failed to initialize dummy surface", e7);
                    this.f13455d = e7;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th) {
                synchronized (this) {
                    notify();
                    throw th;
                }
            }
        }
    }

    private d(b bVar, SurfaceTexture surfaceTexture, boolean z5) {
        super(surfaceTexture);
        this.f13450b = bVar;
        this.f13449a = z5;
    }

    private static int e(Context context) {
        if (com.google.android.exoplayer2.util.k.b(context)) {
            return com.google.android.exoplayer2.util.k.c() ? 1 : 2;
        }
        return 0;
    }

    public static synchronized boolean f(Context context) {
        if (!f13448e) {
            f13447d = e(context);
            f13448e = true;
        }
        return f13447d != 0;
    }

    public static d g(Context context, boolean z5) {
        com.google.android.exoplayer2.util.a.g(!z5 || f(context));
        return new b().a(z5 ? f13447d : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f13450b) {
            if (!this.f13451c) {
                this.f13450b.c();
                this.f13451c = true;
            }
        }
    }
}
