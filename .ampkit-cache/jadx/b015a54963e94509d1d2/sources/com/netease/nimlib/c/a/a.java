package com.netease.nimlib.c.a;

import android.os.Handler;
import com.netease.nimlib.j;
import com.netease.nimlib.l;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.StatusCode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f14865c;
    private Handler g;
    private List<T> d = new CopyOnWriteArrayList();
    private long e = 0;
    private boolean f = false;
    private Runnable h = new Runnable() { // from class: com.netease.nimlib.c.a.a.2
        @Override // java.lang.Runnable
        public void run() {
            a.this.c().removeCallbacks(a.this.h);
            com.netease.nimlib.log.c.b.a.d(a.this.f14864b, "!! doNotify delay. remove cb, cache size=" + a.this.d.size());
            synchronized (j.class) {
                if (l.c() != StatusCode.UNLOGIN) {
                    a.this.b();
                }
            }
            a.this.f = false;
        }
    };

    protected a(int i, String str, int i2) {
        this.f14863a = i;
        this.f14864b = str;
        this.f14865c = i2;
    }

    public abstract void a(List<T> list);

    /* JADX INFO: Access modifiers changed from: private */
    public Handler c() {
        if (this.g == null) {
            this.g = com.netease.nimlib.c.b.a.c().a(this.f14864b);
        }
        return this.g;
    }

    public void b(final List<T> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c().post(new Runnable() { // from class: com.netease.nimlib.c.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.d.addAll(list);
                long jA = y.a();
                if (jA - a.this.e >= a.this.f14863a || a.this.d.size() >= a.this.f14865c) {
                    if (a.this.f) {
                        com.netease.nimlib.log.c.b.a.c(a.this.f14864b, "-- remove notifyRunnable");
                        a.this.c().removeCallbacks(a.this.h);
                        a.this.f = false;
                    }
                    com.netease.nimlib.log.c.b.a.d(a.this.f14864b, "doNotify immediately, cache size=" + a.this.d.size() + ", time=" + (jA - a.this.e) + "ms");
                    a.this.b();
                    return;
                }
                if (a.this.f) {
                    com.netease.nimlib.log.c.b.a.c(a.this.f14864b, "       came new objects, cache size=" + a.this.d.size());
                    return;
                }
                com.netease.nimlib.log.c.b.a.c(a.this.f14864b, "++ add notifyRunnable, post delay, cache size=" + a.this.d.size());
                a.this.c().postDelayed(a.this.h, (long) a.this.f14863a);
                a.this.f = true;
            }
        });
    }

    public void a() {
        c().removeCallbacks(this.h);
        this.g = null;
        this.d.clear();
        this.e = 0L;
        this.f = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        ArrayList arrayList = new ArrayList();
        int size = this.d.size();
        int i = this.f14865c;
        if (size <= i) {
            arrayList.addAll(this.d);
            this.d.clear();
        } else {
            arrayList.addAll(this.d.subList(0, i));
            List<T> list = this.d;
            this.d = list.subList(this.f14865c, list.size());
        }
        com.netease.nimlib.log.c.b.a.d(this.f14864b, "ready to doNotify, finally objects.size() = " + arrayList.size() + ", cacheObjects.size() = " + this.d.size());
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            a(arrayList);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(this.f14864b, "doNotify error:" + th, th);
        }
        this.e = y.a();
    }
}
