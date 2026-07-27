package defpackage;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes4.dex */
class tt {
    private static tt e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f26576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HandlerThread f26577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f26578c = 0;
    private final Object d = new Object();

    private tt() {
    }

    private void a() {
        synchronized (this.d) {
            if (this.f26576a == null) {
                if (this.f26578c <= 0) {
                    throw new IllegalStateException("CameraThread is not open");
                }
                HandlerThread handlerThread = new HandlerThread("CameraThread");
                this.f26577b = handlerThread;
                handlerThread.start();
                this.f26576a = new Handler(this.f26577b.getLooper());
            }
        }
    }

    public static tt d() {
        if (e == null) {
            e = new tt();
        }
        return e;
    }

    private void f() {
        synchronized (this.d) {
            this.f26577b.quit();
            this.f26577b = null;
            this.f26576a = null;
        }
    }

    protected void b() {
        synchronized (this.d) {
            int i = this.f26578c - 1;
            this.f26578c = i;
            if (i == 0) {
                f();
            }
        }
    }

    protected void c(Runnable runnable) {
        synchronized (this.d) {
            a();
            this.f26576a.post(runnable);
        }
    }

    protected void e(Runnable runnable) {
        synchronized (this.d) {
            this.f26578c++;
            c(runnable);
        }
    }
}
