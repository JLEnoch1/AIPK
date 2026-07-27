package com.netease.nimlib.user;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16836c;
    private long d;
    private long e;

    public d() {
    }

    public static final d a(com.netease.nimlib.push.packet.b.c cVar) {
        return new d(cVar.c(0), cVar.d(1), cVar.d(2), cVar.e(3), cVar.e(4));
    }

    public boolean b() {
        return this.f16835b == 1;
    }

    public boolean c() {
        return this.f16836c == 1;
    }

    public long d() {
        return this.d;
    }

    public long e() {
        return this.e;
    }

    public d(String str, int i, int i2, long j, long j2) {
        this.f16834a = str;
        this.f16835b = i;
        this.f16836c = i2;
        this.e = j;
        this.d = j2;
    }

    public void b(int i) {
        this.f16836c = i;
    }

    public void b(long j) {
        this.e = j;
    }

    public String a() {
        return this.f16834a;
    }

    public void a(String str) {
        this.f16834a = str;
    }

    public void a(int i) {
        this.f16835b = i;
    }

    public void a(long j) {
        this.d = j;
    }
}
