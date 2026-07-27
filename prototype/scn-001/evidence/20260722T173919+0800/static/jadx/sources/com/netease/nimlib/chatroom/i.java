package com.netease.nimlib.chatroom;

import android.os.Handler;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.chatroom.model.EnterChatRoomData;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicInteger f14993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f14994c;

    i(String str, Handler handler) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.f14993b = atomicInteger;
        this.f14994c = handler;
        this.f14992a = str;
        atomicInteger.set(0);
    }

    private boolean d() {
        if (!c.a().l(this.f14992a) && com.netease.nimlib.l.c().shouldReLogin()) {
            com.netease.nimlib.log.b.g("cancel room reconnect as SDK should relogin, room id=" + this.f14992a);
            return false;
        }
        if (d.e().d()) {
            return true;
        }
        com.netease.nimlib.log.b.g("cancel room reconnect as network is unavailable in INDEPENDENT MODE, room id=" + this.f14992a);
        return false;
    }

    private boolean e() {
        StatusCode statusCodeE = c.a().e(this.f14992a);
        if (statusCodeE != null && statusCodeE.shouldReLogin()) {
            return true;
        }
        com.netease.nimlib.log.b.g("cancel room reconnect, as room status is " + statusCodeE + ", room id=" + this.f14992a);
        return false;
    }

    private boolean f() {
        if (h() < 20) {
            return true;
        }
        com.netease.nimlib.log.b.g("cancel room reconnect, as reconnect count over limit, room id=" + this.f14992a);
        return false;
    }

    private boolean g() {
        if (this.f14994c != null) {
            return true;
        }
        com.netease.nimlib.log.b.g("cancel room reconnect, as handler is null, room id=" + this.f14992a);
        return false;
    }

    private int h() {
        return this.f14993b.get();
    }

    private int i() {
        return this.f14993b.addAndGet(1);
    }

    public void a() {
        b();
        this.f14993b.set(0);
    }

    void b() {
        Handler handler = this.f14994c;
        if (handler != null) {
            handler.removeCallbacks(this);
        }
    }

    boolean c() {
        if (!d() || !f() || !g()) {
            return false;
        }
        int iH = (h() * 1000) + 1000;
        this.f14994c.postDelayed(this, iH);
        com.netease.nimlib.log.b.g("schedule room reconnect task, room id=" + this.f14992a + ", delay=" + iH);
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f14994c.removeCallbacks(this);
        if (d() && e()) {
            com.netease.nimlib.log.b.g("do room reconnect, room id=" + this.f14992a + ", reconnect count=" + i());
            EnterChatRoomData enterChatRoomDataK = c.a().k(this.f14992a);
            com.netease.nimlib.n.c.a().b(this.f14992a, enterChatRoomDataK == null ? null : enterChatRoomDataK.getAccount(), true);
            d.e().c(this.f14992a);
        }
    }
}
