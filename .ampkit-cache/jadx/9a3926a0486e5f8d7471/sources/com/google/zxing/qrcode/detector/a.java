package com.google.zxing.qrcode.detector;

import com.google.zxing.p;

/* JADX INFO: loaded from: classes.dex */
public final class a extends p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f6001c;

    a(float f6, float f7, float f8) {
        super(f6, f7);
        this.f6001c = f8;
    }

    boolean f(float f6, float f7, float f8) {
        if (Math.abs(f7 - d()) > f6 || Math.abs(f8 - c()) > f6) {
            return false;
        }
        float fAbs = Math.abs(f6 - this.f6001c);
        return fAbs <= 1.0f || fAbs <= this.f6001c;
    }

    a g(float f6, float f7, float f8) {
        return new a((c() + f7) / 2.0f, (d() + f6) / 2.0f, (this.f6001c + f8) / 2.0f);
    }
}
