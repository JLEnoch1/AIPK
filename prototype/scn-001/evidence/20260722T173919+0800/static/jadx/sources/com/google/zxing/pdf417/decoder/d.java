package com.google.zxing.pdf417.decoder;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: classes4.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11872c;
    private final int d;
    private int e = -1;

    d(int i, int i2, int i3, int i4) {
        this.f11870a = i;
        this.f11871b = i2;
        this.f11872c = i3;
        this.d = i4;
    }

    int a() {
        return this.f11872c;
    }

    int b() {
        return this.f11871b;
    }

    int c() {
        return this.e;
    }

    int d() {
        return this.f11870a;
    }

    int e() {
        return this.d;
    }

    int f() {
        return this.f11871b - this.f11870a;
    }

    boolean g() {
        return h(this.e);
    }

    boolean h(int i) {
        return i != -1 && this.f11872c == (i % 3) * 3;
    }

    void i(int i) {
        this.e = i;
    }

    void j() {
        this.e = ((this.d / 30) * 3) + (this.f11872c / 3);
    }

    public String toString() {
        return this.e + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + this.d;
    }
}
