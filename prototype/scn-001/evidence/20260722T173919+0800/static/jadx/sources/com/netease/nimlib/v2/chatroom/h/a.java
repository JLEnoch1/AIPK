package com.netease.nimlib.v2.chatroom.h;

import android.os.Handler;
import android.text.TextUtils;
import com.netease.nimlib.o.h;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17027c;
    private Handler h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, com.netease.nimlib.v2.i.b.b.a> f17025a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h<String> f17026b = new h<>(100);
    private Queue<String> d = new ConcurrentLinkedQueue();
    private List<V2NIMChatroomMessage> e = Collections.synchronizedList(new ArrayList());
    private long f = 0;
    private boolean g = false;
    private Runnable i = new Runnable() { // from class: com.netease.nimlib.v2.chatroom.h.a.2
        @Override // java.lang.Runnable
        public void run() {
            com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendingCache", "notifyRunnable run");
            a.this.e().removeCallbacks(a.this.i);
            a.this.d();
            a.this.g = false;
        }
    };

    public a(int i) {
        this.f17027c = i;
    }

    private void c() {
        com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendingCache", "clearMessages start");
        Handler handler = this.h;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            f();
        }
        this.e.clear();
        this.f = 0L;
        this.g = false;
        com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendingCache", "clearMessages end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.e.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.e.size());
        arrayList.addAll(this.e);
        this.e.clear();
        com.netease.nimlib.v2.chatroom.j.a.a(this.f17027c, arrayList);
        this.f = y.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized Handler e() {
        com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendingCache", "notifyThread start,notifyHandler = " + this.h);
        if (this.h == null) {
            this.h = com.netease.nimlib.c.b.a.c().a("RoomMessage_" + this.f17027c);
        }
        com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendingCache", "notifyThread end");
        return this.h;
    }

    private synchronized void f() {
        com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendingCache", "clearThread start");
        com.netease.nimlib.c.b.a.c().b("RoomMessage_" + this.f17027c);
        this.h = null;
        com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendingCache", "clearThread end");
    }

    public boolean b(String str) {
        return this.d.contains(str);
    }

    private void b() {
        this.d.clear();
    }

    public void a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (String str : list) {
            if (this.d.size() >= 500) {
                this.d.poll();
            }
            this.d.add(str);
        }
    }

    public void b(final List<V2NIMChatroomMessage> list) {
        if (list != null && !list.isEmpty()) {
            com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendingCache", "notifyChatRoomMessages message.size = " + list.size());
            e().post(new Runnable() { // from class: com.netease.nimlib.v2.chatroom.h.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendingCache", "notifyChatRoomMessages cache message");
                        a.this.e.addAll(list);
                        if (y.a() - a.this.f >= 300) {
                            com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendingCache", "notifyChatRoomMessages >= FREQUENCY");
                            a.this.d();
                            return;
                        }
                        com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSendingCache", "notifyChatRoomMessages hasPostDelay = " + a.this.g);
                        if (a.this.g) {
                            return;
                        }
                        a.this.e().postDelayed(a.this.i, 300L);
                        a.this.g = true;
                    } catch (ConcurrentModificationException e) {
                        com.netease.nimlib.log.c.b.a.f("ChatRoomMessageManager", "notify chat room messages error: " + e.getMessage());
                    }
                }
            });
            return;
        }
        com.netease.nimlib.log.c.b.a.f("V2ChatroomMessageSendingCache", "notifyChatRoomMessages messages is empty");
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.d.size() >= 500) {
            this.d.poll();
        }
        this.d.add(str);
    }

    public boolean b(V2NIMChatroomMessage v2NIMChatroomMessage) {
        if (v2NIMChatroomMessage == null) {
            return false;
        }
        return this.f17026b.b(v2NIMChatroomMessage.getMessageClientId());
    }

    public com.netease.nimlib.v2.i.b.b.a c(V2NIMChatroomMessage v2NIMChatroomMessage) {
        if (v2NIMChatroomMessage == null) {
            return null;
        }
        return this.f17025a.remove(v2NIMChatroomMessage.getMessageClientId());
    }

    public void a(V2NIMChatroomMessage v2NIMChatroomMessage) {
        if (v2NIMChatroomMessage == null) {
            return;
        }
        this.f17026b.a(v2NIMChatroomMessage.getMessageClientId());
    }

    public void a(V2NIMChatroomMessage v2NIMChatroomMessage, com.netease.nimlib.v2.i.b.b.a aVar) {
        if (v2NIMChatroomMessage == null || aVar == null) {
            return;
        }
        this.f17025a.put(v2NIMChatroomMessage.getMessageClientId(), aVar);
    }

    public synchronized void a() {
        b();
        c();
    }
}
