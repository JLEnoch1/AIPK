package com.netease.nimlib.v2.chatroom;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.netease.nimlib.biz.c.h;
import com.netease.nimlib.biz.d.d.n;
import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.biz.g;
import com.netease.nimlib.biz.g.e;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.chatroom.d.k;
import com.netease.nimlib.chatroom.d.s;
import com.netease.nimlib.chatroom.p;
import com.netease.nimlib.push.net.d;
import com.netease.nimlib.sdk.util.NIMUtil;
import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginAuthType;
import com.netease.nimlib.sdk.v2.chatroom.V2NIMChatroomClient;
import com.netease.nimlib.sdk.v2.chatroom.config.V2NIMChatroomLocationConfig;
import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomInfo;
import com.netease.nimlib.sdk.v2.chatroom.option.V2NIMChatroomLoginOption;
import com.netease.nimlib.sdk.v2.chatroom.params.V2NIMChatroomEnterParams;
import com.netease.nimlib.sdk.v2.chatroom.params.V2NIMChatroomUpdateParams;
import com.netease.nimlib.sdk.v2.chatroom.result.V2NIMChatroomEnterResult;
import com.netease.nimlib.v2.a.c.b;
import com.netease.nimlib.v2.a.c.b.d;
import com.netease.nimlib.v2.chatroom.b.d;

