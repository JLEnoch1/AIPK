package com.netease.nimlib.sdk.v2.chatroom;

import android.content.Context;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.i.o;
import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;
import com.netease.nimlib.sdk.v2.chatroom.V2NIMChatroomClient;
import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomInfo;
import com.netease.nimlib.sdk.v2.chatroom.params.V2NIMChatroomEnterParams;
import com.netease.nimlib.sdk.v2.chatroom.result.V2NIMChatroomEnterResult;
import com.netease.nimlib.sdk.v2.storage.V2NIMStorageService;
import com.netease.nimlib.v2.a.c.b;
import com.netease.nimlib.v2.a.f;
import com.netease.nimlib.v2.chatroom.a;
import com.netease.nimlib.v2.chatroom.b.d;
import com.netease.nimlib.v2.g.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class V2NIMChatroomClient {
    private static final String TAG = "V2NIMChatroomClient";
    private static final Map<Integer, V2NIMChatroomClient> chatroomClientMap = new HashMap();
    private a chatroomCore;
    private V2NIMChatroomService chatroomService;
    private V2NIMStorageService chatroomStorageService;
    private final int instanceId;
    private final c proxyServiceFactory;
    private final b.a<d> stateMachineCallback;
    private final com.netease.nimlib.v2.chatroom.o.b chatroomServiceRemote = new com.netease.nimlib.v2.chatroom.o.b();
    private final com.netease.nimlib.v2.chatroom.o.c chatroomStorageServiceRemote = new com.netease.nimlib.v2.chatroom.o.c();

    private V2NIMChatroomClient() {
        b.a<d> aVar = new b.a<d>() { // from class: com.netease.nimlib.sdk.v2.chatroom.V2NIMChatroomClient.1
            @Override // com.netease.nimlib.v2.a.c.b.a
            public void onLogin(Object obj) {
                if (obj instanceof a) {
                    ((a) obj).p();
                }
            }

            @Override // com.netease.nimlib.v2.a.c.b.a
            public /* bridge */ /* synthetic */ void onLoginInfoChanged(f fVar, f fVar2, b bVar, Object obj) {
                onLoginInfoChanged((d) fVar, (d) fVar2, (b<d>) bVar, obj);
            }

            @Override // com.netease.nimlib.v2.a.c.b.a
            public void onLogout(Object obj) {
                if (obj instanceof a) {
                    a aVar2 = (a) obj;
                    com.netease.nimlib.log.c.b.a.d(V2NIMChatroomClient.TAG, "onLogout,roomClientId = " + aVar2.a());
                    com.netease.nimlib.v2.q.b bVarI = aVar2.i();
                    if (bVarI != null) {
                        bVarI.a();
                    }
                    com.netease.nimlib.v2.c.c cVarJ = aVar2.j();
                    if (cVarJ != null) {
                        cVarJ.a();
                    }
                    com.netease.nimlib.v2.e.b bVarK = aVar2.k();
                    if (bVarK != null) {
                        bVarK.a(aVar2.a());
                    }
                    aVar2.b();
                    if (obj == V2NIMChatroomClient.this.chatroomCore) {
                        V2NIMChatroomClient.this.chatroomCore = null;
                    }
                }
            }

            public void onLoginInfoChanged(d dVar, d dVar2, b<d> bVar, Object obj) {
                com.netease.nimlib.log.c.b.a.d(V2NIMChatroomClient.TAG, String.format("onLoginInfoChanged: %s -> %s", dVar, dVar2));
                if (obj instanceof a) {
                    a aVar2 = (a) obj;
                    aVar2.c();
                    aVar2.b();
                }
                V2NIMChatroomClient.this.chatroomCore = new a(com.netease.nimlib.c.b(), V2NIMChatroomClient.this.instanceId, this);
                V2NIMChatroomClient v2NIMChatroomClient = V2NIMChatroomClient.this;
                v2NIMChatroomClient.refreshChatroomCore(v2NIMChatroomClient.chatroomCore);
                V2NIMChatroomClient.this.chatroomCore.a(dVar2.c(), dVar2.g(), dVar2.h(), dVar2.i());
            }
        };
        this.stateMachineCallback = aVar;
        int iIdentityHashCode = System.identityHashCode(this);
        this.instanceId = iIdentityHashCode;
        this.proxyServiceFactory = new c(com.netease.nimlib.c.b(), iIdentityHashCode);
        a aVar2 = new a(com.netease.nimlib.c.b(), iIdentityHashCode, aVar);
        this.chatroomCore = aVar2;
        refreshChatroomCore(aVar2);
    }

    private void addChatroomClientListenerPri(V2NIMChatroomClientListener v2NIMChatroomClientListener) {
        if (com.netease.nimlib.c.m()) {
            a aVar = this.chatroomCore;
            if (aVar == null) {
                com.netease.nimlib.log.c.b.a.e(TAG, "addChatroomClientListener when chatroomCore == null");
            } else {
                com.netease.nimlib.v2.chatroom.j.a.a(aVar.a(), v2NIMChatroomClientListener);
            }
        }
    }

    public static synchronized void destroyAll() {
        int iA = o.a();
        com.netease.nimlib.n.a.a().a(iA, true, TAG, "destroyAll");
        Iterator<V2NIMChatroomClient> it = getInstanceList().iterator();
        while (it.hasNext()) {
            destroyInstance(it.next().getInstanceId());
        }
        com.netease.nimlib.n.a.a().a(iA, true);
    }

    public static synchronized void destroyInstance(int i) {
        int iA = o.a();
        com.netease.nimlib.n.a.a().a(iA, true, TAG, "destroyInstance");
        Map<Integer, V2NIMChatroomClient> map = chatroomClientMap;
        V2NIMChatroomClient v2NIMChatroomClient = map.get(Integer.valueOf(i));
        if (v2NIMChatroomClient != null) {
            v2NIMChatroomClient.exit();
            map.remove(Integer.valueOf(i));
        }
        com.netease.nimlib.n.a.a().a(iA, true);
    }

    public static Context getContext() {
        return com.netease.nimlib.c.b();
    }

    public static synchronized V2NIMChatroomClient getInstance(int i) {
        V2NIMChatroomClient v2NIMChatroomClient;
        int iA = o.a();
        com.netease.nimlib.n.a.a().a(iA, true, TAG, "getInstance");
        v2NIMChatroomClient = chatroomClientMap.get(Integer.valueOf(i));
        com.netease.nimlib.n.a.a().a(iA, true);
        return v2NIMChatroomClient;
    }

    public static synchronized List<V2NIMChatroomClient> getInstanceList() {
        ArrayList arrayList;
        int iA = o.a();
        com.netease.nimlib.n.a.a().a(iA, true, TAG, "getInstanceList");
        arrayList = new ArrayList(chatroomClientMap.values());
        com.netease.nimlib.n.a.a().a(iA, true);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$enter$0(int i, V2NIMSuccessCallback v2NIMSuccessCallback, V2NIMChatroomEnterResult v2NIMChatroomEnterResult) {
        com.netease.nimlib.n.a.a().a(i, false, V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS.getCode(), (Object) null);
        if (v2NIMSuccessCallback != null) {
            v2NIMSuccessCallback.onSuccess(v2NIMChatroomEnterResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$enter$1(int i, V2NIMFailureCallback v2NIMFailureCallback, V2NIMError v2NIMError) {
        com.netease.nimlib.n.a.a().a(i, false, v2NIMError.getCode(), (Object) null);
        if (v2NIMFailureCallback != null) {
            v2NIMFailureCallback.onFailure(v2NIMError);
        }
    }

    public static synchronized V2NIMChatroomClient newInstance() {
        V2NIMChatroomClient v2NIMChatroomClient;
        int iA = o.a();
        com.netease.nimlib.n.a.a().a(iA, true, TAG, "newInstance");
        v2NIMChatroomClient = new V2NIMChatroomClient();
        chatroomClientMap.put(Integer.valueOf(v2NIMChatroomClient.getInstanceId()), v2NIMChatroomClient);
        com.netease.nimlib.n.a.a().a(iA, true);
        return v2NIMChatroomClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshChatroomCore(a aVar) {
        com.netease.nimlib.v2.chatroom.c.a().a(this.instanceId, aVar);
        this.chatroomServiceRemote.a(aVar);
        this.chatroomStorageServiceRemote.a(aVar);
    }

    private void removeChatroomClientListenerPri(V2NIMChatroomClientListener v2NIMChatroomClientListener) {
        if (com.netease.nimlib.c.m()) {
            a aVar = this.chatroomCore;
            if (aVar == null) {
                com.netease.nimlib.log.c.b.a.e(TAG, "removeChatroomClientListener when chatroomCore == null");
            } else {
                com.netease.nimlib.v2.chatroom.j.a.b(aVar.a(), v2NIMChatroomClientListener);
            }
        }
    }

    public void addChatroomClientListener(V2NIMChatroomClientListener v2NIMChatroomClientListener) {
        int iA = o.a();
        com.netease.nimlib.n.a.a().a(iA, true, TAG, "addChatroomClientListener");
        addChatroomClientListenerPri(v2NIMChatroomClientListener);
        com.netease.nimlib.n.a.a().a(iA, true);
    }

    public void enter(String str, V2NIMChatroomEnterParams v2NIMChatroomEnterParams, final V2NIMSuccessCallback<V2NIMChatroomEnterResult> v2NIMSuccessCallback, final V2NIMFailureCallback v2NIMFailureCallback) {
        final int iA = o.a();
        com.netease.nimlib.n.a.a().a(iA, false, TAG, "enter");
        if (v2NIMChatroomEnterParams == null) {
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            v2NIMFailureCallback.onFailure(new com.netease.nimlib.v2.f.a(v2NIMErrorCode.getCode(), "enterParams is null"));
            com.netease.nimlib.n.a.a().a(iA, false, v2NIMErrorCode.getCode(), (Object) null);
        } else {
            if (this.chatroomCore == null) {
                a aVar = new a(com.netease.nimlib.c.b(), this.instanceId, this.stateMachineCallback);
                this.chatroomCore = aVar;
                refreshChatroomCore(aVar);
            }
            this.chatroomCore.a(str, v2NIMChatroomEnterParams, new V2NIMSuccessCallback() { // from class: b64
                @Override // com.netease.nimlib.sdk.v2.V2NIMSuccessCallback
                public final void onSuccess(Object obj) {
                    V2NIMChatroomClient.lambda$enter$0(iA, v2NIMSuccessCallback, (V2NIMChatroomEnterResult) obj);
                }
            }, new V2NIMFailureCallback() { // from class: c64
                @Override // com.netease.nimlib.sdk.v2.V2NIMFailureCallback
                public final void onFailure(V2NIMError v2NIMError) {
                    V2NIMChatroomClient.lambda$enter$1(iA, v2NIMFailureCallback, v2NIMError);
                }
            });
        }
    }

    public void exit() {
        int iA = o.a();
        com.netease.nimlib.n.a.a().a(iA, false, TAG, "exit");
        if (this.chatroomCore != null) {
            i.a().b().b(this.chatroomCore);
            this.chatroomCore.c();
            this.chatroomCore = null;
        }
        com.netease.nimlib.n.a.a().a(iA, false, V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS.getCode(), (Object) null);
    }

    public V2NIMChatroomInfo getChatroomInfo() {
        int iA = o.a();
        com.netease.nimlib.n.a.a().a(iA, true, TAG, "getChatroomInfo");
        a aVar = this.chatroomCore;
        V2NIMChatroomInfo v2NIMChatroomInfoO = aVar == null ? null : aVar.o();
        com.netease.nimlib.n.a.a().a(iA, true);
        return v2NIMChatroomInfoO;
    }

    public V2NIMChatroomService getChatroomService() {
        int iA = o.a();
        com.netease.nimlib.n.a.a().a(iA, true, TAG, "getChatroomService");
        if (this.chatroomService == null) {
            this.chatroomService = (V2NIMChatroomService) this.proxyServiceFactory.a(V2NIMChatroomService.class, this.chatroomServiceRemote);
        }
        com.netease.nimlib.n.a.a().a(iA, true);
        return this.chatroomService;
    }

    public int getInstanceId() {
        int iA = o.a();
        com.netease.nimlib.n.a.a().a(iA, true, TAG, "getInstanceId");
        com.netease.nimlib.n.a.a().a(iA, true);
        return this.instanceId;
    }

    public V2NIMStorageService getStorageService() {
        int iA = o.a();
        com.netease.nimlib.n.a.a().a(iA, true, TAG, "getStorageService");
        if (this.chatroomStorageService == null) {
            this.chatroomStorageService = (V2NIMStorageService) this.proxyServiceFactory.a(V2NIMStorageService.class, this.chatroomStorageServiceRemote);
        }
        com.netease.nimlib.n.a.a().a(iA, true);
        return this.chatroomStorageService;
    }

    public void removeChatroomClientListener(V2NIMChatroomClientListener v2NIMChatroomClientListener) {
        int iA = o.a();
        com.netease.nimlib.n.a.a().a(iA, true, TAG, "removeChatroomClientListener");
        removeChatroomClientListenerPri(v2NIMChatroomClientListener);
        com.netease.nimlib.n.a.a().a(iA, true);
    }
}
