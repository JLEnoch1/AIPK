package com.google.zxing.qrcode.detector;

import com.google.zxing.p;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f6011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6012d;

    d(float f6, float f7, float f8) {
        this(f6, f7, f8, 1);
    }

    boolean f(float f6, float f7, float f8) {
        if (Math.abs(f7 - d()) > f6 || Math.abs(f8 - c()) > f6) {
            return false;
        }
        float fAbs = Math.abs(f6 - this.f6011c);
        return fAbs <= 1.0f || fAbs <= this.f6011c;
    }

    d g(float f6, float f7, float f8) {
        int i6 = this.f6012d;
        int i7 = i6 + 1;
        float fC = (i6 * c()) + f7;
        float f9 = i7;
        return new d(fC / f9, ((this.f6012d * d()) + f6) / f9, ((this.f6012d * this.f6011c) + f8) / f9, i7);
    }

    int h() {
        return this.f6012d;
    }

    public float i() {
        return this.f6011c;
    }

    private d(float f6, float f7, float f8, int i6) {
        super(f6, f7);
        this.f6011c = f8;
        this.f6012d = i6;
    }
}
