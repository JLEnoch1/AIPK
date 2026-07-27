package com.netease.nimlib.qchat;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.netease.nimlib.app.AppForegroundWatcherCompat;
import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.biz.g;
import com.netease.nimlib.o.p;
import com.netease.nimlib.push.b.a;
import com.netease.nimlib.push.b.b;
import com.netease.nimlib.qchat.c.c;
import com.netease.nimlib.qchat.d.b.cy;
import com.netease.nimlib.qchat.d.c.bz;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.auth.AuthServiceObserver;
import com.netease.nimlib.sdk.qchat.param.QChatLoginParam;
import com.netease.nimlib.sdk.qchat.result.QChatLoginResult;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public class e extends com.netease.nimlib.qchat.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f16477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.b.a f16478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f16479c = new c();
    private com.netease.nimlib.qchat.f.c d = new com.netease.nimlib.qchat.f.c();
    private l e = new l();
    private com.netease.nimlib.c.b.b f = new com.netease.nimlib.c.b.b("QChatCore-MISC", com.netease.nimlib.c.b.b.f14874c, false);
    private com.netease.nimlib.qchat.c.c g = new com.netease.nimlib.qchat.c.c(new c.a() { // from class: com.netease.nimlib.qchat.e.1
        @Override // com.netease.nimlib.qchat.c.c.a
        public void a(final int i) {
            e.this.f.execute(new Runnable() { // from class: com.netease.nimlib.qchat.e.1.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        e.this.a(i, true);
                    } catch (Throwable th) {
                        com.netease.nimlib.log.b.h("handle connection change error, e=" + th.getMessage());
                    }
                }
            });
        }

        @Override // com.netease.nimlib.qchat.c.c.a
        public void b(final int i) {
            e.this.f.execute(new Runnable() { // from class: com.netease.nimlib.qchat.e.1.2
                @Override // java.lang.Runnable
                public void run() {
                    e.this.f16479c.a(i);
                }
            });
        }

        @Override // com.netease.nimlib.qchat.c.c.a
        public void a(a.C0543a c0543a) {
            if (e.k().l()) {
                return;
            }
            com.netease.nimlib.biz.g.b().a(c0543a, "Default_QChat_Id");
            com.netease.nimlib.qchat.d.c cVarA = e.this.e.a("Default_QChat_Id");
            if (cVarA != null) {
                cVarA.a(c0543a);
            }
        }
    });
    private g.c h = new g.c() { // from class: com.netease.nimlib.qchat.e.4
        @Override // com.netease.nimlib.biz.g.c
        public void a(a.C0543a c0543a) {
            e.this.a(c0543a);
        }
    };
    private Observer<StatusCode> i = new Observer<StatusCode>() { // from class: com.netease.nimlib.qchat.e.5
        @Override // com.netease.nimlib.sdk.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onEvent(StatusCode statusCode) {
            if (statusCode == StatusCode.LOGINED) {
                e.this.n();
            } else if (statusCode == StatusCode.NET_BROKEN) {
                e.this.m();
            } else {
                statusCode.wontAutoLogin();
            }
        }
    };
    private AppForegroundWatcherCompat.a j;

    /* JADX INFO: renamed from: com.netease.nimlib.qchat.e$7, reason: invalid class name */
    static /* synthetic */ class AnonymousClass7 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16492a;

        static {
            int[] iArr = new int[b.a.values().length];
            f16492a = iArr;
            try {
                iArr[b.a.NETWORK_AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f16493a = new e();
    }

    public static com.netease.nimlib.qchat.a j() {
        return com.netease.nimlib.c.n() ? f.f() : k();
    }

    public static e k() {
        return a.f16493a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l() {
        return !b.a().d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        this.g.b();
        a(0, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        b.a().r();
        this.g.a();
    }

    private void o() {
        com.netease.nimlib.push.b.a aVar = this.f16478b;
        if (aVar != null) {
            aVar.d();
            this.f16478b = null;
            com.netease.nimlib.log.b.h("stop connectivity watcher in INDEPENDENT mode");
        }
    }

    void g() {
        if (this.f16478b == null) {
            com.netease.nimlib.push.b.a aVar = new com.netease.nimlib.push.b.a(com.netease.nimlib.c.b(), new a.InterfaceC0569a() { // from class: g35
                @Override // com.netease.nimlib.push.b.a.InterfaceC0569a
                public final void onNetworkEvent(b.a aVar2) {
                    this.f21437a.a(aVar2);
                }
            });
            this.f16478b = aVar;
            aVar.c();
            com.netease.nimlib.log.b.h("start connectivity watcher in INDEPENDENT mode");
        }
    }

    public boolean h() {
        com.netease.nimlib.push.b.a aVar = this.f16478b;
        return aVar != null ? aVar.a() : p.b(com.netease.nimlib.c.b());
    }

    public void i() {
        this.f16479c.a(b.a().m());
    }

    private void c(boolean z) {
        d(false);
        this.d.h();
        this.f16479c.g();
        Runnable runnableS = b.a().s();
        if (runnableS != null) {
            this.f16477a.removeCallbacks(runnableS);
        }
        b.a().c();
        d.a().c();
        QChatLoginParam qChatLoginParamL = b.a().l();
        if (com.netease.nimlib.qchat.a.a.a().b() && (qChatLoginParamL == null || !TextUtils.equals(qChatLoginParamL.getAccount(), com.netease.nimlib.qchat.a.a.a().e()))) {
            this.f16479c.e();
        }
        this.g.c();
        if (z) {
            return;
        }
        com.netease.nimlib.log.b.h("stopConnectivityWatcher");
        o();
    }

    @Override // com.netease.nimlib.qchat.a
    public boolean b(com.netease.nimlib.biz.d.a aVar) {
        return a(new com.netease.nimlib.qchat.f.b(aVar));
    }

    @Override // com.netease.nimlib.qchat.a
    public void d() {
        this.f16479c.a();
        this.d.b();
        this.e.b();
        e();
        a(false);
        d(false);
        this.f16477a = null;
        this.f.b();
        com.netease.nimlib.log.b.h("qchat shutdown");
    }

    void e() {
        c(false);
    }

    public void f() {
        com.netease.nimlib.log.b.h("onLoginReadyToRelogin from plugin");
        n();
    }

    @Override // com.netease.nimlib.qchat.a
    public void a(Context context) {
        this.f16477a = com.netease.nimlib.c.b.a.b(context);
        this.f.a();
        this.f16479c.a(context, this.g);
        this.d.a();
        this.e.a();
        a(true);
        d(true);
        com.netease.nimlib.log.b.h("qchat startup");
    }

    @Override // com.netease.nimlib.biz.c.h
    public boolean b(com.netease.nimlib.biz.e.a aVar) {
        return this.d.b(aVar);
    }

    void b(boolean z) {
        this.f16479c.a(z);
        if (b.a().f() == StatusCode.LOGINED) {
            j().b(new cy(!z, 0));
        }
    }

    private void d(boolean z) {
        if (com.netease.nimlib.c.n()) {
            com.netease.nimlib.log.c.b.a.d("QChatCore", "ignore Status in v2 mode");
        } else {
            ((AuthServiceObserver) NIMClient.getService(AuthServiceObserver.class)).observeOnlineStatus(this.i, z);
        }
    }

    public void a(com.netease.nimlib.i.l lVar, QChatLoginParam qChatLoginParam) {
        if (qChatLoginParam != null && qChatLoginParam.isValid()) {
            if (b.a().d()) {
                com.netease.nimlib.log.b.h("reset qchat before enter");
                c(true);
            }
            this.f16479c.a(qChatLoginParam, lVar);
            return;
        }
        throw new IllegalArgumentException("QChatLoginParam is invalid!");
    }

    @Override // com.netease.nimlib.qchat.a
    public boolean c(com.netease.nimlib.biz.d.a aVar) {
        if (a(aVar)) {
            return true;
        }
        a(a.C0543a.a(aVar.i(), 1000));
        return false;
    }

    public void a(bz bzVar) {
        this.f16479c.a(bzVar);
    }

    void a(int i, StatusCode statusCode, bz bzVar) {
        long jNextInt;
        final com.netease.nimlib.i.l lVarI = b.a().i();
        if (com.netease.nimlib.c.f().qchatAutoSubscribe) {
            c(new com.netease.nimlib.qchat.d.b.j());
        }
        if (lVarI == null) {
            c();
            b();
            a();
            return;
        }
        if (b.a().h()) {
            return;
        }
        if (((i != 415 && i != 408) || lVarI.q() <= 0) && ((i != 399 && i != 398) || lVarI.q() < 0)) {
            com.netease.nimlib.log.b.h(String.format("reply enter qchat result, code %s status %s", Integer.valueOf(i), statusCode));
            if (i == 200) {
                lVarI.a(i).a(new QChatLoginResult(bzVar.a(), bzVar.b())).o();
            } else {
                lVarI.a(i).o();
            }
            b.a().j();
            return;
        }
        if (i == 398) {
            jNextInt = ((long) new Random().nextInt(10000)) + PushUIConfig.dismissTime;
            com.netease.nimlib.log.b.g(String.format("enter qchat with %s, reconnectDelay is %s", Integer.valueOf(i), Long.valueOf(jNextInt)));
        } else {
            if (i == 399) {
                com.netease.nimlib.qchat.c.b.a().e();
            }
            jNextInt = 100;
        }
        final QChatLoginParam qChatLoginParamL = b.a().l();
        b.a().g();
        this.f16477a.postDelayed(new Runnable() { // from class: com.netease.nimlib.qchat.e.2
            @Override // java.lang.Runnable
            public void run() {
                com.netease.nimlib.log.b.h("retry enter qchat");
                try {
                    e.this.a(lVarI, qChatLoginParamL);
                } catch (Throwable th) {
                    lVarI.a(th).o();
                    b.a().j();
                }
            }
        }, jNextInt);
    }

    @Override // com.netease.nimlib.qchat.a
    public com.netease.nimlib.biz.d.a c(com.netease.nimlib.biz.e.a aVar) {
        return this.d.c(aVar);
    }

    @Override // com.netease.nimlib.qchat.a
    public void a(com.netease.nimlib.qchat.d.c.k kVar) {
        e();
        com.netease.nimlib.log.b.g(String.format("on qchat kick out: %s", kVar));
    }

    public void a(com.netease.nimlib.i.l lVar) {
        if (!b.a().d()) {
            com.netease.nimlib.log.b.h("logout qchat return, as cache is empty");
            if (lVar != null) {
                lVar.a(200).o();
                return;
            }
            return;
        }
        com.netease.nimlib.log.b.h("logout qchat");
        Runnable runnableS = b.a().s();
        if (runnableS != null) {
            this.f16477a.removeCallbacks(runnableS);
        }
        Runnable runnable = new Runnable() { // from class: com.netease.nimlib.qchat.e.3
            @Override // java.lang.Runnable
            public void run() {
                com.netease.nimlib.log.b.h("on logout qchat timeout");
                e.this.a(TTAdConstant.INTERACTION_TYPE_CODE);
            }
        };
        b.a().a(runnable);
        b.a().b(lVar);
        this.f16479c.f();
        this.f16477a.postDelayed(runnable, PushUIConfig.dismissTime);
    }

    @Override // com.netease.nimlib.qchat.a
    public void a(int i) {
        com.netease.nimlib.log.b.h("on logout qchat");
        c(false);
        com.netease.nimlib.i.l lVarK = b.a().k();
        if (lVarK != null) {
            lVarK.a(i).o();
            b.a().j();
            k.a(new com.netease.nimlib.qchat.b.h(StatusCode.LOGOUT));
        }
    }

    void a(StatusCode statusCode, StatusCode statusCode2) {
        if ((statusCode2 == StatusCode.CONNECTING || statusCode2 == StatusCode.LOGINING) && statusCode == StatusCode.LOGINED) {
            return;
        }
        if (statusCode2 != statusCode && statusCode == StatusCode.LOGINED) {
            this.d.f();
        } else if (statusCode2 != statusCode && statusCode2 == StatusCode.LOGINED) {
            this.d.g();
            this.f16479c.d();
        }
        k.a(new com.netease.nimlib.qchat.b.h(statusCode2));
    }

    @Override // com.netease.nimlib.qchat.a
    public boolean a(long j, com.netease.nimlib.biz.d.a aVar) {
        return a(new com.netease.nimlib.qchat.f.b(String.valueOf(j), aVar));
    }

    @Override // com.netease.nimlib.qchat.a
    boolean a(com.netease.nimlib.biz.d.a aVar) {
        if (!com.netease.nimlib.biz.g.b().a(aVar, "Default_QChat_Id", this.h)) {
            return true;
        }
        try {
            this.g.a(new com.netease.nimlib.ipc.a.d(aVar));
            return true;
        } catch (Exception e) {
            com.netease.nimlib.log.b.c("send qchat request exception " + e, e);
            return false;
        }
    }

    @Override // com.netease.nimlib.qchat.a
    public boolean a(com.netease.nimlib.qchat.f.b bVar) {
        if (bVar == null) {
            return false;
        }
        com.netease.nimlib.biz.d.a aVarB = bVar.b();
        aVarB.i().a(m.a());
        boolean z = b.a().f() == StatusCode.LOGINED;
        boolean zA = bVar.e() > 0 ? this.d.a(bVar) : z;
        if (z && !j().a(aVarB)) {
            bVar.a(1000);
        }
        if (!zA) {
            bVar.a(TTAdConstant.VIDEO_COVER_URL_CODE);
        }
        return zA;
    }

    @Override // com.netease.nimlib.biz.c.h
    public boolean a(com.netease.nimlib.biz.e.a aVar) {
        return this.d.a(aVar);
    }

    @Override // com.netease.nimlib.qchat.a
    public void a(a.C0543a c0543a) {
        com.netease.nimlib.qchat.d.c cVarA = this.e.a("Default_QChat_Id");
        if (cVarA != null) {
            cVarA.a(c0543a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, boolean z) {
        if (i != 0) {
            if (i != 2) {
                return;
            }
            com.netease.nimlib.log.b.h("on qchat link CONNECTED");
            this.f16479c.b();
            return;
        }
        if (z) {
            com.netease.nimlib.log.b.h("on qchat connection broken as link DISCONNECTED");
        } else {
            com.netease.nimlib.log.b.h("on qchat connection broken as system network UNAVAILABLE");
        }
        this.f16479c.c();
    }

    protected void a(boolean z) {
        if (z) {
            if (this.j == null) {
                this.j = new AppForegroundWatcherCompat.a() { // from class: com.netease.nimlib.qchat.e.6
                    @Override // com.netease.nimlib.app.AppForegroundWatcherCompat.a
                    public void a() {
                        e.k().b(true);
                    }

                    @Override // com.netease.nimlib.app.AppForegroundWatcherCompat.a
                    public void b() {
                        e.k().b(false);
                    }
                };
            }
            AppForegroundWatcherCompat.a(this.j);
            return;
        }
        AppForegroundWatcherCompat.b(this.j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(b.a aVar) {
        if (AnonymousClass7.f16492a[aVar.ordinal()] != 1) {
            return;
        }
        n();
    }
}
