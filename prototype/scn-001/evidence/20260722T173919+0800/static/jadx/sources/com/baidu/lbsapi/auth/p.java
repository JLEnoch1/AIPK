package com.baidu.lbsapi.auth;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
class p extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Handler f3846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f3847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3848c;

    p() {
        this.f3846a = null;
        this.f3847b = new Object();
        this.f3848c = false;
    }

    p(String str) {
        super(str);
        this.f3846a = null;
        this.f3847b = new Object();
        this.f3848c = false;
    }

    public void a() {
        if (b.f3818a) {
            b.a("Looper thread quit()");
        }
        Handler handler = this.f3846a;
        if (handler == null || handler.getLooper() == null) {
            return;
        }
        this.f3846a.getLooper().quit();
    }

    public void b() {
        synchronized (this.f3847b) {
            try {
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (!this.f3848c) {
                this.f3847b.wait();
            }
        }
    }

    public void c() {
        synchronized (this.f3847b) {
            this.f3848c = true;
            this.f3847b.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.f3846a = new Handler();
        if (b.f3818a) {
            b.a("new Handler() finish!!");
        }
        Looper.loop();
        if (b.f3818a) {
            b.a("LooperThread run() thread id:" + String.valueOf(Thread.currentThread().getId()));
        }
    }
}
