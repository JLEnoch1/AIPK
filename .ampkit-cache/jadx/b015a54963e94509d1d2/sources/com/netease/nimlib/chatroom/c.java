package com.netease.nimlib.chatroom;

import android.os.Handler;
import android.text.TextUtils;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMemberUpdate;
import com.netease.nimlib.sdk.chatroom.model.EnterChatRoomData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, StatusCode> f14899a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Integer> f14900b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, com.netease.nimlib.i.l> f14901c = new ConcurrentHashMap();
    private final Map<String, Boolean> d = new ConcurrentHashMap();
    private final Map<String, f> e = new ConcurrentHashMap();
    private final Map<String, EnterChatRoomData> f = new ConcurrentHashMap();
    private final Map<String, Runnable> g = new ConcurrentHashMap();
    private final Map<String, Boolean> h = new ConcurrentHashMap();
    private final Map<String, i> i = new ConcurrentHashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f14902a = new c();
    }

    public static c a() {
        return a.f14902a;
    }

    public void b() {
        this.f14899a.clear();
        this.f14900b.clear();
        this.f14901c.clear();
        this.f.clear();
        this.g.clear();
        this.h.clear();
        this.d.clear();
        Iterator<Map.Entry<String, i>> it = this.i.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().a();
        }
        this.i.clear();
        Iterator<Map.Entry<String, f>> it2 = this.e.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().a();
        }
        this.e.clear();
    }

    public boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return this.f14899a.containsKey(str);
    }

    void d(String str) {
        this.f14899a.put(str, StatusCode.UNLOGIN);
        this.f14900b.put(str, 200);
        this.d.put(str, Boolean.FALSE);
    }

    public StatusCode e(String str) {
        return this.f14899a.get(str);
    }

    public int f(String str) {
        Integer num = this.f14900b.get(str);
        if (num == null) {
            return 200;
        }
        return num.intValue();
    }

    void g(String str) {
        this.d.put(str, Boolean.TRUE);
    }

    boolean h(String str) {
        return Boolean.TRUE.equals(this.d.get(str));
    }

    com.netease.nimlib.i.l i(String str) {
        return this.f14901c.get(str);
    }

    void j(String str) {
        this.f14901c.remove(str);
    }

    EnterChatRoomData k(String str) {
        return this.f.get(str);
    }

    public boolean l(String str) {
        EnterChatRoomData enterChatRoomData;
        return (str == null || (enterChatRoomData = this.f.get(str)) == null || !enterChatRoomData.isIndependentMode()) ? false : true;
    }

    public String m(String str) {
        EnterChatRoomData enterChatRoomData = this.f.get(str);
        if (enterChatRoomData == null) {
            return null;
        }
        return enterChatRoomData.getAppKey();
    }

    public String n(String str) {
        Collection<EnterChatRoomData> collectionValues = this.f.values();
        if (com.netease.nimlib.o.f.c((Collection) collectionValues)) {
            return null;
        }
        for (EnterChatRoomData enterChatRoomData : collectionValues) {
            if (TextUtils.equals(str, enterChatRoomData.getAppKey())) {
                return enterChatRoomData.getRoomId();
            }
        }
        return null;
    }

    void o(String str) {
        this.h.put(str, Boolean.TRUE);
    }

    void p(String str) {
        this.h.put(str, Boolean.FALSE);
    }

    boolean q(String str) {
        return Boolean.TRUE.equals(this.h.get(str));
    }

    i r(String str) {
        return this.i.get(str);
    }

    void s(String str) {
        i iVar = this.i.get(str);
        if (iVar != null) {
            iVar.a();
        }
    }

    Runnable t(String str) {
        return this.g.get(str);
    }

    public f u(String str) {
        if (str == null) {
            com.netease.nimlib.log.b.g("getMessageManager, room id is null");
        }
        if (!this.e.containsKey(str)) {
            this.e.put(str, new f(str));
        }
        return this.e.get(str);
    }

    void a(List<String> list) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            com.netease.nimlib.log.b.g("cancel clear chat rooms, room list is empty");
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    Collection<Runnable> e() {
        return this.g.values();
    }

    List<String> c() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, StatusCode> entry : this.f14899a.entrySet()) {
            if (entry.getValue().shouldReLogin()) {
                arrayList.add(entry.getKey());
            }
        }
        return arrayList;
    }

    void d() {
        Iterator<Map.Entry<String, i>> it = this.i.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().b();
        }
    }

    void a(String str) {
        if (str == null) {
            com.netease.nimlib.log.b.g("clear chat room cache throw exception, room id is null");
            return;
        }
        this.f14899a.remove(str);
        this.f14900b.remove(str);
        this.f14901c.remove(str);
        this.f.remove(str);
        this.g.remove(str);
        this.h.remove(str);
        this.d.remove(str);
        s(str);
        this.i.remove(str);
    }

    public void b(String str) {
        com.netease.nimlib.log.b.g("clearRoomEnterCache roomId = " + str);
        this.f14901c.remove(str);
        this.f.remove(str);
        s(str);
        this.i.remove(str);
    }

    void a(String str, StatusCode statusCode) {
        this.f14899a.put(str, statusCode);
    }

    void a(String str, int i) {
        this.f14900b.put(str, Integer.valueOf(i));
    }

    void a(String str, com.netease.nimlib.i.l lVar) {
        this.f14901c.put(str, lVar);
    }

    void a(String str, EnterChatRoomData enterChatRoomData) {
        this.f.put(str, enterChatRoomData);
    }

    List<Runnable> b(List<String> list) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            Runnable runnable = this.g.get(it.next());
            if (runnable != null) {
                arrayList.add(runnable);
            }
        }
        return arrayList;
    }

    public void a(String str, ChatRoomMemberUpdate chatRoomMemberUpdate) {
        EnterChatRoomData enterChatRoomDataK = k(str);
        if (enterChatRoomDataK == null || chatRoomMemberUpdate == null) {
            return;
        }
        enterChatRoomDataK.setNick(chatRoomMemberUpdate.getNick());
        enterChatRoomDataK.setAvatar(chatRoomMemberUpdate.getAvatar());
        enterChatRoomDataK.setExtension(chatRoomMemberUpdate.getExtension());
    }

    void a(String str, Handler handler) {
        s(str);
        this.i.put(str, new i(str, handler));
    }

    void a(String str, Runnable runnable) {
        this.g.put(str, runnable);
    }
}
