package com.netease.nimlib.v2.g;

import android.content.Context;
import android.os.Handler;
import android.util.Pair;
import android.util.SparseArray;
import com.netease.nimlib.o.z;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static boolean f = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.i.f f17218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f17219c;
    private final Handler d;
    private int g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<h> f17217a = new SparseArray<>();
    private final Set<Pair<String, String>> e = new HashSet();

    public b(Context context, g gVar) {
        Handler handlerB = com.netease.nimlib.c.b.a.b(context);
        this.d = handlerB;
        this.f17218b = new com.netease.nimlib.i.f(handlerB);
        this.f17219c = gVar;
        this.g = gVar.a();
        c();
    }

    public static void a() {
        f = true;
    }

    private Object d(com.netease.nimlib.i.a aVar) {
        h hVar;
        if (this.f17218b.a(aVar)) {
            return null;
        }
        com.netease.nimlib.n.a.a().a(aVar);
        if (!com.netease.nimlib.e.c() && !e(aVar)) {
            com.netease.nimlib.e.u();
        }
        if (aVar.a()) {
            Object objA = this.f17219c.a(aVar);
            com.netease.nimlib.n.a.a().c(aVar);
            return objA;
        }
        synchronized (this.f17217a) {
            hVar = new h(aVar);
            this.f17217a.put(aVar.c(), hVar);
            this.f17219c.c(aVar);
        }
        return hVar;
    }

    private boolean e(com.netease.nimlib.i.a aVar) {
        return this.e.contains(new Pair(aVar.i(), aVar.f()));
    }

    private boolean f(com.netease.nimlib.i.a aVar) {
        synchronized (this.f17217a) {
            if (this.f17217a.get(aVar.c()) == null) {
                return false;
            }
            this.f17217a.remove(aVar.c());
            try {
                this.f17219c.d(aVar);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
    }

    private void g(final com.netease.nimlib.i.a aVar) {
        final h hVar;
        com.netease.nimlib.log.c.b.a.d("MultiInvocationManager", "execution result: " + aVar);
        synchronized (this.f17217a) {
            hVar = this.f17217a.get(aVar.c());
            this.f17217a.remove(aVar.c());
        }
        if (hVar != null) {
            hVar.a(aVar.l(), aVar.k());
            this.f17219c.e(aVar);
            Handler handlerJ = aVar.j();
            Handler handler = handlerJ == null ? this.d : handlerJ;
            final boolean z = handlerJ != null;
            handler.post(z.a(new Runnable() { // from class: com.netease.nimlib.v2.g.b.1
                @Override // java.lang.Runnable
                public void run() {
                    hVar.a();
                }
            }, 2147483647L, new z.a() { // from class: com.netease.nimlib.v2.g.b.2
                @Override // com.netease.nimlib.o.z.a
                public void a(long j) {
                    com.netease.nimlib.log.c.b.a.d("MultiInvocationManager", "execution result(elapse=" + j + " calling=" + z + "): " + aVar);
                }
            }));
        }
    }

    public boolean b(com.netease.nimlib.i.a aVar) {
        b();
        return f(aVar);
    }

    public void c(com.netease.nimlib.i.a aVar) {
        b();
        g(aVar);
    }

    public Object a(com.netease.nimlib.i.a aVar) {
        b();
        return d(aVar);
    }

    private static void b() {
        if (!f) {
            throw new IllegalStateException("SDK not inited!");
        }
    }

    private void c() {
        this.e.add(new Pair<>("V2NIMChatroomService", "addChatroomListener"));
        this.e.add(new Pair<>("V2NIMChatroomService", "removeChatroomListener"));
    }
}
