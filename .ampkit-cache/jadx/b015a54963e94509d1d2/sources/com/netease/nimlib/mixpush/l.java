package com.netease.nimlib.mixpush;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.netease.nimlib.plugin.interact.IQChatInteract;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.mixpush.MixPushConfig;
import com.umeng.analytics.pro.cj;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f15472a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f15474c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue<b> f15473b = new LinkedList();
    private Runnable d = null;

    /* JADX INFO: renamed from: com.netease.nimlib.mixpush.l$2, reason: invalid class name */
    class AnonymousClass2 implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Semaphore f15476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ IQChatInteract f15477b;

        AnonymousClass2(Semaphore semaphore, IQChatInteract iQChatInteract) {
            this.f15476a = semaphore;
            this.f15477b = iQChatInteract;
        }

        @Override // com.netease.nimlib.mixpush.m
        public void a(@Nullable final com.netease.nimlib.mixpush.b.a aVar) {
            if (l.this.d == null) {
                return;
            }
            l.this.d().removeCallbacks(l.this.d);
            l.this.d = null;
            if (aVar == null || aVar.c()) {
                com.netease.nimlib.log.b.n("enable mix push failed, reason: token null");
                l.this.a(3);
            } else {
                k.f15467a.execute(new Runnable() { // from class: com.netease.nimlib.mixpush.l.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnonymousClass2.this.f15476a.tryAcquire(30L, TimeUnit.SECONDS);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        AnonymousClass2.this.f15477b.updatePushToken(aVar.getTokenName(), aVar.getToken(), new com.netease.nimlib.plugin.b() { // from class: com.netease.nimlib.mixpush.l.2.1.1
                            @Override // com.netease.nimlib.plugin.b
                            public void a(com.netease.nimlib.biz.e.a aVar2) {
                                com.netease.nimlib.log.b.n("commit mix push token on result");
                                AnonymousClass2.this.f15476a.release();
                                if (aVar2.n()) {
                                    com.netease.nimlib.mixpush.b.a.a(aVar);
                                    com.netease.nimlib.biz.l.a(true);
                                    com.netease.nimlib.log.b.n("enable mix push success");
                                } else {
                                    com.netease.nimlib.log.b.n("enable mix push failed, error code=" + aVar2.r());
                                }
                                l.this.a(aVar2.r());
                            }
                        });
                    }
                });
            }
        }
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f15487a = new l();
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f15488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.netease.nimlib.i.l f15489b;

        public b(boolean z, com.netease.nimlib.i.l lVar) {
            this.f15488a = z;
            this.f15489b = lVar;
        }
    }

    l() {
    }

    private void b() {
        d().post(new Runnable() { // from class: com.netease.nimlib.mixpush.l.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (l.this) {
                    if (l.this.f15474c == null && !l.this.f15473b.isEmpty()) {
                        l lVar = l.this;
                        lVar.f15474c = (b) lVar.f15473b.poll();
                        l.this.c();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void c() {
        if (this.f15474c == null) {
            com.netease.nimlib.log.c.b.a.e("MixPushSwitchManager", "runTask but runningTask is null");
            return;
        }
        final IQChatInteract iQChatInteract = (IQChatInteract) com.netease.nimlib.plugin.interact.b.a().a(IQChatInteract.class);
        if (iQChatInteract == null) {
            com.netease.nimlib.log.b.n("runTask but no plugin qchat dependencies");
            a(2);
            return;
        }
        if (iQChatInteract.getStatus() != StatusCode.LOGINED) {
            com.netease.nimlib.log.b.n(this.f15474c.f15488a ? cj.q : "disable mix push failed, reason: offline");
            a(1);
            return;
        }
        final Semaphore semaphore = new Semaphore(1);
        int iB = k.b();
        if (this.f15474c.f15488a) {
            com.netease.nimlib.log.b.p("enable mix push begin...");
            if (iB == 0) {
                com.netease.nimlib.log.b.n("enable mix push failed, reason: unsupport");
                a(2);
            } else {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(semaphore, iQChatInteract);
                this.d = new Runnable() { // from class: com.netease.nimlib.mixpush.l.3
                    @Override // java.lang.Runnable
                    public void run() {
                        com.netease.nimlib.log.b.n("enable mix push time out");
                        l.this.a(8);
                    }
                };
                d().postDelayed(this.d, 30000L);
                MixPushConfig mixPushConfig = com.netease.nimlib.c.f().mixPushConfig;
                Context contextB = com.netease.nimlib.c.b();
                if (mixPushConfig == null || !mixPushConfig.autoSelectPushType) {
                    com.netease.nimlib.mixpush.c.d.a(contextB, iB, anonymousClass2);
                } else {
                    com.netease.nimlib.mixpush.c.d.a(contextB, anonymousClass2);
                }
            }
        } else {
            com.netease.nimlib.log.b.p("disable mix push begin...");
            final com.netease.nimlib.mixpush.b.a aVar = new com.netease.nimlib.mixpush.b.a(iB, com.netease.nimlib.mixpush.b.c(iB), "");
            k.f15467a.execute(new Runnable() { // from class: com.netease.nimlib.mixpush.l.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        semaphore.tryAcquire(30L, TimeUnit.SECONDS);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    iQChatInteract.updatePushToken(aVar.getTokenName(), aVar.getToken(), new com.netease.nimlib.plugin.b() { // from class: com.netease.nimlib.mixpush.l.4.1
                        @Override // com.netease.nimlib.plugin.b
                        public void a(com.netease.nimlib.biz.e.a aVar2) {
                            semaphore.release();
                            com.netease.nimlib.log.b.n("commit mix push token on result");
                            if (aVar2.n()) {
                                com.netease.nimlib.mixpush.b.a.a(null);
                                com.netease.nimlib.biz.l.a(false);
                                k.c();
                                com.netease.nimlib.log.b.n("disable mix push success");
                            } else {
                                com.netease.nimlib.log.b.n("disable mix push failed, error code=" + aVar2.r());
                            }
                            l.this.a(aVar2.r());
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Handler d() {
        if (this.f15472a == null) {
            this.f15472a = com.netease.nimlib.c.b.a.b(com.netease.nimlib.c.b());
        }
        return this.f15472a;
    }

    void a(boolean z, com.netease.nimlib.i.l lVar) {
        this.f15473b.offer(new b(z, lVar));
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(int i) {
        b bVar = this.f15474c;
        if (bVar == null) {
            com.netease.nimlib.log.c.b.a.e("MixPushSwitchManager", "replyTask but runningTask is null");
            return;
        }
        this.d = null;
        com.netease.nimlib.i.l lVar = bVar.f15489b;
        if (lVar != null) {
            lVar.a(i).o();
            com.netease.nimlib.log.b.p(this.f15474c.f15488a ? cj.q : "disable mix push end");
        } else {
            com.netease.nimlib.log.b.n("runningTask with null: " + String.format("[%s, %s]", Boolean.valueOf(this.f15474c.f15488a), this.f15474c.f15489b));
        }
        this.f15474c = null;
        b();
    }

    static l a() {
        return a.f15487a;
    }
}
