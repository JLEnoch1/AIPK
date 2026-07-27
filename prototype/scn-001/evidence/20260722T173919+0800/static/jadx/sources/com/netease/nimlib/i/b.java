package com.netease.nimlib.i;

import android.content.Context;
import android.os.Handler;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.netease.nimlib.o.z;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static b f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f15105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f15106c;
    private final Handler d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<n> f15104a = new SparseArray<>();
    private final Set<Pair<String, String>> e = new HashSet();

    private b(Context context) {
        Handler handlerB = com.netease.nimlib.c.b.a.b(context);
        this.d = handlerB;
        this.f15105b = new f(handlerB);
        this.f15106c = new m();
        b();
    }

    static boolean b(l lVar) {
        a();
        return f.f(lVar);
    }

    static void c(l lVar) {
        a();
        f.g(lVar);
    }

    private Object d(l lVar) {
        n nVar;
        if (this.f15105b.a(lVar)) {
            return null;
        }
        com.netease.nimlib.n.a.a().a(lVar);
        if (!com.netease.nimlib.e.c() && !e(lVar)) {
            com.netease.nimlib.e.u();
        }
        if (lVar.a()) {
            Object objA = this.f15106c.a(lVar);
            com.netease.nimlib.n.a.a().c(lVar);
            return objA;
        }
        synchronized (this.f15104a) {
            nVar = new n(lVar);
            this.f15104a.put(lVar.c(), nVar);
            this.f15106c.c(lVar);
        }
        return nVar;
    }

    private boolean e(l lVar) {
        return this.e.contains(new Pair(lVar.i(), lVar.f()));
    }

    private boolean f(l lVar) {
        synchronized (this.f15104a) {
            if (this.f15104a.get(lVar.c()) == null) {
                return false;
            }
            this.f15104a.remove(lVar.c());
            try {
                this.f15106c.d(lVar);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
    }

    private void g(final l lVar) {
        final n nVar;
        com.netease.nimlib.log.c.b.a.d("InvocationMgr", "execution result: " + lVar);
        synchronized (this.f15104a) {
            nVar = this.f15104a.get(lVar.c());
            this.f15104a.remove(lVar.c());
        }
        if (nVar != null) {
            nVar.a(lVar.l(), lVar.k());
            this.f15106c.e(lVar);
            Handler handlerJ = lVar.j();
            Handler handler = handlerJ == null ? this.d : handlerJ;
            final boolean z = handlerJ != null;
            handler.post(z.a(new Runnable() { // from class: com.netease.nimlib.i.b.1
                @Override // java.lang.Runnable
                public void run() {
                    nVar.a();
                }
            }, 2147483647L, new z.a() { // from class: com.netease.nimlib.i.b.2
                @Override // com.netease.nimlib.o.z.a
                public void a(long j) {
                    com.netease.nimlib.log.c.b.a.d("InvocationMgr", "execution result(elapse=" + j + " calling=" + z + "): " + lVar);
                }
            }));
        }
    }

    private void h(final l lVar) {
        com.netease.nimlib.log.c.b.a.d("InvocationMgr", "on notify: " + lVar);
        b(z.a(new Runnable() { // from class: com.netease.nimlib.i.b.3
            @Override // java.lang.Runnable
            public void run() {
                b.this.f15105b.b(lVar);
            }
        }, 2147483647L, new z.a() { // from class: com.netease.nimlib.i.b.4
            @Override // com.netease.nimlib.o.z.a
            public void a(long j) {
                com.netease.nimlib.log.c.b.a.d("InvocationMgr", "on notify(elapse=" + j + "): " + lVar);
            }
        }));
    }

    public static void a(Context context) {
        f = new b(context);
    }

    static Object a(l lVar) {
        a();
        return f.d(lVar);
    }

    private void b() {
        this.e.add(new Pair<>("MsgService", "registerCustomAttachmentParser"));
        this.e.add(new Pair<>("MsgService", "registerIMMessageFilter"));
        this.e.add(new Pair<>("V2NIMConversationGroupService", "addConversationGroupListener"));
        this.e.add(new Pair<>("V2NIMConversationGroupService", "removeConversationGroupListener"));
        this.e.add(new Pair<>("V2NIMConversationService", "subscribeUnreadCountByFilter"));
        this.e.add(new Pair<>("V2NIMConversationService", "unsubscribeUnreadCountByFilter"));
        this.e.add(new Pair<>("V2NIMConversationService", "addConversationListener"));
        this.e.add(new Pair<>("V2NIMConversationService", "removeConversationListener"));
        this.e.add(new Pair<>("V2NIMTeamService", "addTeamListener"));
        this.e.add(new Pair<>("V2NIMTeamService", "removeTeamListener"));
    }

    public static void a(String str, Object obj) {
        a();
        l lVar = new l();
        lVar.a(str).a(new Object[]{obj});
        f.h(lVar);
    }

    public static void a(Runnable runnable) {
        a();
        f.b(runnable);
    }

    public static void a(Runnable runnable, l lVar) {
        a();
        f.b(runnable, lVar);
    }

    private static void a() {
        if (f == null) {
            throw new IllegalStateException("SDK not inited!");
        }
    }

    private void b(Runnable runnable) {
        b(runnable, null);
    }

    private void b(Runnable runnable, @Nullable l lVar) {
        Handler handlerJ = lVar == null ? null : lVar.j();
        if (handlerJ == null) {
            handlerJ = this.d;
        }
        handlerJ.post(runnable);
    }
}
