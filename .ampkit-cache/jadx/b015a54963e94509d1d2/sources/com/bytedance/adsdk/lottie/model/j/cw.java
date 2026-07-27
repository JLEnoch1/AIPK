package com.bytedance.adsdk.lottie.model.j;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends ws<com.bytedance.adsdk.lottie.model.xt.r, com.bytedance.adsdk.lottie.model.xt.r> {
    public cw(List<com.bytedance.adsdk.lottie.m.j<com.bytedance.adsdk.lottie.model.xt.r>> list) {
        super(j(list));
    }

    private static List<com.bytedance.adsdk.lottie.m.j<com.bytedance.adsdk.lottie.model.xt.r>> j(List<com.bytedance.adsdk.lottie.m.j<com.bytedance.adsdk.lottie.model.xt.r>> list) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, j(list.get(i)));
        }
        return list;
    }

    @Override // com.bytedance.adsdk.lottie.model.j.ws, com.bytedance.adsdk.lottie.model.j.jy
    public /* bridge */ /* synthetic */ List cw() {
        return super.cw();
    }

    @Override // com.bytedance.adsdk.lottie.model.j.ws
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.bytedance.adsdk.lottie.model.j.ws, com.bytedance.adsdk.lottie.model.j.jy
    public /* bridge */ /* synthetic */ boolean xt() {
        return super.xt();
    }

    private static com.bytedance.adsdk.lottie.m.j<com.bytedance.adsdk.lottie.model.xt.r> j(com.bytedance.adsdk.lottie.m.j<com.bytedance.adsdk.lottie.model.xt.r> jVar) {
        com.bytedance.adsdk.lottie.model.xt.r rVar = jVar.j;
        com.bytedance.adsdk.lottie.model.xt.r rVar2 = jVar.xt;
        if (rVar == null || rVar2 == null || rVar.j().length == rVar2.j().length) {
            return jVar;
        }
        float[] fArrJ = j(rVar.j(), rVar2.j());
        return jVar.j(rVar.j(fArrJ), rVar2.j(fArrJ));
    }

    static float[] j(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f = Float.NaN;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            float f2 = fArr3[i2];
            if (f2 != f) {
                fArr3[i] = f2;
                i++;
                f = fArr3[i2];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i);
    }

    @Override // com.bytedance.adsdk.lottie.model.j.jy
    public com.bytedance.adsdk.lottie.j.xt.j<com.bytedance.adsdk.lottie.model.xt.r, com.bytedance.adsdk.lottie.model.xt.r> j() {
        return new com.bytedance.adsdk.lottie.j.xt.up(this.j);
    }
}
