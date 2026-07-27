package com.bytedance.adsdk.lottie.m;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private float j;
    private float xt;

    public r(float f, float f2) {
        this.j = f;
        this.xt = f2;
    }

    public float j() {
        return this.j;
    }

    public String toString() {
        return j() + "x" + xt();
    }

    public float xt() {
        return this.xt;
    }

    public void j(float f, float f2) {
        this.j = f;
        this.xt = f2;
    }

    public boolean xt(float f, float f2) {
        return this.j == f && this.xt == f2;
    }

    public r() {
        this(1.0f, 1.0f);
    }
}
