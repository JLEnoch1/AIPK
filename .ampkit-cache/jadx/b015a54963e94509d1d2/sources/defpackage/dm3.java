package defpackage;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes5.dex */
class dm3 implements u80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f20210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f20211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HandlerThread f20212c;
    private Handler d;

    dm3(String str, int i) {
        this.f20210a = str;
        this.f20211b = i;
    }

    @Override // defpackage.u80
    public void a(q80 q80Var) {
        this.d.post(q80Var.f25476b);
    }

    @Override // defpackage.u80
    public /* synthetic */ void b(l80 l80Var, Runnable runnable) {
        t80.a(this, l80Var, runnable);
    }

    @Override // defpackage.u80
    public void c() {
        HandlerThread handlerThread = this.f20212c;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f20212c = null;
            this.d = null;
        }
    }

    @Override // defpackage.u80
    public void start() {
        HandlerThread handlerThread = new HandlerThread(this.f20210a, this.f20211b);
        this.f20212c = handlerThread;
        handlerThread.start();
        this.d = new Handler(this.f20212c.getLooper());
    }
}
