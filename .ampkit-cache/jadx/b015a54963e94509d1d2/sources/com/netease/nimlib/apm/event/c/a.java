package com.netease.nimlib.apm.event.c;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f14243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14245c;
    private String d;
    private long e;

    public a(String str) {
        this.f14243a = -1L;
        this.e = 0L;
        this.f14244b = str;
        this.f14245c = System.currentTimeMillis();
    }

    public String a() {
        return this.f14244b;
    }

    public String b() {
        return this.d;
    }

    public long c() {
        return this.f14245c;
    }

    public long d() {
        return this.f14243a;
    }

    public long e() {
        return this.e;
    }

    public void a(long j) {
        this.f14243a = j;
    }

    public a(String str, String str2, long j) {
        this(str);
        this.d = str2;
        this.e = j;
    }

    public a(String str, long j, String str2) {
        this.f14243a = -1L;
        this.e = 0L;
        this.f14244b = str;
        this.d = str2;
        this.f14245c = j;
    }
}
