package com.google.zxing.qrcode.detector;

import defpackage.q83;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends q83 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f11902c;

    a(float f, float f2, float f3) {
        super(f, f2);
        this.f11902c = f3;
    }

    boolean f(float f, float f2, float f3) {
        if (Math.abs(f2 - d()) > f || Math.abs(f3 - c()) > f) {
            return false;
        }
        float fAbs = Math.abs(f - this.f11902c);
        return fAbs <= 1.0f || fAbs <= this.f11902c;
    }

    a g(float f, float f2, float f3) {
        return new a((c() + f2) / 2.0f, (d() + f) / 2.0f, (this.f11902c + f3) / 2.0f);
    }
}
