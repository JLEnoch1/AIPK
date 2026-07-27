package com.efs.sdk.memleaksdk.monitor.internal;

import android.os.Handler;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c<C> extends b<C> implements Callable<a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f8669b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f8670c = new Runnable() { // from class: com.efs.sdk.memleaksdk.monitor.internal.c.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (c.this.call() == a.Terminate || c.this.f8669b) {
                    return;
                }
                Handler handlerA = d.a();
                handlerA.removeCallbacks(this);
                handlerA.postDelayed(this, c.this.b());
            } catch (Throwable unused) {
            }
        }
    };

    public enum a {
        Continue,
        Terminate
    }

    protected long b() {
        return 1000L;
    }

    public void c() {
        this.f8669b = true;
        d.a().removeCallbacks(this.f8670c);
    }

    public void a(long j) {
        Handler handlerA = d.a();
        handlerA.removeCallbacks(this.f8670c);
        handlerA.postDelayed(this.f8670c, j);
        this.f8669b = false;
    }
}
