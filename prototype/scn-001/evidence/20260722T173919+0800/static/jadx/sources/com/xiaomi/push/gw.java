package com.xiaomi.push;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
public class gw implements fo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19548a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    fl f600a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    XMPushService f601a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Exception f602a;
    private long e;
    private long f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f599a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f19549b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f19550c = 0;
    private long d = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f603a = "";

    gw(XMPushService xMPushService) {
        this.e = 0L;
        this.f = 0L;
        this.f601a = xMPushService;
        b();
        int iMyUid = Process.myUid();
        try {
            this.f = TrafficStats.getUidRxBytes(iMyUid);
            this.e = TrafficStats.getUidTxBytes(iMyUid);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m148a("Failed to obtain traffic data during initialization: " + e);
            this.f = -1L;
            this.e = -1L;
        }
    }

    private void b() {
        this.f19549b = 0L;
        this.d = 0L;
        this.f599a = 0L;
        this.f19550c = 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (bg.b(this.f601a)) {
            this.f599a = jElapsedRealtime;
        }
        if (this.f601a.m706c()) {
            this.f19550c = jElapsedRealtime;
        }
    }

    private synchronized void c() {
        com.xiaomi.channel.commonutils.logger.b.c("stat connpt = " + this.f603a + " netDuration = " + this.f19549b + " ChannelDuration = " + this.d + " channelConnectedTime = " + this.f19550c);
        ex exVar = new ex();
        exVar.f487a = (byte) 0;
        exVar.a(ew.CHANNEL_ONLINE_RATE.a());
        exVar.a(this.f603a);
        exVar.d((int) (System.currentTimeMillis() / 1000));
        exVar.b((int) (this.f19549b / 1000));
        exVar.c((int) (this.d / 1000));
        gx.m501a().a(exVar);
        b();
    }

    Exception a() {
        return this.f602a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m500a() {
        XMPushService xMPushService = this.f601a;
        if (xMPushService == null) {
            return;
        }
        String strM251a = bg.m251a((Context) xMPushService);
        boolean zB = bg.b(this.f601a);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.f599a;
        if (j > 0) {
            this.f19549b += jElapsedRealtime - j;
            this.f599a = 0L;
        }
        long j2 = this.f19550c;
        if (j2 != 0) {
            this.d += jElapsedRealtime - j2;
            this.f19550c = 0L;
        }
        if (zB) {
            if ((!TextUtils.equals(this.f603a, strM251a) && this.f19549b > 30000) || this.f19549b > 5400000) {
                c();
            }
            this.f603a = strM251a;
            if (this.f599a == 0) {
                this.f599a = jElapsedRealtime;
            }
            if (this.f601a.m706c()) {
                this.f19550c = jElapsedRealtime;
            }
        }
    }

    @Override // com.xiaomi.push.fo
    public void a(fl flVar) {
        this.f19548a = 0;
        this.f602a = null;
        this.f600a = flVar;
        this.f603a = bg.m251a((Context) this.f601a);
        gz.a(0, ew.CONN_SUCCESS.a());
    }

    @Override // com.xiaomi.push.fo
    public void a(fl flVar, int i, Exception exc) {
        long uidRxBytes;
        long uidTxBytes;
        if (this.f19548a == 0 && this.f602a == null) {
            this.f19548a = i;
            this.f602a = exc;
            gz.b(flVar.mo457a(), exc);
        }
        if (i == 22 && this.f19550c != 0) {
            long jM455a = flVar.m455a() - this.f19550c;
            if (jM455a < 0) {
                jM455a = 0;
            }
            this.d += jM455a + ((long) (fr.b() / 2));
            this.f19550c = 0L;
        }
        m500a();
        int iMyUid = Process.myUid();
        try {
            uidRxBytes = TrafficStats.getUidRxBytes(iMyUid);
            uidTxBytes = TrafficStats.getUidTxBytes(iMyUid);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m148a("Failed to obtain traffic data: " + e);
            uidRxBytes = -1;
            uidTxBytes = -1L;
        }
        com.xiaomi.channel.commonutils.logger.b.c("Stats rx=" + (uidRxBytes - this.f) + ", tx=" + (uidTxBytes - this.e));
        this.f = uidRxBytes;
        this.e = uidTxBytes;
    }

    @Override // com.xiaomi.push.fo
    public void a(fl flVar, Exception exc) {
        gz.a(0, ew.CHANNEL_CON_FAIL.a(), 1, flVar.mo457a(), bg.c(this.f601a) ? 1 : 0);
        m500a();
    }

    @Override // com.xiaomi.push.fo
    public void b(fl flVar) {
        m500a();
        this.f19550c = SystemClock.elapsedRealtime();
        gz.a(0, ew.CONN_SUCCESS.a(), flVar.mo457a(), flVar.a());
    }
}
