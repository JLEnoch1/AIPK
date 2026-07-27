package com.baidu.platform.comapi.map;

/* JADX INFO: loaded from: classes2.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5904c;
    private int d;

    static int c(int i) {
        return ((i & 16711680) >> 16) | ((-16777216) & i) | ((i & 255) << 16) | (65280 & i);
    }

    public a0 a(int i) {
        this.f5902a = i;
        return this;
    }

    public a0 b(int i) {
        this.f5903b = i;
        return this;
    }

    public int c() {
        return this.d;
    }

    public int d() {
        return this.f5903b;
    }

    public String toString() {
        return "Style: color:" + Integer.toHexString(this.f5902a) + " width:" + this.f5903b + " fillcolor:" + Integer.toHexString(this.f5904c);
    }

    public int a() {
        return this.f5902a;
    }

    public int b() {
        return this.f5904c;
    }
}
