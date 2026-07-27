package com.netease.nimlib.qchat;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.o.p;
import com.netease.nimlib.push.b;
import com.netease.nimlib.qchat.d.b.bw;
import com.netease.nimlib.qchat.d.b.bx;
import com.netease.nimlib.qchat.d.c.bz;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.qchat.param.QChatLoginParam;

/* JADX INFO: loaded from: classes4.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f16204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.qchat.c.c f16205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f16206c;
    private a d;

    /* JADX INFO: Access modifiers changed from: private */
    static class a extends b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private bw f16207a;

        a(bw bwVar) {
            this.f16207a = bwVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strC = com.netease.nimlib.qchat.c.b.a().c();
            if (TextUtils.isEmpty(strC)) {
                com.netease.nimlib.log.b.t(String.format("AuthTimeoutRunnable traceTask linkAddress == null", new Object[0]));
            } else {
                com.netease.nimlib.net.trace.a.c().a(strC, "Default_QChat_Id");
            }
            if (b.a().f() == StatusCode.LOGINING) {
                com.netease.nimlib.log.b.h("qchat login request timeout");
                e.j().a(a.C0543a.a(this.f16207a.i(), TTAdConstant.INTERACTION_TYPE_CODE));
                com.netease.nimlib.qchat.c.b.a().d();
            }
        }
    }

    c() {
    }

    private void c(int i) {
        if (b.a().o()) {
            return;
        }
        boolean zA = com.netease.nimlib.qchat.c.a.a(i);
        com.netease.nimlib.log.b.h("check and reconnect, resCode=" + i + ", needReconnect=" + zA);
        com.netease.nimlib.qchat.f.a aVarP = b.a().p();
        if (aVarP == null) {
            com.netease.nimlib.log.b.h("unable to check and reconnect! as task is not exist!");
            return;
        }
        if (zA) {
            if (aVarP.c()) {
                return;
            }
            com.netease.nimlib.log.b.h("qchat reconnect failed");
        } else {
            aVarP.b();
            com.netease.nimlib.log.b.h("cancel qchat auto reconnect, as resCode=" + i);
        }
    }

    void a(Context context, com.netease.nimlib.qchat.c.c cVar) {
        this.f16204a = context;
        this.f16205b = cVar;
        this.f16206c = com.netease.nimlib.c.b.a.b(context);
    }

    void b() {
        QChatLoginParam qChatLoginParamL = b.a().l();
        if (qChatLoginParamL == null || !qChatLoginParamL.isValid()) {
            return;
        }
        a(qChatLoginParamL);
    }

    synchronized void d() {
        QChatLoginParam qChatLoginParamL = b.a().l();
        if (qChatLoginParamL == null) {
            return;
        }
        b(qChatLoginParamL.getAccount());
    }

    synchronized void e() {
        com.netease.nimlib.qchat.a.a.a().c();
    }

    public void f() {
        bx bxVar = new bx();
        bxVar.i().a(m.a());
        e.j().a(bxVar);
    }

    a g() {
        Handler handler;
        a aVar = this.d;
        if (aVar != null && (handler = this.f16206c) != null) {
            handler.removeCallbacks(aVar);
        }
        return aVar;
    }

    private void b(StatusCode statusCode) {
        com.netease.nimlib.log.b.h("on login qchat failed, as link DISCONNECTED");
        a(TTAdConstant.VIDEO_COVER_URL_CODE, statusCode, null);
        a(statusCode);
        e.k().e();
    }

    public void a() {
        e();
        this.f16205b = null;
        this.f16206c = null;
    }

    public void a(QChatLoginParam qChatLoginParam, com.netease.nimlib.i.l lVar) {
        com.netease.nimlib.log.b.h("login qchat");
        b.a().a(lVar);
        b.a().e();
        b.a().a(this.f16206c);
        b.a().a(true);
        b.a().a(qChatLoginParam);
        a(qChatLoginParam.getAppKey());
    }

    void b(int i) {
        b.a().a(i);
        com.netease.nimlib.log.b.h("on save login qchat error code, code=" + i);
    }

    public static void b(String str) {
        if (TextUtils.isEmpty(str) || com.netease.nimlib.qchat.a.a.a().b() || !com.netease.nimlib.c.f().enabledQChatMessageCache) {
            return;
        }
        synchronized (com.netease.nimlib.qchat.a.a.a()) {
            com.netease.nimlib.log.c.b.a.N("before open database");
            com.netease.nimlib.log.c.b.a.N("open database result = " + com.netease.nimlib.qchat.a.a.a().a(com.netease.nimlib.c.b(), str));
        }
    }

    void c() {
        com.netease.nimlib.qchat.f.a aVarP;
        if (b.a().d()) {
            boolean zC = p.c(this.f16204a);
            if (zC) {
                String strC = com.netease.nimlib.qchat.c.b.a().c();
                if (TextUtils.isEmpty(strC)) {
                    com.netease.nimlib.log.b.t(String.format("onConnectionBroken traceTask linkAddress == null", new Object[0]));
                } else {
                    com.netease.nimlib.net.trace.a.c().b(strC, "Default_QChat_Id");
                }
            }
            StatusCode statusCodeF = b.a().f();
            StatusCode statusCode = zC ? StatusCode.UNLOGIN : StatusCode.NET_BROKEN;
            if ((statusCodeF == StatusCode.CONNECTING || statusCodeF == StatusCode.LOGINING) && statusCode.shouldReLogin() && b.a().o()) {
                b(statusCode);
                return;
            }
            b(TTAdConstant.VIDEO_COVER_URL_CODE);
            a(statusCode);
            if (!com.netease.nimlib.qchat.c.a.a(TTAdConstant.VIDEO_COVER_URL_CODE) || (aVarP = b.a().p()) == null) {
                return;
            }
            aVarP.c();
        }
    }

    void a(String str) {
        if (this.f16205b == null) {
            com.netease.nimlib.log.c.b.a.d("QChatAuthManager", "should call startup before connect");
        } else {
            a(StatusCode.CONNECTING);
            this.f16205b.a(str);
        }
    }

    private void a(QChatLoginParam qChatLoginParam) {
        a(StatusCode.LOGINING);
        bw bwVar = new bw(com.netease.nimlib.qchat.c.a.a(qChatLoginParam));
        bwVar.i().a(m.a());
        e.j().a(bwVar);
        a(bwVar);
    }

    void a(bz bzVar) {
        com.netease.nimlib.log.b.h("on login qchat response, resCode=" + bzVar.r());
        StatusCode statusCodeF = b.a().f();
        if (statusCodeF == null || statusCodeF != StatusCode.LOGINING) {
            return;
        }
        g();
        if (bzVar.n()) {
            e.k().g();
            b.a().a(false);
            b.a().q();
            d();
            d.a().d();
        }
        StatusCode statusCodeStatusOfResCode = StatusCode.statusOfResCode(bzVar.r());
        a(bzVar.r(), statusCodeStatusOfResCode, bzVar);
        a(statusCodeStatusOfResCode);
        if (b.a().o()) {
            e.k().e();
        } else {
            c(bzVar.r());
        }
    }

    void a(int i) {
        if (i == 408) {
            com.netease.nimlib.log.b.h("on login qchat failed, as get ip address timeout 408");
        } else {
            com.netease.nimlib.log.b.h("on login qchat failed, as get ip address failed, resCode=" + i);
        }
        if (b.a().f() != StatusCode.CONNECTING) {
            return;
        }
        StatusCode statusCode = StatusCode.UNLOGIN;
        a(i, statusCode, null);
        a(statusCode);
        if (b.a().o()) {
            e.k().e();
        } else {
            c(i);
        }
    }

    private void a(int i, StatusCode statusCode, bz bzVar) {
        b(i);
        e.k().a(i, statusCode, bzVar);
    }

    private boolean a(StatusCode statusCode) {
        StatusCode statusCodeF = b.a().f();
        if (statusCodeF != null && statusCodeF == statusCode) {
            return false;
        }
        com.netease.nimlib.log.b.h("qchat  status changed to " + statusCode);
        b.a().a(statusCode);
        e.k().a(statusCodeF, statusCode);
        return true;
    }

    void a(boolean z) {
        com.netease.nimlib.qchat.f.a aVarP;
        if (z && com.netease.nimlib.l.d() && com.netease.nimlib.qchat.c.a.a(TTAdConstant.VIDEO_COVER_URL_CODE) && (aVarP = b.a().p()) != null) {
            aVarP.c();
        }
    }

    private void a(bw bwVar) {
        g();
        this.d = new a(bwVar);
        com.netease.nimlib.log.b.h("send login qchat request, set timeout=" + this.d.b());
        this.d.a();
        Handler handler = this.f16206c;
        if (handler != null) {
            handler.postDelayed(this.d, r0.b());
        }
    }
}
