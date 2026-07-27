package com.netease.nimlib.net.b.a;

import anet.channel.util.HttpConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f15765a = new a(HttpConstant.SUCCESS);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f15766b = new a("CANCELED");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<f> f15767c;
    private com.netease.nimlib.net.b.c.f d;
    private com.netease.nimlib.net.b.a.a e;
    private Object f;
    private Throwable g;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f15771a;

        a(String str) {
            this.f15771a = str;
        }

        public String toString() {
            return "ChannelFutureResult " + this.f15771a;
        }
    }

    public c(com.netease.nimlib.net.b.a.a aVar) {
        this.e = aVar;
        this.d = aVar.a().d();
    }

    private void g() {
        if (this.d.h()) {
            h();
        } else {
            com.netease.nimlib.net.b.e.a.a(this.d, new Runnable() { // from class: com.netease.nimlib.net.b.a.c.1
                @Override // java.lang.Runnable
                public void run() {
                    c.this.h();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        List<f> list = this.f15767c;
        if (list == null) {
            return;
        }
        Iterator<f> it = list.iterator();
        while (it.hasNext()) {
            it.next().onComplete(this);
        }
    }

    public void b(f fVar) {
        if (this.f15767c != null) {
            synchronized (this) {
                this.f15767c.remove(fVar);
            }
        }
    }

    public boolean c() {
        return (this.f == null && this.g == null) ? false : true;
    }

    public boolean d() {
        return this.g == null && this.f != f15766b;
    }

    public boolean e() {
        return this.f == f15766b;
    }

    public boolean f() {
        if (c()) {
            return false;
        }
        synchronized (this) {
            if (c()) {
                return false;
            }
            this.f = f15766b;
            g();
            return true;
        }
    }

    private void c(final f fVar) {
        if (c()) {
            if (this.d.h()) {
                fVar.onComplete(this);
            } else {
                com.netease.nimlib.net.b.e.a.a(this.d, new Runnable() { // from class: com.netease.nimlib.net.b.a.c.2
                    @Override // java.lang.Runnable
                    public void run() {
                        fVar.onComplete(c.this);
                    }
                });
            }
        }
    }

    public com.netease.nimlib.net.b.a.a a() {
        return this.e;
    }

    public void a(f fVar) {
        if (this.f15767c == null) {
            this.f15767c = new ArrayList();
        }
        if (this.f15767c.contains(fVar)) {
            return;
        }
        synchronized (this) {
            this.f15767c.add(fVar);
        }
        c(fVar);
    }

    public Throwable b() {
        return this.g;
    }

    public void a(Object obj) {
        if (obj == null) {
            obj = f15765a;
        }
        this.f = obj;
        this.g = null;
        g();
    }

    public void a(Throwable th) {
        this.g = th;
        g();
    }
}
