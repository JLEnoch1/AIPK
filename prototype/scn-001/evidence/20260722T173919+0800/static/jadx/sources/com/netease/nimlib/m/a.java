package com.netease.nimlib.m;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f15400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f15401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f15402c;
    private final long d;

    public a(long j, long j2, long j3, long j4) {
        this.f15400a = j;
        this.f15401b = j2;
        this.f15402c = j3;
        this.d = j4;
    }

    public long a() {
        return this.f15400a;
    }

    public long b() {
        return this.f15401b;
    }

    public long c() {
        return this.f15402c;
    }

    public long d() {
        return this.d;
    }

    public String toString() {
        return "NtpConfig{rttMin=" + this.f15400a + ", rttMax=" + this.f15401b + ", rttCount=" + this.f15402c + ", rttTTL=" + this.d + '}';
    }
}
