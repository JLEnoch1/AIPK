package com.facebook.drawee.generic;

import androidx.annotation.ColorInt;
import defpackage.kz2;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class RoundingParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RoundingMethod f9056a = RoundingMethod.BITMAP_ONLY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9057b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f9058c = null;
    private int d = 0;
    private float e = 0.0f;
    private int f = 0;
    private float g = 0.0f;
    private boolean h = false;

    public enum RoundingMethod {
        OVERLAY_COLOR,
        BITMAP_ONLY
    }

    private float[] d() {
        if (this.f9058c == null) {
            this.f9058c = new float[8];
        }
        return this.f9058c;
    }

    public int a() {
        return this.f;
    }

    public float b() {
        return this.e;
    }

    public float[] c() {
        return this.f9058c;
    }

    public int e() {
        return this.d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RoundingParams roundingParams = (RoundingParams) obj;
        if (this.f9057b == roundingParams.f9057b && this.d == roundingParams.d && Float.compare(roundingParams.e, this.e) == 0 && this.f == roundingParams.f && Float.compare(roundingParams.g, this.g) == 0 && this.f9056a == roundingParams.f9056a && this.h == roundingParams.h) {
            return Arrays.equals(this.f9058c, roundingParams.f9058c);
        }
        return false;
    }

    public float f() {
        return this.g;
    }

    public boolean g() {
        return this.f9057b;
    }

    public RoundingMethod h() {
        return this.f9056a;
    }

    public int hashCode() {
        RoundingMethod roundingMethod = this.f9056a;
        int iHashCode = (((roundingMethod != null ? roundingMethod.hashCode() : 0) * 31) + (this.f9057b ? 1 : 0)) * 31;
        float[] fArr = this.f9058c;
        int iHashCode2 = (((iHashCode + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.d) * 31;
        float f = this.e;
        int iFloatToIntBits = (((iHashCode2 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.f) * 31;
        float f2 = this.g;
        return ((iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31) + (this.h ? 1 : 0);
    }

    public boolean i() {
        return this.h;
    }

    public RoundingParams j(@ColorInt int i) {
        this.f = i;
        return this;
    }

    public RoundingParams k(float f) {
        kz2.c(f >= 0.0f, "the border width cannot be < 0");
        this.e = f;
        return this;
    }

    public RoundingParams l(float f, float f2, float f3, float f4) {
        float[] fArrD = d();
        fArrD[1] = f;
        fArrD[0] = f;
        fArrD[3] = f2;
        fArrD[2] = f2;
        fArrD[5] = f3;
        fArrD[4] = f3;
        fArrD[7] = f4;
        fArrD[6] = f4;
        return this;
    }

    public RoundingParams m(@ColorInt int i) {
        this.d = i;
        this.f9056a = RoundingMethod.OVERLAY_COLOR;
        return this;
    }

    public RoundingParams n(float f) {
        kz2.c(f >= 0.0f, "the padding cannot be < 0");
        this.g = f;
        return this;
    }

    public RoundingParams o(boolean z) {
        this.f9057b = z;
        return this;
    }
}
