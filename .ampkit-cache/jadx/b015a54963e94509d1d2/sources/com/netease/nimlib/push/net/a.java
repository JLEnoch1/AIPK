package com.netease.nimlib.push.net;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ScheduledExecutorService f15972a = Executors.newSingleThreadScheduledExecutor();

    public static synchronized void c() {
        com.netease.nimlib.log.c.b.a.d("AlarmKeepAlive", "stop keep alive alarm executor:" + f15972a);
        ScheduledExecutorService scheduledExecutorService = f15972a;
        if (scheduledExecutorService == null) {
            return;
        }
        if (!scheduledExecutorService.isShutdown()) {
            f15972a.shutdownNow();
        }
        f15972a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        com.netease.nimlib.log.c.b.a.d("AlarmKeepAlive", "do keep alive");
        g();
    }

    @Override // com.netease.nimlib.push.net.b
    public /* bridge */ /* synthetic */ void a(boolean z) {
        super.a(z);
    }

    @Override // com.netease.nimlib.push.net.b
    protected void b() {
        c();
    }

    @Override // com.netease.nimlib.push.net.b
    public /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    private synchronized void b(long j) {
        com.netease.nimlib.log.c.b.a.d("AlarmKeepAlive", "start keep alive alarm, delay=" + j + " executor:" + f15972a);
        ScheduledExecutorService scheduledExecutorService = f15972a;
        if (scheduledExecutorService == null) {
            return;
        }
        scheduledExecutorService.schedule(new Runnable() { // from class: zl4
            @Override // java.lang.Runnable
            public final void run() {
                this.f28734a.i();
            }
        }, j, TimeUnit.MILLISECONDS);
    }

    @Override // com.netease.nimlib.push.net.b
    public void a() {
        if (f15972a == null) {
            f15972a = Executors.newSingleThreadScheduledExecutor();
        }
        super.a();
    }

    @Override // com.netease.nimlib.push.net.b
    protected void a(long j) {
        b(j);
    }
}
