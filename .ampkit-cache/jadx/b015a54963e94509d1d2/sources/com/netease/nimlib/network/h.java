package com.netease.nimlib.network;

import android.content.Context;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.o.p;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f15851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f15852c;
    private com.netease.nimlib.network.a d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f15850a = false;
    private volatile boolean e = false;
    private com.netease.nimlib.network.a.a f = com.netease.nimlib.network.a.a.NONE;
    private boolean g = true;
    private volatile boolean h = false;
    private com.netease.nimlib.abtest.a.a i = null;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final h f15854a = new h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            com.netease.nimlib.abtest.a.a aVar = this.i;
            if (aVar == null) {
                return;
            }
            this.f15852c.a(aVar.d(), this.i.a(), this.i.e(), this.i.b(), this.i.c(), this.i.f(), new b() { // from class: z65
                @Override // com.netease.nimlib.network.b
                public final void onNetworkCheckResult(boolean z) {
                    this.f28635a.b(z);
                }
            });
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NetworkUIManager", "startScheduleNetworkCheck error", th);
        }
    }

    public static h a() {
        return a.f15854a;
    }

    public void a(com.netease.nimlib.abtest.a.a aVar) {
        try {
            this.i = aVar;
            this.h = aVar != null && aVar.g();
            i.a().a(this.h);
            com.netease.nimlib.log.c.b.a.d("NetworkUIManager", "setAbRealReachability abRealReachability = " + aVar);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NetworkUIManager", "setAbRealReachability error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z) {
        com.netease.nimlib.log.c.b.a.d("NetworkUIManager", "onNetworkCheckResult connected = " + z + ",isCurrentConnected = " + this.e);
        if (!this.e || z) {
            return;
        }
        this.e = false;
        i.a().b(this.e);
    }

    public void a(Context context) {
        try {
            if (this.f15850a) {
                return;
            }
            this.f15850a = true;
            this.e = p.c(context);
            this.f15852c = new d();
            e eVar = new e(context);
            this.f15851b = eVar;
            eVar.a();
            com.netease.nimlib.network.a aVar = new com.netease.nimlib.network.a() { // from class: com.netease.nimlib.network.h.1
                @Override // com.netease.nimlib.network.a
                public void onNetworkChanged(boolean z, com.netease.nimlib.network.a.a aVar2) {
                    com.netease.nimlib.log.c.b.a.d("NetworkUIManager", "onNetworkChanged isConnected = " + z + ",networkStatus = " + aVar2);
                    h.this.e = z;
                    h.this.f = aVar2;
                    if (!z) {
                        if (h.this.f15852c == null || !h.this.f15852c.a()) {
                            return;
                        }
                        com.netease.nimlib.log.c.b.a.d("NetworkUIManager", "onNetworkChanged stopSchedule");
                        h.this.f15852c.b();
                        return;
                    }
                    if (h.this.f15852c == null || !h.this.h || h.this.i == null) {
                        return;
                    }
                    com.netease.nimlib.log.c.b.a.d("NetworkUIManager", "onNetworkChanged startSchedule");
                    h.this.b();
                }
            };
            this.d = aVar;
            this.f15851b.a(aVar);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NetworkUIManager", "init error", th);
        }
    }

    public boolean b(Context context) {
        if (this.h) {
            return this.e;
        }
        return p.c(context);
    }

    public void a(boolean z) {
        if (this.g == z) {
            return;
        }
        this.g = z;
        if (!z || this.f15852c == null || !this.h || this.i == null) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("NetworkUIManager", "setForeground startSchedule");
        b();
    }

    public void a(com.netease.nimlib.network.a aVar) {
        e eVar = this.f15851b;
        if (eVar != null) {
            eVar.a(aVar);
        }
    }
}
