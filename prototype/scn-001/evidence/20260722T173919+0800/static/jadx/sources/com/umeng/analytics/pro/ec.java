package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes5.dex */
public class ec extends di {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f18459a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f18460b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f18461c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;
    private static final long h = 1;
    protected int g;

    public ec() {
        this.g = 0;
    }

    public int a() {
        return this.g;
    }

    public ec(int i) {
        this.g = i;
    }

    public ec(int i, String str) {
        super(str);
        this.g = i;
    }

    public ec(String str) {
        super(str);
        this.g = 0;
    }

    public ec(int i, Throwable th) {
        super(th);
        this.g = i;
    }

    public ec(Throwable th) {
        super(th);
        this.g = 0;
    }

    public ec(String str, Throwable th) {
        super(str, th);
        this.g = 0;
    }

    public ec(int i, String str, Throwable th) {
        super(str, th);
        this.g = i;
    }
}
