package com.netease.nimlib.chatroom;

import android.os.Handler;
import android.text.TextUtils;
import com.netease.nimlib.o.y;
import com.netease.nimlib.session.IMMessageImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14983a;
    private Handler f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue<String> f14984b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<IMMessageImpl> f14985c = Collections.synchronizedList(new ArrayList());
    private long d = 0;
    private boolean e = false;
    private Runnable g = new Runnable() { // from class: com.netease.nimlib.chatroom.f.2
        @Override // java.lang.Runnable
        public void run() {
            com.netease.nimlib.log.c.b.a.d("ChatRoomMessageManager", "notifyRunnable run");
            f.this.e().removeCallbacks(f.this.g);
            f.this.d();
            f.this.e = false;
        }
    };

    public f(String str) {
        this.f14983a = str;
    }

    private void c() {
        com.netease.nimlib.log.c.b.a.d("ChatRoomMessageManager", "clearMessages start");
        Handler handler = this.f;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            f();
        }
        this.f14985c.clear();
        this.d = 0L;
        this.e = false;
        com.netease.nimlib.log.c.b.a.d("ChatRoomMessageManager", "clearMessages end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.f14985c.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f14985c.size());
        arrayList.addAll(this.f14985c);
        this.f14985c.clear();
        l.a(arrayList);
        this.d = y.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized Handler e() {
        com.netease.nimlib.log.c.b.a.d("ChatRoomMessageManager", "notifyThread start,notifyHandler = " + this.f);
        if (this.f == null) {
            this.f = com.netease.nimlib.c.b.a.c().a("RoomMessage_" + this.f14983a);
        }
        com.netease.nimlib.log.c.b.a.d("ChatRoomMessageManager", "notifyThread end");
        return this.f;
    }

    private synchronized void f() {
        com.netease.nimlib.log.c.b.a.d("ChatRoomMessageManager", "clearThread start");
        com.netease.nimlib.c.b.a.c().b("RoomMessage_" + this.f14983a);
        this.f = null;
        com.netease.nimlib.log.c.b.a.d("ChatRoomMessageManager", "clearThread end");
    }

    public boolean b(String str) {
        return this.f14984b.contains(str);
    }

    private void b() {
        this.f14984b.clear();
    }

    public synchronized void a() {
        b();
        c();
    }

    public void b(final List<IMMessageImpl> list) {
        if (list != null && !list.isEmpty()) {
            com.netease.nimlib.log.c.b.a.d("ChatRoomMessageManager", "notifyChatRoomMessages message.size = " + list.size());
            e().post(new Runnable() { // from class: com.netease.nimlib.chatroom.f.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.netease.nimlib.log.c.b.a.d("ChatRoomMessageManager", "notifyChatRoomMessages cache message");
                        f.this.f14985c.addAll(list);
                        if (y.a() - f.this.d >= 300) {
                            com.netease.nimlib.log.c.b.a.d("ChatRoomMessageManager", "notifyChatRoomMessages >= FREQUENCY");
                            f.this.d();
                            return;
                        }
                        com.netease.nimlib.log.c.b.a.d("ChatRoomMessageManager", "notifyChatRoomMessages hasPostDelay = " + f.this.e);
                        if (f.this.e) {
                            return;
                        }
                        f.this.e().postDelayed(f.this.g, 300L);
                        f.this.e = true;
                    } catch (ConcurrentModificationException e) {
                        com.netease.nimlib.log.c.b.a.f("ChatRoomMessageManager", "notify chat room messages error: " + e.getMessage());
                    }
                }
            });
            return;
        }
        com.netease.nimlib.log.c.b.a.f("ChatRoomMessageManager", "notifyChatRoomMessages messages is empty");
    }

    public void a(List<IMMessageImpl> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (IMMessageImpl iMMessageImpl : list) {
            if (this.f14984b.size() >= 500) {
                this.f14984b.poll();
            }
            this.f14984b.add(iMMessageImpl.getUuid());
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f14984b.size() >= 500) {
            this.f14984b.poll();
        }
        this.f14984b.add(str);
    }
}
