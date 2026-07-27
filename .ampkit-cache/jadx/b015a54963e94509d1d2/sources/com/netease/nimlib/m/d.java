package com.netease.nimlib.m;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.netease.nimlib.biz.e.d.i;
import com.netease.nimlib.biz.j;
import com.netease.nimlib.sdk.SDKOptions;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15405a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Short, f> f15407c;
    private final Map<Short, a> d;
    private final j e;
    private final com.netease.nimlib.m.a f;
    private j g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f15406b = 0;
    private final Runnable h = new Runnable() { // from class: b05
        @Override // java.lang.Runnable
        public final void run() {
            this.f1971a.e();
        }
    };

    public interface a {
        void a(int i, String str);

        void a(long j);
    }

    public d(j jVar, com.netease.nimlib.m.a aVar) {
        com.netease.nimlib.log.c.b.a.d("NtpDaemon", String.format("NtpDaemon %s", aVar));
        this.e = jVar;
        this.f = aVar;
        this.f15405a = 0;
        this.f15407c = new HashMap();
        this.d = new HashMap();
    }

    public void b(j jVar) {
        if (this.g == jVar) {
            this.g = null;
        }
    }

    public synchronized void d() {
        this.f15405a = 0;
    }

    public synchronized void e() {
        try {
            if (!a()) {
                return;
            }
            int iB = com.netease.nimlib.ipc.cp.a.a.a(com.netease.nimlib.c.b(), "NIM").b("KEY_UPDATE_NTP", b().c().toString());
            com.netease.nimlib.log.c.b.a.d("NtpDaemon", String.format("updateNtpToPush ipcUpdated %s", Integer.valueOf(iB)));
            if (iB <= 0) {
                new Handler(Looper.getMainLooper()).removeCallbacks(this.h);
                new Handler(Looper.getMainLooper()).postDelayed(this.h, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
            }
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("NtpDaemon", "updateNtpToPush " + e, e);
        }
    }

    public void a(j jVar) {
        this.g = jVar;
    }

    public synchronized void a(@Nullable a aVar, boolean z) {
        com.netease.nimlib.log.c.b.a.d("NtpDaemon", String.format("refreshNow with callback %s forceRequest %s", aVar, Boolean.valueOf(z)));
        if (a() && !z && System.currentTimeMillis() - this.f15406b <= this.f.d()) {
            if (this.f15405a > this.f.c()) {
                com.netease.nimlib.log.c.b.a.d("NtpDaemon", String.format("refreshNow skip as requestCount %s config %s %s", Integer.valueOf(this.f15405a), this.f, aVar));
                if (aVar != null) {
                    aVar.a(c());
                }
                return;
            } else if (b().a().b() <= this.f.a()) {
                com.netease.nimlib.log.c.b.a.d("NtpDaemon", String.format("refreshNow skip as best rtt: %s originTimestamp %s config %s callback %s", Long.valueOf(b().a().b()), b(), this.f, aVar));
                if (aVar != null) {
                    aVar.a(c());
                }
                return;
            }
        }
        a(this.e, aVar);
        j jVar = this.g;
        if (jVar != null) {
            a(jVar, aVar);
        }
    }

    public synchronized boolean b(short s, long j) {
        com.netease.nimlib.log.c.b.a.d("NtpDaemon", String.format("markNtpResponseReceivedUi serialId %s elapsedRealtime %s cache %s", Short.valueOf(s), Long.valueOf(j), com.netease.nimlib.o.f.f(this.f15407c.entrySet())));
        f fVar = this.f15407c.get(Short.valueOf(s));
        if (fVar == null) {
            com.netease.nimlib.log.c.b.a.f("NtpDaemon", String.format("markNtpResponseReceived no record serialId %s %s %s", Short.valueOf(s), Boolean.valueOf(this.f15407c.containsKey(Short.valueOf(s))), Long.valueOf(j)));
            return false;
        }
        fVar.b(j);
        return a(s, fVar);
    }

    private void a(j jVar, @Nullable final a aVar) {
        if (jVar == null) {
            return;
        }
        jVar.a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.d.j()) { // from class: com.netease.nimlib.m.d.1
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar2) {
                synchronized (d.this) {
                    i iVar = (i) aVar2;
                    if (aVar2.n()) {
                        com.netease.nimlib.log.c.b.a.d("NtpDaemon", String.format("[SID 6 , CID 23] response: serialId %s code %s %s ", Short.valueOf(aVar2.j().l()), Integer.valueOf(aVar2.r()), Long.valueOf(iVar.a())));
                    } else {
                        com.netease.nimlib.log.c.b.a.d("NtpDaemon", String.format("[SID 6 , CID 23] response: serialId %s code %s", Short.valueOf(aVar2.j().l()), Integer.valueOf(aVar2.r())));
                    }
                    d.this.d.put(Short.valueOf(aVar2.j().l()), aVar);
                    d.this.a(iVar);
                }
            }
        });
    }

    public synchronized void a(short s, long j) {
        com.netease.nimlib.log.c.b.a.d("NtpDaemon", String.format("markNtpRequestSentUi serialId %s elapsedRealtime %s cache %s", Short.valueOf(s), Long.valueOf(j), com.netease.nimlib.o.f.f(this.f15407c.entrySet())));
        f fVar = new f();
        fVar.a(j);
        this.f15407c.put(Short.valueOf(s), fVar);
    }

    public synchronized boolean a(i iVar) {
        short sL = iVar.j().l();
        com.netease.nimlib.log.c.b.a.d("NtpDaemon", String.format("handleNtpResponse serialId %s resCode %s serverTime %s cache %s", Short.valueOf(sL), Integer.valueOf(iVar.r()), Long.valueOf(iVar.a()), com.netease.nimlib.o.f.f(this.f15407c.entrySet())));
        f fVar = this.f15407c.get(Short.valueOf(sL));
        if (fVar == null) {
            com.netease.nimlib.log.c.b.a.f("NtpDaemon", String.format("handleNtpResponse no record serialId: %s %s", Short.valueOf(sL), Boolean.valueOf(this.f15407c.containsKey(Short.valueOf(sL)))));
            return false;
        }
        if (!iVar.n()) {
            this.f15407c.remove(Short.valueOf(sL));
            a aVarRemove = this.d.remove(Short.valueOf(sL));
            if (aVarRemove != null) {
                aVarRemove.a(iVar.r(), "");
                com.netease.nimlib.log.c.b.a.d("NtpDaemon", String.format("handleNtpResponse ntpCallback onFailed: %s %s", Short.valueOf(sL), Integer.valueOf(iVar.r())));
            }
            return false;
        }
        this.f15405a++;
        fVar.a(iVar.a(), System.currentTimeMillis());
        return a(sL, fVar);
    }

    private boolean a(short s, f fVar) {
        com.netease.nimlib.log.c.b.a.d("NtpDaemon", String.format("checkNtpRecord: %s %s", Short.valueOf(s), fVar));
        if (!fVar.a()) {
            com.netease.nimlib.log.c.b.a.e("NtpDaemon", String.format("checkNtpRecord response received timestamp invalid: %s %s", Short.valueOf(s), fVar));
            return false;
        }
        this.f15407c.remove(Short.valueOf(s));
        a aVarRemove = this.d.remove(Short.valueOf(s));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f15406b > this.f.d()) {
            this.f15406b = jCurrentTimeMillis;
            a(fVar.c());
            com.netease.nimlib.log.c.b.a.d("NtpDaemon", String.format("checkNtpRecord > TTL,serialId %s originTimestamp %s ntpRecord %s now %s", Short.valueOf(s), b(), fVar, Long.valueOf(c())));
            e();
            if (aVarRemove != null) {
                aVarRemove.a(c());
            }
            return true;
        }
        if (fVar.b() > this.f.b()) {
            String str = String.format("checkNtpRecord skip as rtt exceed: serialId %s ntpRecord %s ntpConfig %s", Short.valueOf(s), fVar, this.f);
            if (a()) {
                com.netease.nimlib.log.c.b.a.e("NtpDaemon", String.format("%s now %s", str, Long.valueOf(c())));
            } else {
                com.netease.nimlib.log.c.b.a.e("NtpDaemon", str);
            }
            if (aVarRemove != null) {
                if (a()) {
                    aVarRemove.a(c());
                } else {
                    aVarRemove.a(-200, str);
                }
            }
            return false;
        }
        if (a() && fVar.b() > b().a().b()) {
            com.netease.nimlib.log.c.b.a.e("NtpDaemon", String.format("checkNtpRecord skip as rtt worse: serialId %s %s > %s ntpRecord %s originTimestamp %s now %s", Short.valueOf(s), Long.valueOf(fVar.b()), Long.valueOf(b().a().b()), fVar, b(), Long.valueOf(c())));
            if (aVarRemove != null) {
                aVarRemove.a(c());
            }
            return false;
        }
        a(fVar.c());
        com.netease.nimlib.log.c.b.a.d("NtpDaemon", String.format("checkNtpRecord serialId %s originTimestamp %s ntpRecord %s now %s", Short.valueOf(s), b(), fVar, Long.valueOf(c())));
        e();
        if (aVarRemove != null) {
            aVarRemove.a(c());
        }
        return true;
    }
}
