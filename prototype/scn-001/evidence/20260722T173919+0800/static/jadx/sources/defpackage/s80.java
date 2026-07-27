package defpackage;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes5.dex */
class s80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f26108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HandlerThread f26109c;
    private Handler d;
    protected Runnable e;
    private q80 f;

    s80(String str, int i) {
        this.f26107a = str;
        this.f26108b = i;
    }

    boolean b() {
        q80 q80Var = this.f;
        return q80Var != null && q80Var.b();
    }

    Integer d() {
        q80 q80Var = this.f;
        if (q80Var != null) {
            return q80Var.a();
        }
        return null;
    }

    void e(final q80 q80Var) {
        this.d.post(new Runnable() { // from class: r80
            @Override // java.lang.Runnable
            public final void run() {
                this.f25836a.c(q80Var);
            }
        });
    }

    synchronized void f() {
        HandlerThread handlerThread = this.f26109c;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f26109c = null;
            this.d = null;
        }
    }

    synchronized void g(Runnable runnable) {
        HandlerThread handlerThread = new HandlerThread(this.f26107a, this.f26108b);
        this.f26109c = handlerThread;
        handlerThread.start();
        this.d = new Handler(this.f26109c.getLooper());
        this.e = runnable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void c(q80 q80Var) {
        q80Var.f25476b.run();
        this.f = q80Var;
        this.e.run();
    }
}
