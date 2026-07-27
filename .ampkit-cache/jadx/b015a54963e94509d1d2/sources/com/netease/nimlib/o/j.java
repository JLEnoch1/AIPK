package com.netease.nimlib.o;

/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f15877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15879c = 0;
    private int d = 0;
    private long e = 0;

    public j(long j, int i) {
        this.f15877a = j < 0 ? 0L : j;
        this.f15878b = i < 0 ? 0 : i;
        c();
    }

    public void a() {
        this.d = this.f15879c;
        this.e = System.currentTimeMillis();
    }

    public boolean b() {
        int i = this.f15879c + 1;
        this.f15879c = i;
        return i - this.d >= this.f15878b && System.currentTimeMillis() - this.e >= this.f15877a;
    }

    public void c() {
        this.f15879c = 0;
        this.d = 0;
        this.e = 0L;
    }
}
