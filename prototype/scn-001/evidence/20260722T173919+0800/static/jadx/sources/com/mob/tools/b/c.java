package com.mob.tools.b;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f13788a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Context f13789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile a f13790c;
    private volatile a d;
    private volatile a e;
    private final AtomicBoolean f = new AtomicBoolean(false);

    public static c a(Context context) {
        if (f13788a.f13789b == null && context != null) {
            f13788a.f13789b = context.getApplicationContext();
        }
        return f13788a;
    }

    public void b() {
        if (this.f.compareAndSet(false, true)) {
            d();
            c();
            e.a(this.f13789b);
        }
    }

    public a c() {
        if (this.f13790c == null) {
            this.f13790c = new i(this.f13789b);
        }
        return this.f13790c;
    }

    public a d() {
        if (this.d == null) {
            this.d = new g(this.f13789b);
        }
        return this.d;
    }

    public a e() {
        return this.e == null ? c() : this.e;
    }

    public CountDownLatch a() {
        b();
        return d.a(this.f13789b).a();
    }

    public boolean a(a aVar) {
        this.e = aVar;
        return true;
    }
}
