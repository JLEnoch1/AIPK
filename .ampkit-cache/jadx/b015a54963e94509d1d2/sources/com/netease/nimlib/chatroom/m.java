package com.netease.nimlib.chatroom;

import com.netease.nimlib.sdk.chatroom.model.EnterChatRoomData;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class m {
    private static m d = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, com.netease.nimlib.push.net.lbs.d> f14996a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, b> f14998c = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, String> f14997b = new HashMap();

    interface a {
        void onGetRoomToken(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f15001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f15002b;

        private b() {
        }
    }

    private m() {
    }

    private void e(String str) {
        synchronized (this.f14998c) {
            this.f14998c.remove(str);
        }
    }

    public String b(String str) {
        if (this.f14997b.containsKey(str)) {
            return this.f14997b.get(str);
        }
        return null;
    }

    void c(String str) {
        com.netease.nimlib.push.net.lbs.d dVar;
        synchronized (this.f14996a) {
            dVar = this.f14996a.get(str);
        }
        if (dVar != null) {
            dVar.a();
        }
    }

    void d(String str) {
        synchronized (this.f14996a) {
            this.f14996a.remove(str);
        }
    }

    public static m a() {
        return d;
    }

    void a(String str, a aVar, boolean z) {
        final b bVar = new b();
        bVar.f15001a = str;
        bVar.f15002b = aVar;
        a(str, bVar);
        int iA = com.netease.nimlib.c.h().a() / 1000;
        if (iA < 15) {
            iA = 15;
        }
        if (z) {
            final EnterChatRoomData enterChatRoomDataK = c.a().k(str);
            com.netease.nimlib.c.b.a.c().b().post(new Runnable() { // from class: com.netease.nimlib.chatroom.s
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15017a.a(enterChatRoomDataK, bVar);
                }
            });
        } else {
            com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.push.a.b.f(str), new com.netease.nimlib.biz.g.a(0, iA)) { // from class: com.netease.nimlib.chatroom.m.1
                @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                public void a(com.netease.nimlib.biz.e.a aVar2) {
                    m.this.a((com.netease.nimlib.push.a.c.h) aVar2, bVar);
                }
            });
        }
        com.netease.nimlib.log.b.g("send room token request, set timeout=" + (iA * 1000) + ", room id=" + str + ", independent=" + z);
    }

    public void b() {
        synchronized (this.f14996a) {
            this.f14996a.clear();
            com.netease.nimlib.log.b.g("enter chat room with %s, clear room link");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(EnterChatRoomData enterChatRoomData, b bVar) {
        a(a(enterChatRoomData), bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.netease.nimlib.push.a.c.h hVar, b bVar) {
        if (hVar.n()) {
            a(bVar.f15001a, hVar.a());
        }
        a aVar = bVar.f15002b;
        if (aVar != null) {
            aVar.onGetRoomToken(hVar.r());
            bVar.f15002b = null;
        }
        e(bVar.f15001a);
    }

    com.netease.nimlib.push.net.lbs.b a(String str) {
        com.netease.nimlib.push.net.lbs.d dVar;
        synchronized (this.f14996a) {
            dVar = this.f14996a.get(str);
        }
        if (dVar == null) {
            return null;
        }
        String strB = dVar.b();
        this.f14997b.put(str, strB);
        return new com.netease.nimlib.push.net.lbs.b(strB);
    }

    private void a(String str, b bVar) {
        synchronized (this.f14998c) {
            this.f14998c.put(str, bVar);
        }
    }

    private void a(String str, List<String> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        com.netease.nimlib.n.c.a().a(str, list);
        com.netease.nimlib.push.net.lbs.d dVar = new com.netease.nimlib.push.net.lbs.d(str, null, null, 3);
        dVar.a((String[]) list.toArray(new String[list.size()]));
        synchronized (this.f14996a) {
            this.f14996a.put(str, dVar);
        }
    }

    private com.netease.nimlib.push.a.c.h a(EnterChatRoomData enterChatRoomData) {
        com.netease.nimlib.push.a.c.h hVar = new com.netease.nimlib.push.a.c.h();
        com.netease.nimlib.push.packet.a aVar = new com.netease.nimlib.push.packet.a();
        hVar.a(aVar);
        boolean z = true;
        try {
            List<String> chatRoomLinkAddresses = enterChatRoomData.getIndependentModeCallback().getChatRoomLinkAddresses(enterChatRoomData.getRoomId(), enterChatRoomData.isIndependentMode() ? null : enterChatRoomData.getAccount());
            if (chatRoomLinkAddresses != null && !chatRoomLinkAddresses.isEmpty()) {
                hVar.a(chatRoomLinkAddresses);
                com.netease.nimlib.log.b.g("get room token from app success, tokens are " + Arrays.toString(chatRoomLinkAddresses.toArray()));
                z = false;
            } else {
                com.netease.nimlib.log.b.g("get room token from app failed, as get empty, roomId=" + enterChatRoomData.getRoomId());
            }
        } catch (Throwable th) {
            th.printStackTrace();
            if (enterChatRoomData == null) {
                com.netease.nimlib.log.b.g("get room token from app exception, enter room data is null! Maybe the room has been reset before");
            } else {
                com.netease.nimlib.log.b.g("get room token from app exception, roomId=" + enterChatRoomData.getRoomId() + ", error=" + th.getMessage() + ", maybe the callback throws exception!");
            }
        }
        if (z) {
            aVar.a(1001);
        }
        return hVar;
    }
}
