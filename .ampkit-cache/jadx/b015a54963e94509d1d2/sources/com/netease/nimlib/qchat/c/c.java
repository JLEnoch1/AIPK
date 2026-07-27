package com.netease.nimlib.qchat.c;

import android.os.SystemClock;
import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.l;
import com.netease.nimlib.push.net.d;
import com.netease.nimlib.qchat.c.b;
import com.netease.nimlib.sdk.ModeCode;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.netease.nimlib.push.net.d f16214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f16215b;

    public interface a {
        void a(int i);

        void a(a.C0543a c0543a);

        void b(int i);
    }

    public c(a aVar) {
        this.f16215b = aVar;
    }

    private d.a d() {
        return new d.a() { // from class: com.netease.nimlib.qchat.c.c.1
            @Override // com.netease.nimlib.push.net.d.a
            public void a() {
            }

            @Override // com.netease.nimlib.push.net.d.a
            public void a(int i, Throwable th) {
                if (c.this.f16215b != null) {
                    c.this.f16215b.a(i);
                }
                if (i == 2) {
                    b.a().e();
                }
            }

            @Override // com.netease.nimlib.push.net.d.a
            public void b() {
                b.a().d();
            }

            @Override // com.netease.nimlib.push.net.d.a
            public void a(a.C0543a c0543a) {
                com.netease.nimlib.push.packet.a aVar;
                if (c.this.f16215b != null) {
                    if (c0543a != null && (aVar = c0543a.f14604a) != null) {
                        aVar.a(SystemClock.elapsedRealtime());
                    }
                    c.this.f16215b.a(c0543a);
                }
            }
        };
    }

    public synchronized void b() {
        com.netease.nimlib.push.net.d dVar = this.f16214a;
        if (dVar != null) {
            dVar.c();
        }
    }

    public synchronized void c() {
        b();
        com.netease.nimlib.push.net.d dVar = this.f16214a;
        if (dVar != null) {
            dVar.f();
            this.f16214a = null;
            com.netease.nimlib.log.b.h("quit qchat link");
        }
    }

    public synchronized void a() {
        if (this.f16214a == null) {
            return;
        }
        String str = l.e() == ModeCode.IM ? "SDK logined" : "network available";
        if (this.f16214a.d()) {
            com.netease.nimlib.log.b.h("no need to reconnect qchat link after" + str + ", as link is always connected");
            return;
        }
        com.netease.nimlib.log.b.h("reconnect qchat link after " + str);
        this.f16214a.c();
        com.netease.nimlib.push.net.lbs.b bVarB = b.a().b();
        if (bVarB == null || !bVarB.a()) {
            b(com.netease.nimlib.qchat.b.a().m());
        } else {
            com.netease.nimlib.log.b.h("reconnect qchat link , address=" + bVarB.toString());
            this.f16214a.a(bVarB);
        }
    }

    private void b(final String str) {
        a aVar = this.f16215b;
        if (aVar != null) {
            aVar.a(1);
        }
        b.a().a(new b.a() { // from class: dv4
            @Override // com.netease.nimlib.qchat.c.b.a
            public final void onGetQChatToken(int i) {
                this.f20282a.a(str, i);
            }
        });
    }

    public synchronized boolean a(String str) {
        com.netease.nimlib.push.net.lbs.b bVarB = b.a().b();
        if (bVarB != null && bVarB.a()) {
            c();
            com.netease.nimlib.push.net.d dVar = new com.netease.nimlib.push.net.d(d(), d.b.QCHAT, "", str);
            this.f16214a = dVar;
            com.netease.nimlib.log.b.h("connect qchat link , address=" + bVarB.toString());
            return dVar.a(bVarB);
        }
        b(str);
        return true;
    }

    public synchronized void a(com.netease.nimlib.ipc.a.d dVar) {
        com.netease.nimlib.push.net.d dVarA = a(dVar.b());
        if (dVarA != null) {
            dVarA.a(dVar);
        } else {
            com.netease.nimlib.log.c.b.a.d("LM", "can not find link client to send");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, int i) {
        if (i == 200) {
            a(str);
            return;
        }
        com.netease.nimlib.log.b.h("request qchat link ip addresses failed, resCode=" + i);
        a aVar = this.f16215b;
        if (aVar != null) {
            aVar.b(i);
        }
    }

    private synchronized com.netease.nimlib.push.net.d a(com.netease.nimlib.push.packet.a aVar) {
        if ((aVar.j() != 24 || aVar.k() == 1) && aVar.j() != 25 && !com.netease.nimlib.qchat.d.b.a(aVar)) {
            return null;
        }
        return this.f16214a;
    }
}
