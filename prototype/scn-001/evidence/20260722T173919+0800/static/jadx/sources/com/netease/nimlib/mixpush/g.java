package com.netease.nimlib.mixpush;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.netease.nimlib.sdk.mixpush.MixPushConfig;
import com.umeng.analytics.pro.cj;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f15445a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f15447c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue<b> f15446b = new LinkedList();
    private Runnable d = null;

    /* JADX INFO: renamed from: com.netease.nimlib.mixpush.g$2, reason: invalid class name */
    class AnonymousClass2 implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f15449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Semaphore f15450b;

        AnonymousClass2(boolean z, Semaphore semaphore) {
            this.f15449a = z;
            this.f15450b = semaphore;
        }

        @Override // com.netease.nimlib.mixpush.m
        public void a(@Nullable final com.netease.nimlib.mixpush.b.a aVar) {
            if (g.this.d == null) {
                return;
            }
            g.this.d().removeCallbacks(g.this.d);
            g.this.d = null;
            if (aVar == null || aVar.c()) {
                com.netease.nimlib.log.b.l("enable mix push failed, reason: token null");
                g.this.a(3);
            } else if (this.f15449a) {
                AsyncTask.execute(new Runnable() { // from class: com.netease.nimlib.mixpush.g.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnonymousClass2.this.f15450b.tryAcquire(30L, TimeUnit.SECONDS);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(e.c(aVar)) { // from class: com.netease.nimlib.mixpush.g.2.1.1
                            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                            public void a(com.netease.nimlib.biz.e.a aVar2) {
                                com.netease.nimlib.log.b.l("commit mix push token on result");
                                AnonymousClass2.this.f15450b.release();
                                if (aVar2.n()) {
                                    com.netease.nimlib.mixpush.b.a.a(aVar);
                                    com.netease.nimlib.biz.l.d(true);
                                    com.netease.nimlib.log.b.l("enable mix push success");
                                } else {
                                    com.netease.nimlib.log.b.l("enable mix push failed, error code=" + aVar2.r());
                                }
                                g.this.a(aVar2.r());
                            }
                        });
                    }
                });
            } else {
                g.this.a(200);
            }
        }
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f15460a = new g();
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f15461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.netease.nimlib.i.l f15462b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f15463c;

        public b(boolean z, com.netease.nimlib.i.l lVar, int i) {
            this.f15461a = z;
            this.f15462b = lVar;
            this.f15463c = i;
        }
    }

    g() {
    }

    private void b() {
        d().post(new Runnable() { // from class: com.netease.nimlib.mixpush.g.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (g.this) {
                    if (g.this.f15447c == null && !g.this.f15446b.isEmpty()) {
                        g gVar = g.this;
                        gVar.f15447c = (b) gVar.f15446b.poll();
                        g.this.c();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void c() {
        if (this.f15447c == null) {
            com.netease.nimlib.log.c.b.a.e("MixPushSwitchManager", "runTask but runningTask is null");
            return;
        }
        boolean z = true;
        if (!com.netease.nimlib.l.d()) {
            b bVar = this.f15447c;
            if (bVar.f15463c == -1) {
                com.netease.nimlib.log.b.l(bVar.f15461a ? cj.q : "disable mix push failed, reason: offline");
                a(1);
                return;
            }
        }
        final Semaphore semaphore = new Semaphore(1);
        b bVar2 = this.f15447c;
        if (bVar2.f15461a) {
            int iC = bVar2.f15463c;
            if (iC != -1) {
                z = false;
            }
            if (iC == -1) {
                iC = e.c();
            }
            com.netease.nimlib.log.b.o("enable mix push begin...");
            if (iC == 0) {
                com.netease.nimlib.log.b.l("enable mix push failed, reason: unsupport");
                a(2);
            } else {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(z, semaphore);
                this.d = new Runnable() { // from class: com.netease.nimlib.mixpush.g.3
                    @Override // java.lang.Runnable
                    public void run() {
                        com.netease.nimlib.log.b.l("enable mix push time out");
                        g.this.a(8);
                    }
                };
                d().postDelayed(this.d, 30000L);
                MixPushConfig mixPushConfig = com.netease.nimlib.c.f().mixPushConfig;
                Context contextB = com.netease.nimlib.c.b();
                if (mixPushConfig == null || !mixPushConfig.autoSelectPushType) {
                    com.netease.nimlib.mixpush.c.d.a(contextB, iC, anonymousClass2);
                } else {
                    com.netease.nimlib.mixpush.c.d.a(contextB, anonymousClass2);
                }
            }
        } else {
            int iC2 = e.c();
            com.netease.nimlib.log.b.o("disable mix push begin...");
            final com.netease.nimlib.mixpush.b.a aVar = new com.netease.nimlib.mixpush.b.a(iC2, com.netease.nimlib.mixpush.b.c(iC2), "");
            AsyncTask.execute(new Runnable() { // from class: com.netease.nimlib.mixpush.g.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        semaphore.tryAcquire(30L, TimeUnit.SECONDS);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(e.c(aVar)) { // from class: com.netease.nimlib.mixpush.g.4.1
                        @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                        public void a(com.netease.nimlib.biz.e.a aVar2) {
                            semaphore.release();
                            com.netease.nimlib.log.b.l("commit mix push token on result");
                            if (aVar2.n()) {
                                com.netease.nimlib.mixpush.b.a.a(null);
                                com.netease.nimlib.biz.l.d(false);
                                e.e();
                                com.netease.nimlib.log.b.l("disable mix push success");
                            } else {
                                com.netease.nimlib.log.b.l("disable mix push failed, error code=" + aVar2.r());
                            }
                            g.this.a(aVar2.r());
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Handler d() {
        if (this.f15445a == null) {
            this.f15445a = com.netease.nimlib.c.b.a.b(com.netease.nimlib.c.b());
        }
        return this.f15445a;
    }

    void a(boolean z, com.netease.nimlib.i.l lVar, int i) {
        this.f15446b.offer(new b(z, lVar, i));
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(int i) {
        b bVar = this.f15447c;
        if (bVar == null) {
            com.netease.nimlib.log.c.b.a.e("MixPushSwitchManager", "replyTask but runningTask is null");
            return;
        }
        this.d = null;
        com.netease.nimlib.i.l lVar = bVar.f15462b;
        if (lVar != null) {
            lVar.a(i).o();
            com.netease.nimlib.log.b.o(this.f15447c.f15461a ? cj.q : "disable mix push end");
        } else {
            com.netease.nimlib.log.b.l("runningTask with null: " + String.format("[%s, null]", Boolean.valueOf(this.f15447c.f15461a)));
        }
        this.f15447c = null;
        b();
    }

    static g a() {
        return a.f15460a;
    }
}