/* JADX INFO: loaded from: classes4.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private d f16944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V2NIMChatroomInfo f16945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.netease.nimlib.v2.chatroom.b.b f16946c;
    private com.netease.nimlib.v2.c.c d;
    private com.netease.nimlib.v2.q.b e;
    private final com.netease.nimlib.push.net.d f = new com.netease.nimlib.push.net.d(new d.a() { // from class: com.netease.nimlib.v2.chatroom.a.1
        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i, Throwable th) {
            try {
                if (a.this.n == null) {
                    com.netease.nimlib.log.c.b.a.e("V2ChatroomCore", String.format("doOnState %s %s when v2LoginStateMachine is null", Integer.valueOf(i), th));
                    return;
                }
                if (i == 0) {
                    com.netease.nimlib.log.c.b.a.d("V2ChatroomCore", "on connection changed to DISCONNECTED");
                    a.this.n.a((d.a) new d.a.C0582a(th));
                } else if (i == 2) {
                    com.netease.nimlib.log.c.b.a.d("V2ChatroomCore", "on connection changed to CONNECTED");
                    a.this.n.q();
                } else {
                    com.netease.nimlib.log.c.b.a.e("V2ChatroomCore", "on connection changed to " + i);
                }
            } catch (Throwable th2) {
                com.netease.nimlib.log.c.b.a.d("core", "handle connection change error", th2);
            }
        }

        @Override // com.netease.nimlib.push.net.d.a
        public void a() {
        }

        @Override // com.netease.nimlib.push.net.d.a
        public void b() {
        }

        @Override // com.netease.nimlib.push.net.d.a
        public void a(final int i, final Throwable th) {
            if (NIMUtil.isMainThread()) {
                b(i, th);
                return;
            }
            Context contextB = com.netease.nimlib.c.b();
            if (contextB == null) {
                com.netease.nimlib.log.c.b.a.e("V2ChatroomCore", "LinkCallback onState context is null");
            } else {
                com.netease.nimlib.c.b.a.a(contextB).post(new Runnable() { // from class: com.netease.nimlib.v2.chatroom.a.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        b(i, th);
                    }
                });
            }
        }

        @Override // com.netease.nimlib.push.net.d.a
        public void a(a.C0543a c0543a) {
            if (c0543a != null) {
                com.netease.nimlib.push.packet.a aVar = c0543a.f14604a;
                if (aVar != null) {
                    aVar.a(SystemClock.elapsedRealtime());
                    c0543a.f14604a.a(true);
                    if (a.this.f16944a != null) {
                        c0543a.f14604a.a(a.this.f16944a.c());
                    }
                }
                a.this.j.a(c0543a);
            }
        }
    }, null);
    private final e g = new e();
    private final com.netease.nimlib.c.b.b h;
    private final h i;
    private final com.netease.nimlib.v2.chatroom.f.c j;
    private final Context k;
    private final int l;
    private final b.a<com.netease.nimlib.v2.chatroom.b.d> m;
    private com.netease.nimlib.v2.a.c.b<com.netease.nimlib.v2.chatroom.b.d> n;
    private boolean o;
    private boolean p;
    private com.netease.nimlib.v2.chatroom.h.b q;
    private com.netease.nimlib.v2.chatroom.h.a r;
    private com.netease.nimlib.v2.chatroom.e.a s;
    private com.netease.nimlib.v2.chatroom.p.a t;
    private com.netease.nimlib.v2.n.a u;

    public a(Context context, int i, b.a<com.netease.nimlib.v2.chatroom.b.d> aVar) {
        com.netease.nimlib.c.b.b bVar = new com.netease.nimlib.c.b.b("Response-Room-V2", com.netease.nimlib.c.b.b.f14874c, false);
        this.h = bVar;
        h hVar = new h() { // from class: com.netease.nimlib.v2.chatroom.a.2
            @Override // com.netease.nimlib.biz.c.h
            public boolean a(com.netease.nimlib.biz.e.a aVar2) {
                return a.this.g.a(aVar2);
            }

            @Override // com.netease.nimlib.biz.c.h
            public boolean b(com.netease.nimlib.biz.e.a aVar2) {
                return a.this.g.b(aVar2);
            }
        };
        this.i = hVar;
        this.p = false;
        this.k = context;
        this.o = false;
        this.l = i;
        this.m = aVar;
        this.f16946c = new com.netease.nimlib.v2.chatroom.b.b();
        this.j = new com.netease.nimlib.v2.chatroom.f.c(this, bVar, hVar);
        q();
        i.a().b().a(this);
    }

    private synchronized void q() {
        com.netease.nimlib.log.c.b.a.d("V2ChatroomCore", "startup");
        this.o = true;
        this.p = false;
        this.g.a();
        this.h.a();
        if (this.n != null) {
            com.netease.nimlib.log.c.b.a.e("V2ChatroomCore", "v2 startup but " + this.n);
            this.n.a();
            this.n = null;
        }
        com.netease.nimlib.v2.chatroom.b.e eVar = new com.netease.nimlib.v2.chatroom.b.e(this.k, this, this.m);
        this.n = eVar;
        eVar.a(this.f);
    }

    public synchronized boolean e() {
        return !this.o;
    }

    public synchronized boolean f() {
        return !this.p;
    }

    public com.netease.nimlib.v2.chatroom.h.b g() {
        if (e() || this.f16944a == null) {
            return null;
        }
        if (this.q == null) {
            this.q = new com.netease.nimlib.v2.chatroom.h.b(this);
        }
        return this.q;
    }

    public com.netease.nimlib.v2.chatroom.h.a h() {
        if (e() || this.f16944a == null) {
            return null;
        }
        if (this.r == null) {
            this.r = new com.netease.nimlib.v2.chatroom.h.a(this.l);
        }
        return this.r;
    }

    public com.netease.nimlib.v2.q.b i() {
        com.netease.nimlib.v2.chatroom.b.d dVar;
        if (e() || (dVar = this.f16944a) == null) {
            return null;
        }
        String strB = dVar.b();
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        if (this.e == null) {
            this.e = new com.netease.nimlib.v2.q.b(V2NIMChatroomClient.getContext(), strB);
        }
        return this.e;
    }

    public com.netease.nimlib.v2.c.c j() {
        com.netease.nimlib.v2.chatroom.b.d dVar;
        if (e() || (dVar = this.f16944a) == null) {
            return null;
        }
        String strB = dVar.b();
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        if (this.d == null) {
            this.d = new com.netease.nimlib.v2.c.c(this.l, com.netease.nimlib.v2.e.b.a(strB));
        }
        return this.d;
    }

    public com.netease.nimlib.v2.e.b k() {
        com.netease.nimlib.v2.chatroom.b.d dVar;
        if (e() || (dVar = this.f16944a) == null) {
            return null;
        }
        return com.netease.nimlib.v2.e.b.a(dVar.b());
    }

    public boolean l() {
        com.netease.nimlib.v2.chatroom.e.a aVar = this.s;
        return aVar != null && aVar.a();
    }

    public com.netease.nimlib.v2.n.a m() {
        return this.u;
    }

    public String n() {
        com.netease.nimlib.v2.chatroom.b.d dVar;
        return (e() || (dVar = this.f16944a) == null) ? "" : dVar.a();
    }

    public V2NIMChatroomInfo o() {
        if (e() || this.f16944a == null) {
            return null;
        }
        return this.f16945b;
    }

    public void p() {
        if (this.f16944a == null) {
            return;
        }
        this.p = true;
        com.netease.nimlib.v2.e.b bVarK = k();
        if (bVarK != null) {
            bVarK.a(this.l, this.f16944a.b(), this.f16944a.a());
        }
        com.netease.nimlib.v2.q.b bVarI = i();
        if (bVarI != null) {
            bVarI.a(this.f16944a.b(), this.l);
        }
        this.t = new com.netease.nimlib.v2.chatroom.p.a(this.k, this.f16944a.b());
        com.netease.nimlib.v2.chatroom.e.a aVar = new com.netease.nimlib.v2.chatroom.e.a(this.t);
        this.s = aVar;
        aVar.a(this);
        com.netease.nimlib.v2.n.a aVar2 = new com.netease.nimlib.v2.n.a(this.k, this.f16944a.b());
        this.u = aVar2;
        com.netease.nimlib.b.a aVarA = aVar2.a();
        b(new n(aVarA.a(), aVarA.b(), aVarA.c()));
        com.netease.nimlib.apm.b.a().b();
    }

    public synchronized int a() {
        return this.l;
    }

    public synchronized void b() {
        com.netease.nimlib.log.c.b.a.d("V2ChatroomCore", "shutdown");
        com.netease.nimlib.v2.chatroom.h.a aVar = this.r;
        if (aVar != null) {
            aVar.a();
        }
        com.netease.nimlib.v2.chatroom.c.b.c().b(a());
        this.f.c();
        this.h.b();
        com.netease.nimlib.v2.a.c.b<com.netease.nimlib.v2.chatroom.b.d> bVar = this.n;
        if (bVar != null) {
            bVar.a();
            this.n = null;
            com.netease.nimlib.log.c.b.a.b();
        }
        this.o = false;
        this.p = false;
    }

    public synchronized void c() {
        com.netease.nimlib.v2.a.c.b<com.netease.nimlib.v2.chatroom.b.d> bVar = this.n;
        if (bVar == null) {
            com.netease.nimlib.log.c.b.a.e("V2ChatroomCore", "exit when v2LoginStateMachine is null");
        } else {
            this.p = false;
            bVar.p();
        }
    }

    @Nullable
    public synchronized com.netease.nimlib.v2.chatroom.b.d d() {
        return this.f16944a;
    }

    public synchronized void a(String str, V2NIMChatroomEnterParams v2NIMChatroomEnterParams, V2NIMSuccessCallback<V2NIMChatroomEnterResult> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (this.n == null) {
            com.netease.nimlib.log.c.b.a.e("V2ChatroomCore", "loginV2 when v2LoginStateMachine is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            a(new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("roomId isEmpty: %s", v2NIMChatroomEnterParams)), v2NIMFailureCallback);
            return;
        }
        if (v2NIMChatroomEnterParams == null) {
            a(new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("enterParams is null: %s", v2NIMChatroomEnterParams)), v2NIMFailureCallback);
            return;
        }
        V2NIMChatroomLoginOption loginOption = v2NIMChatroomEnterParams.getLoginOption();
        if (loginOption == null) {
            a(new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("loginOption is null: %s", v2NIMChatroomEnterParams)), v2NIMFailureCallback);
            return;
        }
        if (loginOption.getAuthType() == null) {
            a(new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("getAuthType is null: %s", v2NIMChatroomEnterParams)), v2NIMFailureCallback);
            return;
        }
        if (v2NIMChatroomEnterParams.getLinkProvider() == null) {
            a(new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("linkProvider is null: %s", v2NIMChatroomEnterParams)), v2NIMFailureCallback);
            return;
        }
        V2NIMLoginAuthType authType = v2NIMChatroomEnterParams.getLoginOption().getAuthType();
        if (authType == null) {
            a(new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("loginAuthType is null: %s", v2NIMChatroomEnterParams)), v2NIMFailureCallback);
            return;
        }
        if (authType == V2NIMLoginAuthType.V2NIM_LOGIN_AUTH_TYPE_DEFAULT && !v2NIMChatroomEnterParams.isAnonymousMode() && v2NIMChatroomEnterParams.getToken() == null) {
            a(new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("loginAuthType is default && !isAnonymousMode && getToken null: %s", v2NIMChatroomEnterParams)), v2NIMFailureCallback);
            return;
        }
        String accountId = v2NIMChatroomEnterParams.getAccountId();
        if (v2NIMChatroomEnterParams.isAnonymousMode() && TextUtils.isEmpty(accountId)) {
            accountId = this.f16946c.a();
        }
        String str2 = accountId;
        if (TextUtils.isEmpty(str2)) {
            a(new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("accountId isEmpty: %s", v2NIMChatroomEnterParams)), v2NIMFailureCallback);
            return;
        }
        String roomNick = v2NIMChatroomEnterParams.getRoomNick();
        if (TextUtils.equals(roomNick, "")) {
            a(new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("roomNick isEmpty: %s", roomNick)), v2NIMFailureCallback);
            return;
        }
        String str3 = (roomNick == null && v2NIMChatroomEnterParams.isAnonymousMode()) ? str2 : roomNick;
        V2NIMChatroomLocationConfig locationConfig = v2NIMChatroomEnterParams.getLocationConfig();
        if (locationConfig != null && !locationConfig.isValid()) {
            a(new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("locationConfig is invalid: %s", v2NIMChatroomEnterParams)), v2NIMFailureCallback);
            return;
        }
        com.netease.nimlib.v2.chatroom.b.d dVar = new com.netease.nimlib.v2.chatroom.b.d(str, str2, str3, v2NIMChatroomEnterParams, v2NIMSuccessCallback, v2NIMFailureCallback);
        this.f16944a = dVar;
        this.n.a(dVar);
    }

    public synchronized boolean b(com.netease.nimlib.biz.d.a aVar) {
        return a(new com.netease.nimlib.v2.chatroom.q.b(this, aVar));
    }

    public synchronized void b(com.netease.nimlib.biz.e.a aVar) {
        if (e()) {
            com.netease.nimlib.log.c.b.a.O(String.format("onCloseChatRoom checkLoginInfoInvalid false %s %s", d(), this.f16944a));
            return;
        }
        com.netease.nimlib.log.c.b.a.O(String.format("onCloseChatRoom... %s %s", this.f16944a, aVar));
        com.netease.nimlib.v2.a.c.b<com.netease.nimlib.v2.chatroom.b.d> bVar = this.n;
        if (bVar != null) {
            bVar.b(aVar);
        }
    }

    @Override // com.netease.nimlib.biz.j
    public synchronized boolean a(com.netease.nimlib.biz.g.d dVar) {
        boolean z = false;
        if (dVar == null) {
            return false;
        }
        if (!(dVar instanceof com.netease.nimlib.v2.chatroom.q.b)) {
            dVar = new com.netease.nimlib.v2.chatroom.q.b(this, dVar);
        }
        if (e()) {
            com.netease.nimlib.log.c.b.a.O(String.format("addSendTask checkLoginInfoInvalid false %s %s", d(), this.f16944a));
            dVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE.getCode());
            return false;
        }
        com.netease.nimlib.biz.d.a aVarB = dVar.b();
        aVarB.i().a(p.a());
        aVarB.i().a(this.f16944a.c());
        com.netease.nimlib.v2.chatroom.l.a.a().a(aVarB);
        com.netease.nimlib.log.c.b.a.c("V2ChatroomCore", "addSendTask roomClientId:" + a() + " request:" + aVarB);
        com.netease.nimlib.v2.a.c.b<com.netease.nimlib.v2.chatroom.b.d> bVar = this.n;
        if (bVar != null && (bVar.i() instanceof com.netease.nimlib.v2.a.c.b.c)) {
            z = true;
        }
        boolean zA = dVar.e() > 0 ? this.g.a(dVar) : z;
        if (z && !a(aVarB)) {
            dVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INTERNAL.getCode());
        }
        if (!zA) {
            dVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE.getCode());
        }
        return zA;
    }

    public boolean a(com.netease.nimlib.biz.d.a aVar) {
        if (e()) {
            com.netease.nimlib.log.c.b.a.O(String.format("sendRequest checkLoginInfoInvalid false %s %s", d(), this.f16944a));
            return false;
        }
        if (g.b().a(aVar, String.valueOf(this.l), new g.c() { // from class: com.netease.nimlib.v2.chatroom.a.3
            @Override // com.netease.nimlib.biz.g.c
            public void a(a.C0543a c0543a) {
                a.this.a(c0543a);
            }
        })) {
            try {
                com.netease.nimlib.ipc.a.d dVar = new com.netease.nimlib.ipc.a.d(aVar);
                com.netease.nimlib.v2.chatroom.l.a.a().a(dVar);
                this.f.a(dVar);
            } catch (Exception e) {
                com.netease.nimlib.log.b.g("send room request exception" + e);
                return false;
            }
        }
        return true;
    }

    public synchronized void a(a.C0543a c0543a) {
        if (e()) {
            com.netease.nimlib.log.c.b.a.O(String.format("onCloseChatRoom checkLoginInfoInvalid false %s %s", d(), this.f16944a));
        } else {
            this.j.a(c0543a);
        }
    }

    public synchronized com.netease.nimlib.biz.d.a a(com.netease.nimlib.biz.e.a aVar) {
        if (e()) {
            com.netease.nimlib.log.c.b.a.O(String.format("onCloseChatRoom checkLoginInfoInvalid false %s %s", d(), this.f16944a));
            return null;
        }
        return this.g.c(aVar);
    }

    public synchronized void a(k kVar) {
        if (e()) {
            com.netease.nimlib.log.c.b.a.O(String.format("onCloseChatRoom checkLoginInfoInvalid false %s %s", d(), this.f16944a));
            return;
        }
        if (this.f16944a == null) {
            com.netease.nimlib.log.c.b.a.O("onEnterChatRoomResponse loginInfo is null");
            return;
        }
        if (kVar.n()) {
            this.f16945b = kVar.d().getChatroom();
        }
        com.netease.nimlib.ipc.e.e();
        com.netease.nimlib.v2.a.c.b<com.netease.nimlib.v2.chatroom.b.d> bVar = this.n;
        if (bVar != null) {
            bVar.c(kVar);
        }
    }

    public synchronized void a(s sVar) {
        if (e()) {
            com.netease.nimlib.log.c.b.a.O(String.format("onCloseChatRoom checkLoginInfoInvalid false %s %s", d(), this.f16944a));
            return;
        }
        com.netease.nimlib.log.c.b.a.O("onChatRoomKickOut... ,reason = " + sVar.a() + ",extension = " + sVar.b());
        com.netease.nimlib.v2.a.c.b<com.netease.nimlib.v2.chatroom.b.d> bVar = this.n;
        if (bVar != null) {
            bVar.a(sVar);
        }
    }

    public void a(V2NIMChatroomInfo v2NIMChatroomInfo) {
        if (v2NIMChatroomInfo == null) {
            return;
        }
        V2NIMChatroomInfo v2NIMChatroomInfo2 = this.f16945b;
        if (v2NIMChatroomInfo2 == null) {
            this.f16945b = v2NIMChatroomInfo;
            return;
        }
        com.netease.nimlib.v2.chatroom.g.c cVar = (com.netease.nimlib.v2.chatroom.g.c) v2NIMChatroomInfo2;
        if (v2NIMChatroomInfo.getRoomName() != null) {
            cVar.b(v2NIMChatroomInfo.getRoomName());
        }
        if (v2NIMChatroomInfo.getAnnouncement() != null) {
            cVar.c(v2NIMChatroomInfo.getAnnouncement());
        }
        if (v2NIMChatroomInfo.getLiveUrl() != null) {
            cVar.d(v2NIMChatroomInfo.getLiveUrl());
        }
        if (v2NIMChatroomInfo.getServerExtension() != null) {
            cVar.e(v2NIMChatroomInfo.getServerExtension());
        }
        if (v2NIMChatroomInfo.getQueueLevelMode() != null) {
            cVar.a(v2NIMChatroomInfo.getQueueLevelMode());
        }
    }

    public void a(V2NIMChatroomUpdateParams v2NIMChatroomUpdateParams) {
        V2NIMChatroomInfo v2NIMChatroomInfo = this.f16945b;
        if (v2NIMChatroomInfo != null && (v2NIMChatroomInfo instanceof com.netease.nimlib.v2.chatroom.g.c)) {
            com.netease.nimlib.v2.chatroom.g.c cVar = (com.netease.nimlib.v2.chatroom.g.c) v2NIMChatroomInfo;
            if (!TextUtils.isEmpty(v2NIMChatroomUpdateParams.getRoomName())) {
                cVar.b(v2NIMChatroomUpdateParams.getRoomName());
            }
            if (v2NIMChatroomUpdateParams.getAnnouncement() != null) {
                cVar.c(v2NIMChatroomUpdateParams.getAnnouncement());
            }
            if (v2NIMChatroomUpdateParams.getLiveUrl() != null) {
                cVar.d(v2NIMChatroomUpdateParams.getLiveUrl());
            }
            if (v2NIMChatroomUpdateParams.getServerExtension() != null) {
                cVar.e(v2NIMChatroomUpdateParams.getServerExtension());
            }
        }
    }

    public void a(boolean z) {
        V2NIMChatroomInfo v2NIMChatroomInfo = this.f16945b;
        if (v2NIMChatroomInfo != null && (v2NIMChatroomInfo instanceof com.netease.nimlib.v2.chatroom.g.c)) {
            ((com.netease.nimlib.v2.chatroom.g.c) v2NIMChatroomInfo).b(z);
        }
    }

    private void a(final V2NIMError v2NIMError, final V2NIMFailureCallback v2NIMFailureCallback) {
        com.netease.nimlib.i.b.a(new Runnable() { // from class: com.netease.nimlib.v2.chatroom.a.4
            @Override // java.lang.Runnable
            public void run() {
                v2NIMFailureCallback.onFailure(v2NIMError);
            }
        });
    }
}
