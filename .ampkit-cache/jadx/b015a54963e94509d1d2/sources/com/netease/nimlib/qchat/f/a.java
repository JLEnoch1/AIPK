package com.netease.nimlib.qchat.f;

import android.os.Handler;
import com.netease.nimlib.qchat.e;
import com.netease.nimlib.sdk.StatusCode;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f16510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f16511b;

    public a(Handler handler) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.f16510a = atomicInteger;
        this.f16511b = handler;
        atomicInteger.set(0);
    }

    private boolean d() {
        if (e.k().h()) {
            return true;
        }
        com.netease.nimlib.log.b.h("cancel qchat reconnect as network is unavailable in INDEPENDENT MODE");
        return false;
    }

    private boolean e() {
        StatusCode statusCodeF = com.netease.nimlib.qchat.b.a().f();
        if (statusCodeF != null && statusCodeF.shouldReLogin()) {
            return true;
        }
        com.netease.nimlib.log.b.h("cancel qchat reconnect, as qchat status is " + statusCodeF);
        return false;
    }

    private boolean f() {
        if (h() < 20) {
            return true;
        }
        com.netease.nimlib.log.b.h("cancel qchat reconnect, as reconnect count over limit");
        return false;
    }

    private boolean g() {
        if (this.f16511b != null) {
            return true;
        }
        com.netease.nimlib.log.b.h("cancel qchat reconnect, as handler is null");
        return false;
    }

    private int h() {
        return this.f16510a.get();
    }

    private int i() {
        return this.f16510a.addAndGet(1);
    }

    public void a() {
        b();
        this.f16510a.set(0);
    }

    public void b() {
        Handler handler = this.f16511b;
        if (handler != null) {
            handler.removeCallbacks(this);
        }
    }

    public boolean c() {
        if (!d() || !f() || !g()) {
            return false;
        }
        int iH = (h() * 1000) + 1000;
        this.f16511b.postDelayed(this, iH);
        com.netease.nimlib.log.b.h("schedule qchat reconnect task,  delay=" + iH);
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f16511b.removeCallbacks(this);
        if (d() && e()) {
            com.netease.nimlib.log.b.h("do qchat reconnect,  reconnect count=" + i());
            e.k().i();
        }
    }
}
