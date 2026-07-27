package com.netease.nimlib.m;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f15410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f15411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15412c;
    private long d;
    private boolean e;

    public void a(long j) {
        this.f15410a = j;
    }

    public void b(long j) {
        this.f15411b = j;
    }

    public h c() {
        return new h(this.f15411b, new g(this.f15412c, b()));
    }

    public String toString() {
        return "NtpRecord{requestSentTimestamp=" + this.f15410a + ", responseReceivedTimestamp=" + this.f15411b + ", serverTime=" + this.f15412c + ", localTime=" + this.d + ", selected=" + this.e + '}';
    }

    public void a(long j, long j2) {
        this.f15412c = j;
        this.d = j2;
    }

    public long b() {
        return this.f15411b - this.f15410a;
    }

    public boolean a() {
        long j = this.f15410a;
        if (j > 0) {
            long j2 = this.f15411b;
            if (j2 > 0 && j2 > j && this.f15412c > 0) {
                return true;
            }
        }
        return false;
    }
}
