package com.netease.nimlib.n;

import android.os.Handler;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.auth.LoginInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.n.e.e f15633b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f15632a = com.netease.nimlib.c.b.a.c().a("event_thread");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile long f15634c = 0;
    private boolean d = false;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final l f15635a = new l();
    }

    public static l a() {
        return a.f15635a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(LoginInfo loginInfo, boolean z, boolean z2, boolean z3) {
        try {
            com.netease.nimlib.n.e.e eVar = new com.netease.nimlib.n.e.e();
            eVar.a(com.netease.nimlib.c.n());
            boolean zA = com.netease.nimlib.n.f.a.a();
            this.d = zA;
            eVar.b(zA);
            eVar.a(loginInfo.getAccount());
            eVar.c(z ? "auto_login" : "manual_login");
            eVar.d((!z || z2) ? null : w.b());
            eVar.a(a(this.d));
            eVar.d(z3);
            this.f15633b = eVar;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("PushLoginEventManager", "startTrackLoginEvent Exception", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(com.netease.nimlib.n.c.i iVar) {
        try {
            com.netease.nimlib.n.e.e eVar = this.f15633b;
            if (eVar != null) {
                com.netease.nimlib.apm.a.a(eVar, iVar);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("PushLoginEventManager", "linkExtension Exception", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(com.netease.nimlib.n.c.i iVar) {
        try {
            com.netease.nimlib.n.e.e eVar = this.f15633b;
            if (eVar != null) {
                com.netease.nimlib.apm.a.a(eVar, iVar);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("PushLoginEventManager", "lbsExtension Exception", th);
        }
    }

    public void a(final LoginInfo loginInfo, final boolean z, final boolean z2, final boolean z3) {
        if (loginInfo == null) {
            return;
        }
        this.f15632a.post(new Runnable() { // from class: ub5
            @Override // java.lang.Runnable
            public final void run() {
                this.f26754a.b(loginInfo, z, z2, z3);
            }
        });
    }

    public void a(final com.netease.nimlib.n.c.i iVar) {
        if (iVar == null) {
            return;
        }
        this.f15632a.post(new Runnable() { // from class: wb5
            @Override // java.lang.Runnable
            public final void run() {
                this.f27366a.d(iVar);
            }
        });
    }

    public void a(int i, com.netease.nimlib.n.b.e eVar) {
        String string = null;
        if (eVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("disconnect_reason", eVar.a());
                string = jSONObject.toString();
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("PushLoginEventManager", "loginBreak json Exception", th);
            }
        }
        a(i, string);
    }

    public void c() {
        a(com.netease.nimlib.v2.f.b((byte) 26), "login request 30s timeout");
    }

    public void a(com.netease.nimlib.push.packet.a aVar) {
        if (aVar == null) {
            return;
        }
        a(aVar.m(), aVar.m() == 200 ? "login response success" : "login response error");
    }

    public void a(final int i, final String str) {
        this.f15632a.post(new Runnable() { // from class: vb5
            @Override // java.lang.Runnable
            public final void run() {
                this.f27048a.b(i, str);
            }
        });
    }

    private long a(boolean z) {
        return com.netease.nimlib.n.f.a.a(z);
    }

    public void b(final com.netease.nimlib.n.c.i iVar) {
        if (iVar == null) {
            return;
        }
        this.f15632a.post(new Runnable() { // from class: xb5
            @Override // java.lang.Runnable
            public final void run() {
                this.f27719a.c(iVar);
            }
        });
    }

    public void b() {
        this.f15634c = a(this.d);
        com.netease.nimlib.log.b.G("startCheckRealLogin currentLoginStartTime = " + this.f15634c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i, String str) {
        com.netease.nimlib.n.e.e eVar = this.f15633b;
        this.f15633b = null;
        boolean z = i == 200;
        if (eVar != null) {
            try {
                com.netease.nimlib.n.c.i iVarG = com.netease.nimlib.n.c.i.g();
                iVarG.a(z);
                iVarG.a(i);
                iVarG.d(str);
                iVarG.b("protocol");
                if (com.netease.nimlib.c.n()) {
                    iVarG.c("26_2");
                } else {
                    iVarG.c("2_2");
                }
                iVarG.a(this.f15634c);
                iVarG.b(a(this.d));
                com.netease.nimlib.apm.a.a(eVar, iVarG);
                eVar.c(z);
                long jA = a(eVar.b());
                eVar.b(jA);
                com.netease.nimlib.log.b.G("loginEnd stopTime = " + jA);
                com.netease.nimlib.ipc.e.a(eVar);
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("PushLoginEventManager", "loginEnd Exception,code=" + i + ",description=" + str, th);
            }
        }
    }
}
