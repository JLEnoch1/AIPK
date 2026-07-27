package com.netease.nimlib.push.net;

import android.os.Handler;

/* JADX INFO: loaded from: classes4.dex */
abstract class c extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f15984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f15985b = new Runnable() { // from class: com.netease.nimlib.push.net.c.1
        @Override // java.lang.Runnable
        public void run() {
            c.this.g();
        }
    };

    c() {
    }

    @Override // com.netease.nimlib.push.net.b
    protected synchronized void a(long j) {
        if (this.f15984a == null) {
            this.f15984a = com.netease.nimlib.c.b.a.c().a("Keep-Alive-Room");
        }
        this.f15984a.postDelayed(this.f15985b, j);
    }

    @Override // com.netease.nimlib.push.net.b
    protected synchronized void b() {
        Handler handler = this.f15984a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
