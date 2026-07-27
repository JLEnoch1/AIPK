package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes5.dex */
public class eq extends di {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f18474a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f18475b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f18476c = 2;
    public static final int d = 3;
    public static final int e = 4;
    private static final long g = 1;
    protected int f;

    public eq() {
        this.f = 0;
    }

    public int a() {
        return this.f;
    }

    public eq(int i) {
        this.f = i;
    }

    public eq(int i, String str) {
        super(str);
        this.f = i;
    }

    public eq(String str) {
        super(str);
        this.f = 0;
    }

    public eq(int i, Throwable th) {
        super(th);
        this.f = i;
    }

    public eq(Throwable th) {
        super(th);
        this.f = 0;
    }

    public eq(String str, Throwable th) {
        super(str, th);
        this.f = 0;
    }

    public eq(int i, String str, Throwable th) {
        super(str, th);
        this.f = i;
    }
}
