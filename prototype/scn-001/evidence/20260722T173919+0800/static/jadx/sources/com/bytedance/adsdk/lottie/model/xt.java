package com.bytedance.adsdk.lottie.model;

import android.graphics.PointF;
import com.bytedance.component.sdk.annotation.ColorInt;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class xt {
    public float ae;
    public float cw;

    @ColorInt
    public int g;
    public String j;
    public PointF jy;
    public float m;
    public float oq;
    public boolean qv;
    public j r;

    @ColorInt
    public int tl;
    public int up;
    public PointF vl;
    public String xt;

    public enum j {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public xt(String str, String str2, float f, j jVar, int i, float f2, float f3, @ColorInt int i2, @ColorInt int i3, float f4, boolean z, PointF pointF, PointF pointF2) {
        j(str, str2, f, jVar, i, f2, f3, i2, i3, f4, z, pointF, pointF2);
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.j.hashCode() * 31) + this.xt.hashCode()) * 31) + this.cw)) * 31) + this.r.ordinal()) * 31) + this.up;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.m);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.tl;
    }

    public void j(String str, String str2, float f, j jVar, int i, float f2, float f3, @ColorInt int i2, @ColorInt int i3, float f4, boolean z, PointF pointF, PointF pointF2) {
        this.j = str;
        this.xt = str2;
        this.cw = f;
        this.r = jVar;
        this.up = i;
        this.m = f2;
        this.ae = f3;
        this.tl = i2;
        this.g = i3;
        this.oq = f4;
        this.qv = z;
        this.vl = pointF;
        this.jy = pointF2;
    }

    public xt() {
    }
}
