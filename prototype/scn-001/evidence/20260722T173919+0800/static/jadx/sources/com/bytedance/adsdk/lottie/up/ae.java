package com.bytedance.adsdk.lottie.up;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    private float j;
    private int xt;

    public void j(float f) {
        float f2 = this.j + f;
        this.j = f2;
        int i = this.xt + 1;
        this.xt = i;
        if (i == Integer.MAX_VALUE) {
            this.j = f2 / 2.0f;
            this.xt = i / 2;
        }
    }
}
