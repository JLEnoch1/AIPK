package com.google.zxing.qrcode.detector;

import defpackage.q83;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends q83 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f11908c;
    private final int d;

    d(float f, float f2, float f3) {
        this(f, f2, f3, 1);
    }

    boolean f(float f, float f2, float f3) {
        if (Math.abs(f2 - d()) > f || Math.abs(f3 - c()) > f) {
            return false;
        }
        float fAbs = Math.abs(f - this.f11908c);
        return fAbs <= 1.0f || fAbs <= this.f11908c;
    }

    d g(float f, float f2, float f3) {
        int i = this.d;
        int i2 = i + 1;
        float fC = (i * c()) + f2;
        float f4 = i2;
        return new d(fC / f4, ((this.d * d()) + f) / f4, ((this.d * this.f11908c) + f3) / f4, i2);
    }

    int h() {
        return this.d;
    }

    public float i() {
        return this.f11908c;
    }

    private d(float f, float f2, float f3, int i) {
        super(f, f2);
        this.f11908c = f3;
        this.d = i;
    }
}
