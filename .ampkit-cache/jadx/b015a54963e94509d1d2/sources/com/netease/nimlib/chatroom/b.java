package com.netease.nimlib.chatroom;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.push.b;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomInfo;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMember;
import com.netease.nimlib.sdk.chatroom.model.EnterChatRoomData;
import com.netease.nimlib.sdk.chatroom.model.EnterChatRoomResultData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f14890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n f14891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f14892c;
    private Map<String, a> d = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    static class a extends b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f14893a;
        private com.netease.nimlib.chatroom.c.e d;

        a(String str, com.netease.nimlib.chatroom.c.e eVar) {
            this.f14893a = str;
            this.d = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strB = m.a().b(this.f14893a);
            if (TextUtils.isEmpty(strB)) {
                com.netease.nimlib.log.b.t(String.format("StopEnterChatRoomRunnable traceTask linkAddress == null roomId == " + this.f14893a, new Object[0]));
            } else {
                com.netease.nimlib.net.trace.a.c().a(strB, this.f14893a);
            }
            if (c.a().e(this.f14893a) == StatusCode.LOGINING) {
                com.netease.nimlib.log.b.g("chat room login request timeout");
                a.C0543a c0543aA = a.C0543a.a(this.d.i(), TTAdConstant.INTERACTION_TYPE_CODE);
                c0543aA.f14604a.a(this.f14893a);
                d.e().a(c0543aA);
                m.a().c(this.f14893a);
            }
        }
    }

    b() {
    }

    private void b(EnterChatRoomData enterChatRoomData) {
        String roomId = enterChatRoomData.getRoomId();
        b(roomId, StatusCode.LOGINING);
        com.netease.nimlib.chatroom.c.e eVar = enterChatRoomData.isIndependentMode() ? new com.netease.nimlib.chatroom.c.e(e.a(enterChatRoomData, true), e.c(enterChatRoomData)) : new com.netease.nimlib.chatroom.c.e(e.a(enterChatRoomData, false), e.b(enterChatRoomData));
        eVar.i().a(p.a());
        d.e().a(eVar, roomId);
        a(roomId, eVar);
    }

    private void c(String str, int i) {
        if (c.a().q(str)) {
            return;
        }
        boolean zA = e.a(str, i);
        com.netease.nimlib.log.b.g("check and reconnect, resCode=" + i + ", needReconnect=" + zA + ", room id=" + str);
        i iVarR = c.a().r(str);
        if (iVarR == null) {
            com.netease.nimlib.log.b.g("unable to check and reconnect! as task is not exist! roomId=" + str);
            return;
        }
        if (zA) {
            if (iVarR.c()) {
                return;
            }
            com.netease.nimlib.log.b.g("chat room reconnect failed, room id=" + str);
            return;
        }
        iVarR.b();
        com.netease.nimlib.log.b.g("cancel room auto reconnect, as resCode=" + i + ", room id=" + str);
    }

    private void e(String str) {
        if (c.a().l(str)) {
            com.netease.nimlib.net.a.b.a.a().a(c.a().m(str), str);
        }
    }

    void a(Context context, n nVar) {
        this.f14890a = context;
        this.f14891b = nVar;
    }

    a d(String str) {
        a aVar = this.d.get(str);
        if (aVar != null) {
            c().removeCallbacks(aVar);
            this.d.remove(str);
        }
        return aVar;
    }

    public void a() {
        this.f14891b = null;
        this.f14892c = null;
    }

    public void a(EnterChatRoomData enterChatRoomData) {
        com.netease.nimlib.log.b.g("enter chat room " + enterChatRoomData.getRoomId());
        c.a().d(enterChatRoomData.getRoomId());
        c.a().a(enterChatRoomData.getRoomId(), c());
        c.a().o(enterChatRoomData.getRoomId());
        c.a().a(enterChatRoomData.getRoomId(), enterChatRoomData);
        a(enterChatRoomData.getRoomId(), enterChatRoomData.isIndependentMode(), enterChatRoomData.getAppKey());
    }

    public void c(String str) {
        com.netease.nimlib.chatroom.a.a aVarA = com.netease.nimlib.chatroom.a.b.d().a(str);
        if (aVarA != null) {
            aVarA.b();
        }
        com.netease.nimlib.chatroom.c.f fVar = new com.netease.nimlib.chatroom.c.f();
        fVar.i().a(p.a());
        d.e().a(fVar, str);
    }

    private boolean b(String str, StatusCode statusCode) {
        StatusCode statusCodeE = c.a().e(str);
        if (statusCodeE != null && statusCodeE == statusCode) {
            return false;
        }
        com.netease.nimlib.log.b.g("chat room " + str + " status changed to " + statusCode);
        c.a().a(str, statusCode);
        d.e().a(statusCodeE, statusCode, str);
        return true;
    }

    void a(String str, boolean z, String str2) {
        if (this.f14891b == null) {
            com.netease.nimlib.log.c.b.a.d("ChatRoomAuthManager", "should call startup before connect");
        } else {
            b(str, StatusCode.CONNECTING);
            this.f14891b.a(str, z, str2);
        }
    }

    private Handler c() {
        if (this.f14892c == null) {
            this.f14892c = com.netease.nimlib.c.b.a.b(this.f14890a);
        }
        return this.f14892c;
    }

    void b(String str) {
        i iVarR;
        if (c.a().c(str)) {
            boolean zC = com.netease.nimlib.o.p.c(this.f14890a);
            if (zC) {
                String strB = m.a().b(str);
                if (TextUtils.isEmpty(strB)) {
                    com.netease.nimlib.log.b.t(String.format("onConnectionBroken traceTask linkAddress == null roomId == " + str, new Object[0]));
                } else {
                    com.netease.nimlib.net.trace.a.c().b(strB, str);
                }
            }
            StatusCode statusCodeE = c.a().e(str);
            StatusCode statusCode = zC ? StatusCode.UNLOGIN : StatusCode.NET_BROKEN;
            if (statusCodeE != null && ((statusCodeE == StatusCode.CONNECTING || statusCodeE == StatusCode.LOGINING) && statusCode.shouldReLogin() && c.a().q(str))) {
                a(str, statusCode);
                return;
            }
            b(str, TTAdConstant.VIDEO_COVER_URL_CODE);
            b(str, statusCode);
            if (!e.a(str, TTAdConstant.VIDEO_COVER_URL_CODE) || (iVarR = c.a().r(str)) == null) {
                return;
            }
            iVarR.c();
        }
    }

    void a(String str, int i) {
        if (i == 408) {
            com.netease.nimlib.log.b.g("on enter chat room failed, as get ip address timeout 408, room id=" + str);
        } else {
            com.netease.nimlib.log.b.g("on enter chat room failed, as get ip address failed, resCode=" + i + ", room id=" + str);
        }
        StatusCode statusCodeE = c.a().e(str);
        if (statusCodeE == null || statusCodeE != StatusCode.CONNECTING) {
            return;
        }
        StatusCode statusCode = StatusCode.UNLOGIN;
        a(str, i, statusCode, null, null);
        b(str, statusCode);
        if (c.a().q(str)) {
            d.e().b(str);
        } else {
            c(str, i);
        }
    }

    private void a(String str, StatusCode statusCode) {
        com.netease.nimlib.log.b.g("on enter chat room failed, as link DISCONNECTED, room id=" + str);
        a(str, TTAdConstant.VIDEO_COVER_URL_CODE, statusCode, null, null);
        b(str, statusCode);
        d.e().b(str);
    }

    void a(String str) {
        EnterChatRoomData enterChatRoomDataK = c.a().k(str);
        if (enterChatRoomDataK == null || !enterChatRoomDataK.isValid()) {
            return;
        }
        b(enterChatRoomDataK);
    }

    void b(String str, int i) {
        c.a().a(str, i);
        com.netease.nimlib.log.b.g("on save enter room error code, roomId=" + str + ", code=" + i);
    }

    void a(String str, com.netease.nimlib.chatroom.d.k kVar) {
        ChatRoomInfo chatRoomInfo;
        ChatRoomMember chatRoomMember;
        com.netease.nimlib.log.b.g("on enter chat room response, resCode=" + kVar.r() + ", room id=" + str);
        StatusCode statusCodeE = c.a().e(str);
        if (statusCodeE == null || statusCodeE != StatusCode.LOGINING) {
            return;
        }
        d(str);
        if (kVar.n()) {
            if (c.a().l(str)) {
                d.e().c();
            }
            c.a().p(str);
            c.a().s(str);
            ChatRoomInfo chatRoomInfoB = e.b(kVar.a());
            ChatRoomMember chatRoomMemberA = e.a(kVar.b());
            chatRoomMemberA.setRoomId(str);
            com.netease.nimlib.push.packet.b.c cVarC = kVar.c();
            if (cVarC != null) {
                com.netease.nimlib.chatroom.a.b.d().a(str, cVarC);
            }
            e(str);
            chatRoomInfo = chatRoomInfoB;
            chatRoomMember = chatRoomMemberA;
        } else {
            chatRoomInfo = null;
            chatRoomMember = null;
        }
        StatusCode statusCodeStatusOfResCode = StatusCode.statusOfResCode(kVar.r());
        a(str, kVar.r(), statusCodeStatusOfResCode, chatRoomInfo, chatRoomMember);
        b(str, statusCodeStatusOfResCode);
        if (kVar.n()) {
            return;
        }
        if (c.a().q(str)) {
            d.e().b(str);
        } else {
            c(str, kVar.r());
        }
    }

    void b() {
        ArrayList arrayList = new ArrayList(this.d.keySet());
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            d((String) it.next());
        }
    }

    private void a(String str, int i, StatusCode statusCode, ChatRoomInfo chatRoomInfo, ChatRoomMember chatRoomMember) {
        b(str, i);
        d.e().a(new EnterChatRoomResultData(str, i, statusCode, chatRoomInfo, chatRoomMember, chatRoomMember != null ? chatRoomMember.getAccount() : null));
    }

    void a(boolean z) {
        i iVarR;
        if (z && com.netease.nimlib.l.d()) {
            List<String> listC = c.a().c();
            if (listC.size() > 0) {
                com.netease.nimlib.log.b.g("app on foreground, sdk logined, should reconnect room counts=" + listC.size());
                for (String str : listC) {
                    if (e.a(str, TTAdConstant.VIDEO_COVER_URL_CODE) && (iVarR = c.a().r(str)) != null) {
                        iVarR.c();
                    }
                }
            }
        }
    }

    private void a(String str, com.netease.nimlib.chatroom.c.e eVar) {
        d(str);
        a aVar = new a(str, eVar);
        this.d.put(str, aVar);
        com.netease.nimlib.log.b.g("send enter room request, set timeout=" + aVar.b() + ", room id=" + str);
        aVar.a();
        c().postDelayed(aVar, (long) aVar.b());
    }

    void a(List<String> list) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            d(it.next());
        }
    }
}
