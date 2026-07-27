package com.netease.nimlib.biz.g;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f14839a = new a(0, 30);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f14840b = new a(2, 15);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f14841c = new a(0, 10);
    public static final a d = null;
    public static final a e = new a(0, 15);
    private int f;
    private int g;

    public a(int i, int i2) {
        this.f = i;
        this.g = i2;
    }

    public int a() {
        return this.f;
    }

    public int b() {
        return this.g;
    }

    public int c() {
        int i = this.f - 1;
        this.f = i;
        return i;
    }

    public a(a aVar) {
        this.f = aVar.f;
        this.g = aVar.g;
    }
}
