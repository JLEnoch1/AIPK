package com.netease.nimlib.m;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f15403a;

    public synchronized boolean a() {
        return this.f15403a != null;
    }

    public synchronized h b() {
        return this.f15403a;
    }

    public synchronized long c() {
        com.netease.nimlib.log.c.b.a.d("NtpDaemonCommon", String.format("getServerNow %s", this.f15403a));
        h hVar = this.f15403a;
        if (hVar == null) {
            return -1L;
        }
        return hVar.b();
    }

    public synchronized void a(h hVar) {
        this.f15403a = hVar;
    }

    public synchronized long a(long j) {
        com.netease.nimlib.log.c.b.a.d("NtpDaemonCommon", String.format("getServerTimestamp %s", this.f15403a));
        h hVar = this.f15403a;
        if (hVar == null) {
            return -1L;
        }
        return hVar.a(j);
    }
}
