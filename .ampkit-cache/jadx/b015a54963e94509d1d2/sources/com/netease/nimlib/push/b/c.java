package com.netease.nimlib.push.b;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.netease.nimlib.d;
import com.netease.nimlib.k;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.v2.a.a;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.v2.a.a {
    private Timer e;
    private final AtomicBoolean f;
    private final a g;
    private final Runnable h;

    public interface a extends a.InterfaceC0578a {
        void f();
    }

    public c(a aVar) {
        super(aVar);
        this.f = new AtomicBoolean(false);
        this.h = new Runnable() { // from class: com.netease.nimlib.push.b.c.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.this) {
                    if (c.this.e == null) {
                        return;
                    }
                    c.this.k();
                    int iA = c.this.a(com.netease.nimlib.c.b());
                    long j = iA > 0 ? iA : ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
                    com.netease.nimlib.log.c.b.a.O("start reconnect strategy from SDKOptions , delay=" + j);
                    com.netease.nimlib.c.b.a.c().a("NetworkKeeper").postDelayed(this, j);
                }
            }
        };
        this.g = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k() {
        if (!h()) {
            com.netease.nimlib.log.c.b.a.O("cancel reconnect task, as network is not connected");
            return false;
        }
        com.netease.nimlib.log.c.b.a.O("check should reconnect");
        a aVar = this.g;
        if (aVar != null) {
            aVar.e();
        }
        this.d = SystemClock.elapsedRealtime();
        return true;
    }

    private boolean l() {
        boolean z;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.d;
        StatusCode statusCodeC = k.c();
        StringBuilder sb = new StringBuilder();
        sb.append("checkLinkStateShouldReLogin: ");
        sb.append("SDKState=");
        sb.append(statusCodeC);
        sb.append(",reconnectTimer=");
        sb.append(this.e);
        sb.append(",reconnectCount=");
        sb.append(this.f16839c.get());
        sb.append(",deltaTime=");
        sb.append(jElapsedRealtime);
        if ((statusCodeC != StatusCode.CONNECTING || jElapsedRealtime <= 30000) && (statusCodeC != StatusCode.LOGINING || jElapsedRealtime <= 60000)) {
            z = false;
        } else {
            com.netease.nimlib.log.c.b.a.O("check current SDK State should relogin, SDKState=" + statusCodeC + ",deltaTime=" + jElapsedRealtime);
            z = true;
        }
        sb.append(",status=");
        sb.append(statusCodeC);
        sb.append(",shouldRelogin=");
        sb.append(z);
        com.netease.nimlib.log.c.b.a.c("core", sb.toString());
        return z;
    }

    private boolean m() {
        return this.f.get();
    }

    private boolean n() {
        return !m();
    }

    @Override // com.netease.nimlib.v2.a.a
    protected void f() {
        super.f();
        a aVar = this.g;
        if (aVar != null) {
            aVar.f();
        }
    }

    public void g() {
        if (k.c().shouldReLogin() || l()) {
            c();
            b();
        }
    }

    @Override // com.netease.nimlib.v2.a.b
    public void b() {
        int iA;
        if (this.f16837a.get() == 0) {
            return;
        }
        synchronized (this) {
            if (this.e != null) {
                return;
            }
            boolean z = false;
            if (m()) {
                this.f16839c.set(0);
            }
            this.e = new Timer();
            Context contextB = com.netease.nimlib.c.b();
            if (contextB == null || (iA = a(contextB)) == -1) {
                iA = 0;
            } else {
                z = true;
            }
            if (z) {
                if (iA <= 0) {
                    iA = 10000;
                }
                com.netease.nimlib.c.b.a.c().a("NetworkKeeper").postDelayed(this.h, iA);
            } else {
                int iNextInt = new Random(System.currentTimeMillis() + ((long) UUID.randomUUID().hashCode())).nextInt(500) + 100;
                this.e.schedule(new TimerTask() { // from class: com.netease.nimlib.push.b.c.2
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        c cVar = c.this;
                        if (!cVar.a(((com.netease.nimlib.v2.a.a) cVar).f16839c.get() + 1)) {
                            ((com.netease.nimlib.v2.a.a) c.this).f16839c.incrementAndGet();
                        } else {
                            if (d.b()) {
                                return;
                            }
                            ((com.netease.nimlib.v2.a.a) c.this).f16839c.incrementAndGet();
                            c.this.k();
                        }
                    }
                }, iNextInt, 2000);
                com.netease.nimlib.log.c.b.a.O("start reconnect strategy , delay=" + iNextInt + ", period=2000");
            }
        }
    }

    @Override // com.netease.nimlib.v2.a.b
    public void c() {
        synchronized (this) {
            Timer timer = this.e;
            if (timer != null) {
                timer.cancel();
                this.e = null;
                com.netease.nimlib.c.b.a.c().a("NetworkKeeper").removeCallbacks(this.h);
                this.f16839c.set(0);
                com.netease.nimlib.log.c.b.a.O("stop reconnect strategy");
            }
        }
    }

    @Override // com.netease.nimlib.v2.a.a
    protected synchronized void d() {
        super.d();
        boolean z = SystemClock.elapsedRealtime() - this.d > 900;
        if (this.e == null || !n() || z) {
            com.netease.nimlib.log.c.b.a.O("network available, do reconnect directly...");
            j();
        } else {
            com.netease.nimlib.log.c.b.a.O("background mode, wait for reconnect timer");
        }
    }

    @Override // com.netease.nimlib.v2.a.a
    protected void e() {
        super.e();
        a aVar = this.g;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // com.netease.nimlib.v2.a.b
    public void a() {
        if (this.e == null) {
            this.f16839c.set(0);
        }
        g();
    }

    public int a(@Nullable Context context) {
        if (context == null) {
            return 0;
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(String.format("content://%s/integer/%s/%s", context.getPackageName() + ".ipc.provider.preference", "PARAMS", "KEY_RECONNECT_STRATEGY")), null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                int i = cursorQuery.getInt(0);
                cursorQuery.close();
                return i;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i) {
        if (!com.netease.nimlib.c.f().enableBackOffReconnectStrategy) {
            return true;
        }
        int i2 = m() ? 16 : 32;
        if (i <= 0) {
            return false;
        }
        return i < i2 * 2 ? (i & (i + (-1))) == 0 : i % i2 == 0;
    }

    public void a(StatusCode statusCode) {
        if (this.f16837a.get() != 1) {
            return;
        }
        if (statusCode == StatusCode.LOGINED) {
            c();
        } else if (statusCode.shouldReLogin()) {
            b();
        }
    }

    public void a(com.netease.nimlib.ipc.a.a aVar) {
        if (aVar == null) {
            return;
        }
        this.f.set(aVar.a());
    }
}
