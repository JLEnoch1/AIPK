package com.netease.nimlib.v2.chatroom.b;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.chatroom.c.f;
import com.netease.nimlib.chatroom.d.k;
import com.netease.nimlib.chatroom.d.s;
import com.netease.nimlib.chatroom.p;
import com.netease.nimlib.o.o;
import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginAuthType;
import com.netease.nimlib.sdk.v2.chatroom.enums.V2NIMChatroomKickedReason;
import com.netease.nimlib.sdk.v2.chatroom.enums.V2NIMChatroomStatus;
import com.netease.nimlib.sdk.v2.chatroom.option.V2NIMChatroomLoginOption;
import com.netease.nimlib.sdk.v2.chatroom.params.V2NIMChatroomEnterParams;
import com.netease.nimlib.sdk.v2.chatroom.result.V2NIMChatroomEnterResult;
import com.netease.nimlib.v2.a.c;
import com.netease.nimlib.v2.a.c.a.a;
import com.netease.nimlib.v2.a.c.a.c;
import com.netease.nimlib.v2.a.c.b;
import com.netease.nimlib.v2.a.c.b.d;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class e extends com.netease.nimlib.v2.a.c.b<d> {
    private final com.netease.nimlib.v2.chatroom.a n;
    private final List<String> o;
    private boolean p;
    private k q;

    /* JADX INFO: renamed from: com.netease.nimlib.v2.chatroom.b.e$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16977a;

        static {
            int[] iArr = new int[V2NIMLoginAuthType.values().length];
            f16977a = iArr;
            try {
                iArr[V2NIMLoginAuthType.V2NIM_LOGIN_AUTH_TYPE_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16977a[V2NIMLoginAuthType.V2NIM_LOGIN_AUTH_TYPE_DYNAMIC_TOKEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16977a[V2NIMLoginAuthType.V2NIM_LOGIN_AUTH_TYPE_THIRD_PARTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public e(Context context, com.netease.nimlib.v2.chatroom.a aVar, b.a<d> aVar2) {
        super(context, aVar2);
        this.o = new CopyOnWriteArrayList();
        this.p = false;
        this.n = aVar;
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void a(@NonNull com.netease.nimlib.v2.a.c.b.a<d> aVar, @NonNull com.netease.nimlib.v2.a.c.b.a<d> aVar2, @NonNull com.netease.nimlib.v2.a.c.a.a aVar3) {
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void b(boolean z) {
        super.b(z);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected Object c() {
        return this.n;
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public int o() {
        return this.o.size() - 1;
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public void b() {
        if (l() == null) {
            com.netease.nimlib.log.c.b.a.d("V2ChatroomLoginStateMachine", "doLogout skip, loginInfo is null");
            return;
        }
        com.netease.nimlib.v2.chatroom.c.b.c().b(this.n.a());
        f fVar = new f();
        fVar.i().a(p.a());
        this.n.a(fVar);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected synchronized void c(boolean z) {
        super.c(z);
        if (!z) {
            this.q = null;
        }
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected /* bridge */ /* synthetic */ boolean a(com.netease.nimlib.v2.a.c.b.c cVar, com.netease.nimlib.v2.a.f fVar) {
        return a((com.netease.nimlib.v2.a.c.b.c<d>) cVar, (d) fVar);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public com.netease.nimlib.v2.a.c a(c.a aVar) {
        return new a(aVar);
    }

    protected boolean a(com.netease.nimlib.v2.a.c.b.c<d> cVar, d dVar) {
        com.netease.nimlib.log.c.b.a.d("V2ChatroomLoginStateMachine", String.format("preprocessLoginEvent V2LoginStateLoggedIn: %s %s", l(), dVar));
        if (cVar.c() instanceof k) {
            if (dVar.h() != null) {
                a(dVar.h(), ((k) cVar.c()).d());
            }
            return true;
        }
        com.netease.nimlib.log.c.b.a.e("V2ChatroomLoginStateMachine", "onLoginCalledWhenLoggedIn but getLoginResponse: " + cVar.c());
        return false;
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected boolean a(a.C0580a<d> c0580a) {
        if (c0580a.b() && !c0580a.e()) {
            this.o.clear();
        }
        return super.a((a.C0580a) c0580a);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public void a(com.netease.nimlib.v2.a.c.b.a<d> aVar, com.netease.nimlib.v2.a.c.a.a aVar2, com.netease.nimlib.v2.a.c.b.b<d> bVar) {
        super.a(aVar, aVar2, bVar);
        com.netease.nimlib.v2.chatroom.j.a.a(this.n.a(), V2NIMChatroomStatus.V2NIM_CHATROOM_STATUS_CONNECTING, (V2NIMError) null);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public void a(com.netease.nimlib.v2.a.c.b.a<d> aVar, com.netease.nimlib.v2.a.c.a.a aVar2, com.netease.nimlib.v2.a.c.b.c<d> cVar) {
        super.a(aVar, aVar2, cVar);
        if (cVar.c() instanceof k) {
            k kVar = (k) cVar.c();
            this.q = kVar;
            com.netease.nimlib.v2.chatroom.g.b bVarD = kVar.d();
            if (cVar.d() && !cVar.e()) {
                com.netease.nimlib.v2.chatroom.j.a.a(this.n.a());
            }
            com.netease.nimlib.v2.chatroom.j.a.a(this.n.a(), V2NIMChatroomStatus.V2NIM_CHATROOM_STATUS_ENTERED, (V2NIMError) null);
            com.netease.nimlib.n.c.a().a(bVarD.getChatroom().getRoomId(), V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS.getCode());
            com.netease.nimlib.push.packet.b.c cVarC = kVar.c();
            if (cVarC != null) {
                com.netease.nimlib.v2.chatroom.c.b.c().a(this.n, cVarC);
            }
            a((V2NIMChatroomEnterResult) bVarD);
        }
        com.netease.nimlib.m.e.a(true);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public void a(com.netease.nimlib.v2.a.c.b.a<d> aVar, com.netease.nimlib.v2.a.c.a.a aVar2, com.netease.nimlib.v2.a.c.b.e<d> eVar) {
        super.a(aVar, aVar2, eVar);
        com.netease.nimlib.v2.chatroom.j.a.a(this.n.a(), V2NIMChatroomStatus.V2NIM_CHATROOM_STATUS_CONNECTED, (V2NIMError) null);
        com.netease.nimlib.v2.chatroom.j.a.a(this.n.a(), V2NIMChatroomStatus.V2NIM_CHATROOM_STATUS_ENTERING, (V2NIMError) null);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public void a(com.netease.nimlib.v2.a.c.b.a<d> aVar, com.netease.nimlib.v2.a.c.a.a aVar2, com.netease.nimlib.v2.a.c.b.d<d> dVar) {
        super.a(aVar, aVar2, dVar);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public void a(com.netease.nimlib.v2.a.c.b.a<d> aVar, com.netease.nimlib.v2.a.c.a.a aVar2, com.netease.nimlib.v2.a.c.b.f<d> fVar) {
        super.a(aVar, aVar2, fVar);
        com.netease.nimlib.v2.chatroom.j.a.a(this.n.a(), V2NIMChatroomStatus.V2NIM_CHATROOM_STATUS_WAITING, (V2NIMError) null);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void a(c.C0581c c0581c) {
        super.a(c0581c);
        if (c0581c.a() instanceof s) {
            s sVar = (s) c0581c.a();
            com.netease.nimlib.v2.chatroom.j.a.a(this.n.a(), new com.netease.nimlib.v2.chatroom.g.d(V2NIMChatroomKickedReason.typeOfValue(sVar.a()), sVar.b()));
            com.netease.nimlib.v2.chatroom.j.a.a(this.n.a(), V2NIMChatroomStatus.V2NIM_CHATROOM_STATUS_EXITED, (V2NIMError) null);
        }
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void a(com.netease.nimlib.v2.a.c.b.d<d> dVar) {
        if (j()) {
            a((V2NIMError) new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_CANCELLED.getCode()));
        }
        super.a((com.netease.nimlib.v2.a.c.b.d) dVar);
        com.netease.nimlib.v2.chatroom.j.a.a(this.n.a(), (V2NIMError) null);
        com.netease.nimlib.v2.chatroom.j.a.a(this.n.a(), V2NIMChatroomStatus.V2NIM_CHATROOM_STATUS_EXITED, (V2NIMError) null);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void a(com.netease.nimlib.v2.a.c.b.d<d> dVar, c.d dVar2) {
        super.a(dVar, dVar2);
        com.netease.nimlib.n.c.a().a(l().c(), dVar2.a().r());
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void a(com.netease.nimlib.v2.a.c.b.a<d> aVar, com.netease.nimlib.v2.a.c.b.d<d> dVar, c.b bVar, c.b bVar2) {
        super.a(aVar, dVar, bVar, bVar2);
        com.netease.nimlib.v2.chatroom.j.a.a(this.n.a(), V2NIMChatroomStatus.V2NIM_CHATROOM_STATUS_DISCONNECTED, a(aVar, bVar.a()));
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void a(com.netease.nimlib.v2.a.c.b.d<d> dVar, c.d dVar2, boolean z) {
        super.a(dVar, dVar2, z);
        com.netease.nimlib.v2.f.a aVar = new com.netease.nimlib.v2.f.a(dVar2.a().r());
        if (z) {
            com.netease.nimlib.v2.chatroom.j.a.a(this.n.a(), V2NIMChatroomStatus.V2NIM_CHATROOM_STATUS_DISCONNECTED, aVar);
        } else {
            com.netease.nimlib.v2.chatroom.j.a.a(this.n.a(), aVar);
            com.netease.nimlib.v2.chatroom.j.a.a(this.n.a(), V2NIMChatroomStatus.V2NIM_CHATROOM_STATUS_EXITED, aVar);
        }
        a((V2NIMError) new com.netease.nimlib.v2.f.a(dVar2.a().r()));
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void a(com.netease.nimlib.v2.a.c.b.d<d> dVar, c.d dVar2, int i, boolean z) {
        com.netease.nimlib.log.c.b.a.d("V2ChatroomLoginStateMachine", "onEnterLoggedOutByLoginFailedTo399 " + z);
        if (z) {
            a(dVar, dVar2, true);
        } else {
            this.o.clear();
            a(false);
        }
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void a(com.netease.nimlib.v2.a.c.b.a<d> aVar, com.netease.nimlib.v2.a.c.b.d<d> dVar, d.a aVar2, boolean z) {
        super.a(aVar, dVar, aVar2, z);
        a((V2NIMError) a(aVar, aVar2));
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public void a(d dVar) {
        a(dVar, true, false, false);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public boolean a(a.C0580a<d> c0580a, long j, boolean z, boolean z2) {
        com.netease.nimlib.log.c.b.a.d("V2ChatroomLoginStateMachine", String.format("login %s %s", c0580a.a(), Boolean.valueOf(c0580a.c())));
        return a(j, z, z2);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public synchronized boolean a(long j, boolean z, boolean z2) {
        List<String> linkAddress;
        if (this.e == null) {
            com.netease.nimlib.log.c.b.a.d("V2ChatroomLoginStateMachine", String.format("doConnect, linkClient is null: %s %s", Long.valueOf(j), Boolean.valueOf(z2)));
            a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE.getCode(), String.format("doConnect, linkClient is null! %s %s", Long.valueOf(j), Boolean.valueOf(z2)));
            return false;
        }
        d dVarL = l();
        this.e.c();
        if (this.m >= this.o.size()) {
            this.m = 0;
            if (this.o.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                try {
                    linkAddress = dVarL.g().getLinkProvider().getLinkAddress(dVarL.c(), dVarL.a());
                } catch (Exception e) {
                    com.netease.nimlib.log.c.b.a.d("V2ChatroomLoginStateMachine", "getLinkAddress", e);
                    linkAddress = null;
                }
                if (linkAddress != null) {
                    for (String str : linkAddress) {
                        if (!TextUtils.isEmpty(str)) {
                            arrayList.add(str);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    com.netease.nimlib.log.c.b.a.d("V2ChatroomLoginStateMachine", String.format("doConnect, getLinkAddress is null: %s %s", Long.valueOf(j), Boolean.valueOf(z2)));
                    a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("doConnect, getLinkAddress is null! %s %s", Long.valueOf(j), Boolean.valueOf(z2)));
                    return false;
                }
                this.o.addAll(arrayList);
            }
        }
        if (this.o.isEmpty()) {
            com.netease.nimlib.log.c.b.a.d("V2ChatroomLoginStateMachine", String.format("doConnect, getLinkAddress is null: %s %s", Long.valueOf(j), Boolean.valueOf(z2)));
            a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE.getCode(), String.format("doConnect, cachedLinkAddress isEmpty! %s %s", Long.valueOf(j), Boolean.valueOf(z2)));
            return false;
        }
        List<String> list = this.o;
        String str2 = list.get(this.m % list.size());
        com.netease.nimlib.log.c.b.a.d("V2ChatroomLoginStateMachine", String.format("doConnect %s %s %s %s %s", str2, Integer.valueOf(this.m), Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2)));
        com.netease.nimlib.n.c.a().a(dVarL.c(), dVarL.a(), z2);
        com.netease.nimlib.n.c.a().a(dVarL.c(), str2);
        o.c();
        this.e.a(new com.netease.nimlib.push.net.lbs.b(str2), j);
        return true;
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public void a(d dVar, boolean z) {
        String token;
        V2NIMChatroomEnterParams v2NIMChatroomEnterParamsG = dVar.g();
        V2NIMChatroomLoginOption loginOption = v2NIMChatroomEnterParamsG.getLoginOption();
        int i = AnonymousClass4.f16977a[v2NIMChatroomEnterParamsG.getLoginOption().getAuthType().ordinal()];
        String loginExtension = null;
        if (i == 1) {
            token = v2NIMChatroomEnterParamsG.getToken();
            if (loginOption.getLoginExtensionProvider() != null) {
                loginExtension = loginOption.getLoginExtensionProvider().getLoginExtension(dVar.a(), dVar.c());
            }
        } else if (i != 2) {
            if (i != 3) {
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "loginAuthType is invalid: " + dVar);
                return;
            }
            if (loginOption.getTokenProvider() != null) {
                try {
                    token = loginOption.getTokenProvider().getToken(dVar.a(), dVar.c());
                    if (token == null) {
                        a(V2NIMErrorCode.V2NIM_ERROR_CODE_CALLBACK_FAILED.getCode(), "getToken is null: " + dVar);
                        return;
                    }
                } catch (Exception e) {
                    com.netease.nimlib.log.c.b.a.d("V2ChatroomLoginStateMachine", "getToken", e);
                    a(V2NIMErrorCode.V2NIM_ERROR_CODE_CALLBACK_FAILED.getCode(), "getToken exception: " + e);
                    return;
                }
            } else {
                token = null;
            }
            if (loginOption.getLoginExtensionProvider() != null && (loginExtension = loginOption.getLoginExtensionProvider().getLoginExtension(dVar.a(), dVar.c())) == null) {
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_CALLBACK_FAILED.getCode(), "getLoginExtension is null: " + dVar);
                return;
            }
            if (loginExtension == null) {
                loginExtension = "";
            }
        } else {
            if (loginOption.getTokenProvider() == null) {
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "getTokenProvider is null: " + dVar);
                return;
            }
            try {
                token = loginOption.getTokenProvider().getToken(dVar.c(), dVar.a());
                if (token == null) {
                    a(V2NIMErrorCode.V2NIM_ERROR_CODE_CALLBACK_FAILED.getCode(), "getToken is null: " + dVar);
                    return;
                }
                if (loginOption.getLoginExtensionProvider() != null) {
                    loginExtension = loginOption.getLoginExtensionProvider().getLoginExtension(dVar.a(), dVar.c());
                }
            } catch (Exception e2) {
                com.netease.nimlib.log.c.b.a.d("V2ChatroomLoginStateMachine", "getToken", e2);
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_CALLBACK_FAILED.getCode(), "getToken exception: " + e2);
                return;
            }
        }
        String str = token != null ? token : "";
        com.netease.nimlib.chatroom.c.e eVar = new com.netease.nimlib.chatroom.c.e(c.a(z, dVar, str, loginExtension), c.a(dVar, str, loginExtension));
        eVar.b(true);
        this.n.a(eVar);
    }

    private void a(final V2NIMSuccessCallback<V2NIMChatroomEnterResult> v2NIMSuccessCallback, final V2NIMChatroomEnterResult v2NIMChatroomEnterResult) {
        if (v2NIMSuccessCallback == null) {
            return;
        }
        com.netease.nimlib.i.b.a(new Runnable() { // from class: com.netease.nimlib.v2.chatroom.b.e.1
            @Override // java.lang.Runnable
            public void run() {
                v2NIMSuccessCallback.onSuccess(v2NIMChatroomEnterResult);
            }
        });
    }

    private void a(final V2NIMChatroomEnterResult v2NIMChatroomEnterResult) {
        final d dVarL = l();
        if (dVarL == null) {
            com.netease.nimlib.log.c.b.a.d("V2ChatroomLoginStateMachine", "callbackSuccess skip, loginInfo is null");
        } else {
            com.netease.nimlib.i.b.a(new Runnable() { // from class: com.netease.nimlib.v2.chatroom.b.e.2
                @Override // java.lang.Runnable
                public void run() {
                    if (dVarL.h() != null && dVarL.i() != null) {
                        dVarL.h().onSuccess(v2NIMChatroomEnterResult);
                    }
                    dVarL.a((V2NIMSuccessCallback<V2NIMChatroomEnterResult>) null);
                    dVarL.a((V2NIMFailureCallback) null);
                }
            });
        }
    }

    private void a(final V2NIMError v2NIMError) {
        final d dVarL = l();
        if (dVarL == null) {
            com.netease.nimlib.log.c.b.a.d("V2ChatroomLoginStateMachine", "callbackSuccess skip, loginInfo is null");
        } else {
            com.netease.nimlib.i.b.a(new Runnable() { // from class: com.netease.nimlib.v2.chatroom.b.e.3
                @Override // java.lang.Runnable
                public void run() {
                    if (dVarL.h() != null && dVarL.i() != null) {
                        dVarL.i().onFailure(v2NIMError);
                    }
                    dVarL.a((V2NIMSuccessCallback<V2NIMChatroomEnterResult>) null);
                    dVarL.a((V2NIMFailureCallback) null);
                }
            });
        }
    }

    private void a(int i, String str) {
        com.netease.nimlib.chatroom.c.e eVar = new com.netease.nimlib.chatroom.c.e(null, null);
        eVar.b(true);
        com.netease.nimlib.push.packet.a aVarI = eVar.i();
        aVarI.a(i);
        k kVar = new k();
        kVar.a(aVarI);
        com.netease.nimlib.log.c.b.a.e("V2ChatroomLoginStateMachine", String.format("code: %s desc: %s", Integer.valueOf(i), str));
        this.n.a(kVar);
    }

    @Nullable
    private static com.netease.nimlib.v2.f.a a(com.netease.nimlib.v2.a.c.b.a<d> aVar, d.a aVar2) {
        if (aVar2 instanceof d.a.C0582a) {
            if ((aVar2.a() != null && (aVar2.a().getCause() instanceof SocketTimeoutException)) || (aVar2.a() instanceof SocketTimeoutException)) {
                return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_CONNECT_TIMEOUT.getCode());
            }
            if (aVar instanceof com.netease.nimlib.v2.a.c.b.b) {
                return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_CONNECT_FAILED.getCode());
            }
            return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_DISCONNECTED.getCode());
        }
        if (!(aVar2 instanceof d.a.b)) {
            return null;
        }
        if (((d.a.b) aVar2).b()) {
            return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_TIMEOUT.getCode());
        }
        return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_PROTOCOL_TIMEOUT.getCode());
    }
}
