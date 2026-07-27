package com.bytedance.adsdk.lottie.up;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static float j(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    private static float xt(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static int j(float f, int i, int i2) {
        if (i == i2) {
            return i;
        }
        float f2 = ((i >> 24) & 255) / 255.0f;
        float fXt = xt(((i >> 16) & 255) / 255.0f);
        float fXt2 = xt(((i >> 8) & 255) / 255.0f);
        float fXt3 = xt((i & 255) / 255.0f);
        float fXt4 = xt(((i2 >> 16) & 255) / 255.0f);
        float f3 = f2 + (((((i2 >> 24) & 255) / 255.0f) - f2) * f);
        float fXt5 = fXt2 + ((xt(((i2 >> 8) & 255) / 255.0f) - fXt2) * f);
        float fXt6 = fXt3 + (f * (xt((i2 & 255) / 255.0f) - fXt3));
        return (Math.round(j(fXt + ((fXt4 - fXt) * f)) * 255.0f) << 16) | (Math.round(f3 * 255.0f) << 24) | (Math.round(j(fXt5) * 255.0f) << 8) | Math.round(j(fXt6) * 255.0f);
    }
}
