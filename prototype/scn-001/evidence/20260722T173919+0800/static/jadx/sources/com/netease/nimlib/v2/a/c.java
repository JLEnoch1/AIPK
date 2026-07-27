package com.netease.nimlib.v2.a;

import android.os.SystemClock;
import com.netease.nimlib.v2.a.a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends com.netease.nimlib.v2.a.a {
    private final a e;
    private final Runnable f;

    public interface a extends a.InterfaceC0578a {
    }

    protected c(a aVar) {
        super(aVar);
        this.f = new Runnable() { // from class: com.netease.nimlib.v2.a.c.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.this) {
                    if (c.this.f16837a.get() == 0) {
                        com.netease.nimlib.log.c.b.a.d("NetworkKeeperV2", "cancel reconnect task, as mState is STATE_STOP");
                        return;
                    }
                    if (!c.this.h()) {
                        com.netease.nimlib.log.c.b.a.d("NetworkKeeperV2", "cancel reconnect task, as network is not connected");
                        c.this.b();
                        return;
                    }
                    com.netease.nimlib.log.c.b.a.d("NetworkKeeperV2", "start reconnect...");
                    if (c.this.e != null) {
                        c.this.e.e();
                    }
                    c.this.d = SystemClock.elapsedRealtime();
                }
            }
        };
        this.e = aVar;
    }

    @Override // com.netease.nimlib.v2.a.b
    public synchronized void b() {
        a(false);
    }

    @Override // com.netease.nimlib.v2.a.b
    public synchronized void c() {
        com.netease.nimlib.c.b.a.c().a("NetworkKeeperV2").removeCallbacks(this.f);
        this.f16839c.set(0);
        com.netease.nimlib.log.c.b.a.d("NetworkKeeperV2", "stop reconnect strategy");
    }

    @Override // com.netease.nimlib.v2.a.a
    protected synchronized void d() {
        super.d();
        com.netease.nimlib.log.c.b.a.d("NetworkKeeperV2", "onNetworkAvailable reconnect");
        a();
    }

    public abstract long g();

    @Override // com.netease.nimlib.v2.a.b
    public synchronized void a() {
        this.f16839c.set(0);
        a(true);
    }

    private synchronized void a(boolean z) {
        if (this.f16837a.get() == 0) {
            return;
        }
        long jG = z ? 0L : g();
        com.netease.nimlib.c.b.a.c().a("NetworkKeeperV2").removeCallbacks(this.f);
        com.netease.nimlib.c.b.a.c().a("NetworkKeeperV2").postDelayed(this.f, jG);
    }
}
