package com.bytedance.adsdk.lottie.model;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class j {
    private final PointF cw;
    private final PointF j;
    private final PointF xt;

    public j() {
        this.j = new PointF();
        this.xt = new PointF();
        this.cw = new PointF();
    }

    public void cw(float f, float f2) {
        this.cw.set(f, f2);
    }

    public void j(float f, float f2) {
        this.j.set(f, f2);
    }

    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.cw.x), Float.valueOf(this.cw.y), Float.valueOf(this.j.x), Float.valueOf(this.j.y), Float.valueOf(this.xt.x), Float.valueOf(this.xt.y));
    }

    public void xt(float f, float f2) {
        this.xt.set(f, f2);
    }

    public PointF cw() {
        return this.cw;
    }

    public PointF j() {
        return this.j;
    }

    public PointF xt() {
        return this.xt;
    }

    public j(PointF pointF, PointF pointF2, PointF pointF3) {
        this.j = pointF;
        this.xt = pointF2;
        this.cw = pointF3;
    }
}
