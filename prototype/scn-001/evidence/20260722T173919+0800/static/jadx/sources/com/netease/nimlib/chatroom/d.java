package com.netease.nimlib.chatroom;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.netease.nimlib.app.AppForegroundWatcherCompat;
import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.biz.g;
import com.netease.nimlib.chatroom.d;
import com.netease.nimlib.chatroom.n;
import com.netease.nimlib.o.f;
import com.netease.nimlib.push.b.a;
import com.netease.nimlib.push.b.b;
import com.netease.nimlib.sdk.ModeCode;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.auth.AuthServiceObserver;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomKickOutEvent;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomStatusChangeData;
import com.netease.nimlib.sdk.chatroom.model.EnterChatRoomData;
import com.netease.nimlib.sdk.chatroom.model.EnterChatRoomResultData;
import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.auth.V2NIMLoginDetailListener;
import com.netease.nimlib.sdk.v2.auth.V2NIMLoginListener;
import com.netease.nimlib.sdk.v2.auth.V2NIMLoginService;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMConnectStatus;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMDataSyncState;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMDataSyncType;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginClientChange;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginStatus;
import com.netease.nimlib.sdk.v2.auth.model.V2NIMKickedOfflineDetail;
import com.netease.nimlib.sdk.v2.auth.model.V2NIMLoginClient;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f14936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.b.a f14937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f14938c = new b();
    private j d = new j();
    private com.netease.nimlib.c.b.b e = new com.netease.nimlib.c.b.b("Response-Room", com.netease.nimlib.c.b.b.f14874c, false);
    private com.netease.nimlib.biz.c.h f;
    private com.netease.nimlib.chatroom.b.k g;
    private n h;
    private g.c i;
    private final Observer<StatusCode> j;
    private final V2NIMLoginListener k;
    private final V2NIMLoginDetailListener l;
    private AppForegroundWatcherCompat.a m;

    /* JADX INFO: renamed from: com.netease.nimlib.chatroom.d$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14941a;

        static {
            int[] iArr = new int[b.a.values().length];
            f14941a = iArr;
            try {
                iArr[b.a.NETWORK_AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f14958a = new d();
    }

    public d() {
        com.netease.nimlib.biz.c.h hVar = new com.netease.nimlib.biz.c.h() { // from class: com.netease.nimlib.chatroom.d.1
            @Override // com.netease.nimlib.biz.c.h
            public boolean a(com.netease.nimlib.biz.e.a aVar) {
                return d.e().b(aVar);
            }

            @Override // com.netease.nimlib.biz.c.h
            public boolean b(com.netease.nimlib.biz.e.a aVar) {
                return d.e().c(aVar);
            }
        };
        this.f = hVar;
        this.g = new com.netease.nimlib.chatroom.b.k(this.e, hVar);
        this.h = new n(new n.a() { // from class: com.netease.nimlib.chatroom.d.3
            @Override // com.netease.nimlib.chatroom.n.a
            public void a(final String str, final int i) {
                d.this.e.execute(new Runnable() { // from class: com.netease.nimlib.chatroom.d.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            d.this.a(str, i, true);
                        } catch (Throwable th) {
                            com.netease.nimlib.log.b.g("handle connection change error, e=" + th.getMessage());
                        }
                    }
                });
            }

            @Override // com.netease.nimlib.chatroom.n.a
            public void b(final String str, final int i) {
                d.this.e.execute(new Runnable() { // from class: com.netease.nimlib.chatroom.d.3.2
                    @Override // java.lang.Runnable
                    public void run() {
                        d.this.a(str, i);
                    }
                });
            }

            @Override // com.netease.nimlib.chatroom.n.a
            public void a(a.C0543a c0543a) {
                String strP = c0543a.f14604a.p();
                if (d.e().d(strP)) {
                    return;
                }
                com.netease.nimlib.biz.g.b().a(c0543a, strP);
                d.this.g.a(c0543a);
            }
        });
        this.i = new g.c() { // from class: com.netease.nimlib.chatroom.d.6
            @Override // com.netease.nimlib.biz.g.c
            public void a(a.C0543a c0543a) {
                d.this.a(c0543a);
            }
        };
        this.j = new Observer<StatusCode>() { // from class: com.netease.nimlib.chatroom.d.7
            @Override // com.netease.nimlib.sdk.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onEvent(StatusCode statusCode) {
                if (statusCode == StatusCode.LOGINED) {
                    d.this.i();
                } else if (statusCode == StatusCode.NET_BROKEN) {
                    d.this.h();
                } else {
                    statusCode.wontAutoLogin();
                }
            }
        };
        this.k = new V2NIMLoginListener() { // from class: com.netease.nimlib.chatroom.d.8
            @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginListener
            public void onKickedOffline(V2NIMKickedOfflineDetail v2NIMKickedOfflineDetail) {
            }

            @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginListener
            public void onLoginClientChanged(V2NIMLoginClientChange v2NIMLoginClientChange, List<V2NIMLoginClient> list) {
            }

            @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginListener
            public void onLoginFailed(V2NIMError v2NIMError) {
            }

            @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginListener
            public void onLoginStatus(V2NIMLoginStatus v2NIMLoginStatus) {
                if (v2NIMLoginStatus == V2NIMLoginStatus.V2NIM_LOGIN_STATUS_LOGINED) {
                    d.this.i();
                }
            }
        };
        this.l = new V2NIMLoginDetailListener() { // from class: com.netease.nimlib.chatroom.d.9
            @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginDetailListener
            public void onConnectFailed(V2NIMError v2NIMError) {
            }

            @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginDetailListener
            public void onConnectStatus(V2NIMConnectStatus v2NIMConnectStatus) {
                if (v2NIMConnectStatus != V2NIMConnectStatus.V2NIM_CONNECT_STATUS_CONNECTED) {
                    d.this.h();
                }
            }

            @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginDetailListener
            public void onDataSync(V2NIMDataSyncType v2NIMDataSyncType, V2NIMDataSyncState v2NIMDataSyncState, V2NIMError v2NIMError) {
            }

            @Override // com.netease.nimlib.sdk.v2.auth.V2NIMLoginDetailListener
            public void onDisconnected(V2NIMError v2NIMError) {
            }
        };
    }

    private void e(boolean z) {
        if (!z) {
            AppForegroundWatcherCompat.b(this.m);
            return;
        }
        if (this.m == null) {
            this.m = new AppForegroundWatcherCompat.a() { // from class: com.netease.nimlib.chatroom.d.10
                @Override // com.netease.nimlib.app.AppForegroundWatcherCompat.a
                public void a() {
                    d.e().b(true);
                }

                @Override // com.netease.nimlib.app.AppForegroundWatcherCompat.a
                public void b() {
                    d.e().b(false);
                }
            };
        }
        AppForegroundWatcherCompat.a(this.m);
    }

    private void f() {
        com.netease.nimlib.push.b.a aVar = this.f14937b;
        if (aVar != null) {
            aVar.d();
            this.f14937b = null;
            com.netease.nimlib.log.b.g("stop connectivity watcher in INDEPENDENT mode");
        }
    }

    private void g() {
        this.f14938c.b();
        Collection<Runnable> collectionE = c.a().e();
        if (collectionE != null && !collectionE.isEmpty()) {
            Iterator<Runnable> it = collectionE.iterator();
            while (it.hasNext()) {
                this.f14936a.removeCallbacks(it.next());
            }
        }
        c.a().b();
        com.netease.nimlib.chatroom.a.b.d().a();
        this.h.b();
        com.netease.nimlib.log.b.g("reset all chat room");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        this.h.a(false);
        Iterator<String> it = this.h.d().iterator();
        while (it.hasNext()) {
            a(it.next(), 0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        c.a().d();
        this.h.a();
    }

    void c() {
        if (this.f14937b == null) {
            com.netease.nimlib.push.b.a aVar = new com.netease.nimlib.push.b.a(com.netease.nimlib.c.b(), new a.InterfaceC0569a() { // from class: y05
                @Override // com.netease.nimlib.push.b.a.InterfaceC0569a
                public final void onNetworkEvent(b.a aVar2) {
                    this.f28259a.a(aVar2);
                }
            });
            this.f14937b = aVar;
            aVar.c();
            com.netease.nimlib.log.b.g("start connectivity watcher in INDEPENDENT mode");
        }
    }

    boolean d() {
        com.netease.nimlib.push.b.a aVar = this.f14937b;
        return aVar != null ? aVar.a() : com.netease.nimlib.o.p.b(com.netease.nimlib.c.b());
    }

    public int b() {
        return this.h.e();
    }

    void b(String str) {
        b(str, false);
    }

    private void b(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.d.c(str);
        this.f14938c.d(str);
        Runnable runnableT = c.a().t(str);
        if (runnableT != null) {
            this.f14936a.removeCallbacks(runnableT);
        }
        c.a().a(str);
        com.netease.nimlib.chatroom.a.b.d().b(str);
        this.h.a(str);
        if (z) {
            return;
        }
        com.netease.nimlib.log.b.g("reset chat room, room id=" + str);
        if (!c.a().l(str) || this.h.c()) {
            return;
        }
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(String str) {
        return (TextUtils.isEmpty(str) || c.a().c(str)) ? false : true;
    }

    public static d e() {
        return a.f14958a;
    }

    private void c(final boolean z) {
        List<String> listD = com.netease.nimlib.o.f.d(this.h.d(), new f.b() { // from class: zz4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return d.a(z, (String) obj);
            }
        });
        if (com.netease.nimlib.o.f.c((Collection) listD)) {
            return;
        }
        this.f14938c.a(listD);
        List<Runnable> listB = c.a().b(listD);
        if (listB != null && !listB.isEmpty()) {
            Iterator<Runnable> it = listB.iterator();
            while (it.hasNext()) {
                this.f14936a.removeCallbacks(it.next());
            }
        }
        c.a().a(listD);
        this.h.a(listD);
        StringBuilder sb = new StringBuilder();
        sb.append("reset ");
        sb.append(z ? "independent" : "dependent");
        sb.append("chat room");
        com.netease.nimlib.log.b.g(sb.toString());
    }

    private void d(boolean z) {
        if (!com.netease.nimlib.c.m()) {
            ((AuthServiceObserver) NIMClient.getService(AuthServiceObserver.class)).observeOnlineStatus(this.j, z);
        } else if (z) {
            ((V2NIMLoginService) NIMClient.getService(V2NIMLoginService.class)).addLoginListener(this.k);
            ((V2NIMLoginService) NIMClient.getService(V2NIMLoginService.class)).addLoginDetailListener(this.l);
        } else {
            ((V2NIMLoginService) NIMClient.getService(V2NIMLoginService.class)).removeLoginListener(this.k);
            ((V2NIMLoginService) NIMClient.getService(V2NIMLoginService.class)).removeLoginDetailListener(this.l);
        }
    }

    public void a(Context context) {
        this.f14936a = com.netease.nimlib.c.b.a.b(context);
        this.f14938c.a(context, this.h);
        this.d.a();
        this.e.a();
        e(true);
        d(true);
        com.netease.nimlib.log.b.i("chat room startup");
    }

    public void a() {
        this.f14938c.a();
        this.d.b();
        this.e.b();
        g();
        e(false);
        d(false);
        this.f14936a = null;
        com.netease.nimlib.log.b.i("chat room shutdown");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(com.netease.nimlib.biz.e.a aVar) {
        return this.d.a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(com.netease.nimlib.biz.e.a aVar) {
        return this.d.b(aVar);
    }

    void b(boolean z) {
        this.f14938c.a(z);
    }

    void c(String str) {
        this.f14938c.a(str, c.a().l(str), c.a().m(str));
    }

    public void a(boolean z) {
        c(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(b.a aVar) {
        if (AnonymousClass2.f14941a[aVar.ordinal()] != 1) {
            return;
        }
        i();
    }

    public void a(com.netease.nimlib.i.l lVar, EnterChatRoomData enterChatRoomData) {
        if (enterChatRoomData != null && enterChatRoomData.isValid()) {
            if (enterChatRoomData.isIndependentMode()) {
                if (enterChatRoomData.getIndependentModeCallback() != null) {
                    if (enterChatRoomData.isAnonymousMode() && (TextUtils.isEmpty(enterChatRoomData.getNick()) || TextUtils.isEmpty(enterChatRoomData.getAvatar()))) {
                        throw new IllegalArgumentException("EnterChatRoomData is invalid! Nick or avatar should not be null when do anonymous login");
                    }
                } else {
                    throw new IllegalArgumentException("EnterChatRoomData is invalid! IndependentModeCallback should not be null");
                }
            } else if (com.netease.nimlib.l.e() != ModeCode.IM) {
                throw new IllegalArgumentException("can not enter chatroom by IM mode, because im not logined");
            }
            if (!enterChatRoomData.isIndependentMode() && !com.netease.nimlib.l.d()) {
                com.netease.nimlib.log.b.g("on enter chat room failed, as SDK state is not LOGINED");
                EnterChatRoomResultData enterChatRoomResultDataA = a(enterChatRoomData);
                this.f14938c.b(enterChatRoomResultDataA.getRoomId(), enterChatRoomResultDataA.getResCode());
                com.netease.nimlib.log.b.g("reply enter room result, room id=" + enterChatRoomData.getRoomId() + ", code=" + enterChatRoomResultDataA.getResCode());
                lVar.a(enterChatRoomResultDataA.getResCode()).a(enterChatRoomResultDataA).o();
                return;
            }
            if (enterChatRoomData.isIndependentMode() && !enterChatRoomData.isAnonymousMode() && TextUtils.isEmpty(enterChatRoomData.getAccount())) {
                com.netease.nimlib.log.b.g("independent mode but not anonymous mode,the account can not be null");
                lVar.a(414).o();
                return;
            }
            if (enterChatRoomData.isIndependentMode() && enterChatRoomData.isAnonymousMode() && TextUtils.isEmpty(enterChatRoomData.getAccount())) {
                String strA = com.netease.nimlib.chatroom.a.a();
                com.netease.nimlib.log.b.g("generate chat room anonymous account=" + strA + ", roomId=" + enterChatRoomData.getRoomId());
                enterChatRoomData.setIndependentMode(enterChatRoomData.getIndependentModeCallback(), strA, enterChatRoomData.getToken(), enterChatRoomData.isAnonymousMode());
            }
            if (c.a().c(enterChatRoomData.getRoomId())) {
                a(enterChatRoomData.getRoomId(), true);
            }
            if (enterChatRoomData.isIndependentMode()) {
                com.netease.nimlib.e.c(new LoginInfo(enterChatRoomData.getAccount(), enterChatRoomData.getToken()));
            }
            com.netease.nimlib.n.c.a().b(enterChatRoomData.getRoomId(), enterChatRoomData.getAccount(), false);
            c.a().a(enterChatRoomData.getRoomId(), lVar);
            this.f14938c.a(enterChatRoomData);
            return;
        }
        throw new IllegalArgumentException("EnterChatRoomData is invalid!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i) {
        this.f14938c.a(str, i);
    }

    public void a(com.netease.nimlib.chatroom.d.k kVar) {
        this.f14938c.a(kVar.j().p(), kVar);
    }

    public void a(EnterChatRoomResultData enterChatRoomResultData) {
        long jNextInt;
        if (enterChatRoomResultData == null || TextUtils.isEmpty(enterChatRoomResultData.getRoomId())) {
            return;
        }
        final String roomId = enterChatRoomResultData.getRoomId();
        com.netease.nimlib.n.c.a().a(roomId, enterChatRoomResultData.getResCode());
        final com.netease.nimlib.i.l lVarI = c.a().i(roomId);
        boolean zH = c.a().h(roomId);
        if (lVarI == null || zH) {
            return;
        }
        int resCode = enterChatRoomResultData.getResCode();
        if (((resCode != 415 && resCode != 408) || lVarI.q() <= 0) && ((resCode != 399 && resCode != 398) || lVarI.q() < 0)) {
            com.netease.nimlib.log.b.g("reply enter room result, room id=" + roomId + ", code=" + enterChatRoomResultData.getResCode());
            lVarI.a(enterChatRoomResultData.getResCode()).a(enterChatRoomResultData).o();
            c.a().j(roomId);
            return;
        }
        if (resCode == 398) {
            jNextInt = ((long) new Random().nextInt(10000)) + PushUIConfig.dismissTime;
            com.netease.nimlib.log.b.g(String.format("enter chat room with %s, reconnectDelay is %s", Integer.valueOf(resCode), Long.valueOf(jNextInt)));
        } else {
            if (resCode == 399) {
                m.a().b();
            }
            jNextInt = 100;
        }
        final EnterChatRoomData enterChatRoomDataK = c.a().k(roomId);
        c.a().g(roomId);
        this.f14936a.postDelayed(new Runnable() { // from class: com.netease.nimlib.chatroom.d.4
            @Override // java.lang.Runnable
            public void run() {
                com.netease.nimlib.log.b.g("retry enter chat room, room id=" + roomId);
                try {
                    d.this.a(lVarI, enterChatRoomDataK);
                } catch (Throwable th) {
                    lVarI.a(th).o();
                    c.a().j(roomId);
                }
            }
        }, jNextInt);
    }

    public void a(final String str) {
        if (!c.a().c(str)) {
            com.netease.nimlib.log.b.i("exit chat room return, as cache is empty");
            return;
        }
        com.netease.nimlib.log.b.g("exit chat room, room id=" + str);
        Runnable runnableT = c.a().t(str);
        if (runnableT != null) {
            this.f14936a.removeCallbacks(runnableT);
        }
        c.a().b(str);
        Runnable runnable = new Runnable() { // from class: com.netease.nimlib.chatroom.d.5
            @Override // java.lang.Runnable
            public void run() {
                com.netease.nimlib.log.b.g("on exit chat room timeout, room id=" + str);
                d.this.a(str, false);
            }
        };
        c.a().a(str, runnable);
        this.f14938c.c(str);
        this.f14936a.postDelayed(runnable, 3500L);
    }

    public void a(String str, boolean z) {
        if (!z) {
            com.netease.nimlib.log.b.g("on exit chat room, room id=" + str);
        } else {
            com.netease.nimlib.log.b.g("reset chat room before enter, room id=" + str);
        }
        b(str, z);
    }

    public void a(com.netease.nimlib.chatroom.d.s sVar) {
        String strP = sVar.j().p();
        int iA = sVar.a();
        b(strP);
        l.a(new ChatRoomKickOutEvent(strP, iA, com.netease.nimlib.session.j.b(sVar.b())));
        l.a(new ChatRoomStatusChangeData(StatusCode.KICKOUT, strP));
        com.netease.nimlib.log.b.g("on chat room kick out, room id=" + strP + ", reason=" + iA);
    }

    public void a(String str, com.netease.nimlib.biz.e.a aVar) {
        b(str);
        com.netease.nimlib.log.b.g("on chat room closed, room id=" + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(boolean z, String str) {
        return Boolean.valueOf(z == c.a().l(str));
    }

    void a(StatusCode statusCode, StatusCode statusCode2, String str) {
        if ((statusCode2 == StatusCode.CONNECTING || statusCode2 == StatusCode.LOGINING) && statusCode == StatusCode.LOGINED) {
            return;
        }
        if (statusCode2 != statusCode && statusCode == StatusCode.LOGINED) {
            this.d.a(str);
        } else if (statusCode2 != statusCode && statusCode2 == StatusCode.LOGINED) {
            this.d.b(str);
        }
        l.a(new ChatRoomStatusChangeData(statusCode2, str));
    }

    private EnterChatRoomResultData a(EnterChatRoomData enterChatRoomData) {
        return new EnterChatRoomResultData(enterChatRoomData.getRoomId(), !com.netease.nimlib.l.d() ? 1000 : TTAdConstant.VIDEO_COVER_URL_CODE, StatusCode.UNLOGIN, null, null, enterChatRoomData.getAccount());
    }

    public boolean a(com.netease.nimlib.biz.d.a aVar) {
        String strF = this.h.f();
        if (TextUtils.isEmpty(strF)) {
            return false;
        }
        return a(new o(strF, aVar), strF);
    }

    public boolean a(String str, com.netease.nimlib.biz.d.a aVar) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return a(new o(str, aVar), str);
    }

    public boolean a(com.netease.nimlib.biz.d.a aVar, String str) {
        if (!com.netease.nimlib.biz.g.b().a(aVar, str, this.i)) {
            return true;
        }
        try {
            this.h.a(new com.netease.nimlib.ipc.a.d(aVar), str);
            return true;
        } catch (Exception e) {
            com.netease.nimlib.log.b.g("send room request exception" + e.toString());
            return false;
        }
    }

    public boolean a(com.netease.nimlib.biz.g.d dVar, String str) {
        StatusCode statusCodeE;
        boolean z = false;
        if (dVar == null || TextUtils.isEmpty(str)) {
            return false;
        }
        com.netease.nimlib.biz.d.a aVarB = dVar.b();
        aVarB.i().a(p.a());
        aVarB.i().a(str);
        com.netease.nimlib.n.g.a().a(aVarB);
        if ((c.a().l(str) || com.netease.nimlib.l.d()) && (statusCodeE = c.a().e(str)) != null && statusCodeE == StatusCode.LOGINED) {
            z = true;
        }
        boolean zA = dVar.e() > 0 ? this.d.a(dVar) : z;
        if (z && !e().a(aVarB, str)) {
            dVar.a(1000);
        }
        if (!zA) {
            dVar.a(TTAdConstant.VIDEO_COVER_URL_CODE);
        }
        return zA;
    }

    public com.netease.nimlib.biz.d.a a(com.netease.nimlib.biz.e.a aVar) {
        return this.d.c(aVar);
    }

    public void a(a.C0543a c0543a) {
        this.g.a(c0543a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i, boolean z) {
        if (i != 0) {
            if (i != 2) {
                return;
            }
            com.netease.nimlib.log.b.g("on chat room link CONNECTED, room id=" + str);
            this.f14938c.a(str);
            return;
        }
        if (z) {
            com.netease.nimlib.log.b.g("on chat room connection broken as link DISCONNECTED, room id=" + str);
        } else {
            com.netease.nimlib.log.b.g("on chat room connection broken as system network UNAVAILABLE, room id=" + str);
        }
        this.f14938c.b(str);
    }
}
