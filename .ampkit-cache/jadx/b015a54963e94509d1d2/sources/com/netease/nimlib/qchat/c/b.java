package com.netease.nimlib.qchat.c;

import com.netease.nimlib.biz.i;
import com.netease.nimlib.sdk.qchat.param.QChatLoginParam;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static b f16208c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.netease.nimlib.push.net.lbs.d f16209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16210b;

    public interface a {
        void onGetQChatToken(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.netease.nimlib.qchat.c.b$b, reason: collision with other inner class name */
    static class C0572b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        a f16213a;

        private C0572b() {
        }
    }

    private b() {
    }

    public synchronized com.netease.nimlib.push.net.lbs.b b() {
        com.netease.nimlib.push.net.lbs.d dVar = this.f16209a;
        if (dVar == null) {
            return null;
        }
        String strB = dVar.b();
        this.f16210b = strB;
        return new com.netease.nimlib.push.net.lbs.b(strB);
    }

    public synchronized String c() {
        return this.f16210b;
    }

    public synchronized void d() {
        com.netease.nimlib.push.net.lbs.d dVar = this.f16209a;
        if (dVar != null) {
            dVar.a();
        }
    }

    public synchronized void e() {
        this.f16209a = null;
    }

    public static b a() {
        return f16208c;
    }

    public void a(a aVar) {
        final C0572b c0572b = new C0572b();
        c0572b.f16213a = aVar;
        int iA = com.netease.nimlib.c.h().a() / 1000;
        if (iA < 15) {
            iA = 15;
        }
        final QChatLoginParam qChatLoginParamL = com.netease.nimlib.qchat.b.a().l();
        if (qChatLoginParamL == null) {
            if (aVar != null) {
                aVar.onGetQChatToken(1001);
                return;
            }
            return;
        }
        if (qChatLoginParamL.getLoginCallback() != null) {
            com.netease.nimlib.c.b.a.c().b().post(new Runnable() { // from class: com.netease.nimlib.qchat.c.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16217a.a(qChatLoginParamL, c0572b);
                }
            });
        } else {
            i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.g.a(), new com.netease.nimlib.biz.g.a(0, iA)) { // from class: com.netease.nimlib.qchat.c.b.1
                @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                public void a(com.netease.nimlib.biz.e.a aVar2) {
                    b.this.a((com.netease.nimlib.biz.e.h.a) aVar2, c0572b);
                }
            });
        }
        com.netease.nimlib.log.b.h("send qchat token request, set timeout=" + (iA * 1000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(QChatLoginParam qChatLoginParam, C0572b c0572b) {
        a(a(qChatLoginParam), c0572b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.netease.nimlib.biz.e.h.a aVar, C0572b c0572b) {
        if (aVar.n()) {
            a(aVar.a());
        }
        c0572b.f16213a.onGetQChatToken(aVar.r());
        c0572b.f16213a = null;
    }

    private synchronized void a(List<String> list) {
        if (list != null) {
            if (list.size() != 0) {
                com.netease.nimlib.push.net.lbs.d dVar = new com.netease.nimlib.push.net.lbs.d("ServerDataKeyQChat", null, null, 3);
                dVar.a((String[]) list.toArray(new String[list.size()]));
                this.f16209a = dVar;
            }
        }
    }

    private com.netease.nimlib.biz.e.h.a a(QChatLoginParam qChatLoginParam) {
        com.netease.nimlib.biz.e.h.a aVar = new com.netease.nimlib.biz.e.h.a();
        com.netease.nimlib.push.packet.a aVar2 = new com.netease.nimlib.push.packet.a();
        aVar.a(aVar2);
        boolean z = true;
        try {
            List<String> qChatLinkAddresses = qChatLoginParam.getLoginCallback().getQChatLinkAddresses(qChatLoginParam.getAccount());
            if (qChatLinkAddresses != null && !qChatLinkAddresses.isEmpty()) {
                aVar.a(qChatLinkAddresses);
                com.netease.nimlib.log.b.h("get qchat token from app success, tokens are " + Arrays.toString(qChatLinkAddresses.toArray()));
                qChatLoginParam = null;
                z = false;
            } else {
                com.netease.nimlib.log.b.h("get qchat token from app failed, as get empty");
            }
        } catch (Throwable th) {
            th.printStackTrace();
            if (qChatLoginParam == null) {
                com.netease.nimlib.log.b.h("get qchat token from app exception, enter qchat data is null! Maybe the qchat has been reset before");
            } else {
                com.netease.nimlib.log.b.h("get qchat token from app exception, error=" + th.getMessage() + ", maybe the callback throws exception!");
            }
        }
        if (z) {
            aVar2.a(1001);
        }
        return aVar;
    }
}
