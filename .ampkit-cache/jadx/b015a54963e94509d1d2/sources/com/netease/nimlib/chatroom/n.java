package com.netease.nimlib.chatroom;

import android.os.SystemClock;
import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.chatroom.m;
import com.netease.nimlib.push.net.d;
import com.netease.nimlib.sdk.ModeCode;
import com.netease.nimlib.sdk.chatroom.model.EnterChatRoomData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, com.netease.nimlib.push.net.d> f15007a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f15008b;

    public interface a {
        void a(a.C0543a c0543a);

        void a(String str, int i);

        void b(String str, int i);
    }

    n(a aVar) {
        this.f15008b = aVar;
    }

    boolean c() {
        return !this.f15007a.isEmpty();
    }

    List<String> d() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f15007a) {
            arrayList.addAll(this.f15007a.keySet());
        }
        return arrayList;
    }

    int e() {
        int size;
        synchronized (this.f15007a) {
            size = this.f15007a.size();
        }
        return size;
    }

    String f() {
        if (!c()) {
            return null;
        }
        List<String> listD = d();
        if (listD.isEmpty()) {
            return null;
        }
        return listD.get(0);
    }

    private void b(String str) {
        com.netease.nimlib.push.net.d dVar;
        synchronized (this.f15007a) {
            dVar = this.f15007a.get(str);
        }
        if (dVar != null) {
            dVar.c();
        }
    }

    private d.a c(final String str) {
        return new d.a() { // from class: com.netease.nimlib.chatroom.n.1
            @Override // com.netease.nimlib.push.net.d.a
            public void a() {
            }

            @Override // com.netease.nimlib.push.net.d.a
            public void a(int i, Throwable th) {
                if (n.this.f15008b != null) {
                    n.this.f15008b.a(str, i);
                }
                if (i == 2) {
                    m.a().d(str);
                }
                com.netease.nimlib.push.net.d dVar = (com.netease.nimlib.push.net.d) n.this.f15007a.get(str);
                if (dVar != null) {
                    com.netease.nimlib.n.c.a().a(str, dVar.b());
                }
            }

            @Override // com.netease.nimlib.push.net.d.a
            public void b() {
                m.a().c(str);
            }

            @Override // com.netease.nimlib.push.net.d.a
            public void a(a.C0543a c0543a) {
                com.netease.nimlib.push.packet.a aVar;
                if (n.this.f15008b != null) {
                    if (c0543a != null && (aVar = c0543a.f14604a) != null) {
                        aVar.a(SystemClock.elapsedRealtime());
                        c0543a.f14604a.a(str);
                    }
                    n.this.f15008b.a(c0543a);
                }
            }
        };
    }

    void a() {
        if (this.f15007a.size() == 0) {
            return;
        }
        synchronized (this.f15007a) {
            String str = com.netease.nimlib.l.e() == ModeCode.IM ? "SDK logined" : "network available";
            for (Map.Entry<String, com.netease.nimlib.push.net.d> entry : this.f15007a.entrySet()) {
                String key = entry.getKey();
                if (entry.getValue().d()) {
                    com.netease.nimlib.log.b.g("no need to reconnect room link after" + str + ", as link is always connected, room id=" + key);
                } else {
                    com.netease.nimlib.log.b.g("reconnect room link after " + str + ", room id=" + key);
                    entry.getValue().c();
                    EnterChatRoomData enterChatRoomDataK = c.a().k(key);
                    com.netease.nimlib.n.c.a().b(key, enterChatRoomDataK == null ? null : enterChatRoomDataK.getAccount(), true);
                    com.netease.nimlib.push.net.lbs.b bVarA = m.a().a(key);
                    if (bVarA == null || !bVarA.a()) {
                        b(key, c.a().l(key), c.a().m(key));
                    } else {
                        com.netease.nimlib.log.b.g("reconnect room link " + key + ", address=" + bVarA.toString() + ", total room links count is " + this.f15007a.size());
                        entry.getValue().a(bVarA);
                    }
                }
            }
        }
    }

    private void b(List<String> list) {
        synchronized (this.f15007a) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                com.netease.nimlib.push.net.d dVar = this.f15007a.get(it.next());
                if (dVar != null) {
                    dVar.c();
                }
            }
        }
    }

    void b() {
        synchronized (this.f15007a) {
            Iterator<com.netease.nimlib.push.net.d> it = this.f15007a.values().iterator();
            while (it.hasNext()) {
                it.next().c();
            }
            this.f15007a.clear();
            com.netease.nimlib.log.b.g("quit all room links");
        }
    }

    private void b(final String str, boolean z, final String str2) {
        a aVar = this.f15008b;
        if (aVar != null) {
            aVar.a(str, 1);
        }
        m.a().a(str, new m.a() { // from class: com.netease.nimlib.chatroom.t
            @Override // com.netease.nimlib.chatroom.m.a
            public final void onGetRoomToken(int i) {
                this.f15020a.a(str, str2, i);
            }
        }, z);
    }

    boolean a(String str, boolean z, String str2) {
        com.netease.nimlib.push.net.lbs.b bVarA = m.a().a(str);
        if (bVarA != null && bVarA.a()) {
            a(str);
            com.netease.nimlib.push.net.d dVar = new com.netease.nimlib.push.net.d(c(str), d.b.ROOM, str, str2);
            synchronized (this.f15007a) {
                this.f15007a.put(str, dVar);
                com.netease.nimlib.log.b.g("connect room link " + str + ", address=" + bVarA.toString() + ", total room links count is " + this.f15007a.size());
            }
            return dVar.a(bVarA);
        }
        b(str, z, str2);
        return true;
    }

    void a(boolean z) {
        synchronized (this.f15007a) {
            Iterator<com.netease.nimlib.push.net.d> it = this.f15007a.values().iterator();
            while (it.hasNext()) {
                it.next().c();
            }
            if (z) {
                this.f15007a.clear();
            }
        }
    }

    void a(String str) {
        b(str);
        synchronized (this.f15007a) {
            com.netease.nimlib.push.net.d dVarRemove = this.f15007a.remove(str);
            if (dVarRemove != null) {
                dVarRemove.f();
                com.netease.nimlib.log.b.g("quit room link " + str + ", total room links count is " + this.f15007a.size());
            }
        }
    }

    void a(List<String> list) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return;
        }
        b(list);
        synchronized (this.f15007a) {
            for (String str : list) {
                com.netease.nimlib.push.net.d dVarRemove = this.f15007a.remove(str);
                if (dVarRemove != null) {
                    dVarRemove.f();
                    com.netease.nimlib.log.b.g("quit room link " + str);
                }
            }
            com.netease.nimlib.log.b.g("total room links count is " + this.f15007a.size());
        }
    }

    void a(com.netease.nimlib.ipc.a.d dVar, String str) {
        com.netease.nimlib.push.net.d dVarA = a(dVar.b(), str);
        if (dVarA != null) {
            com.netease.nimlib.n.g.a().a(dVar);
            dVarA.a(dVar);
        } else {
            com.netease.nimlib.log.c.b.a.d("LM", "can not find link client to send");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, int i) {
        if (i == 200) {
            a(str, false, str2);
            return;
        }
        com.netease.nimlib.log.b.g("request room link ip addresses failed, resCode=" + i + ", room id=" + str);
        a aVar = this.f15008b;
        if (aVar != null) {
            aVar.b(str, i);
        }
    }

    private com.netease.nimlib.push.net.d a(com.netease.nimlib.push.packet.a aVar, String str) {
        com.netease.nimlib.push.net.d dVar;
        if ((aVar.j() != 13 || aVar.k() == 1) && !q.a(aVar)) {
            return null;
        }
        synchronized (this.f15007a) {
            dVar = this.f15007a.get(str);
        }
        return dVar;
    }
}
