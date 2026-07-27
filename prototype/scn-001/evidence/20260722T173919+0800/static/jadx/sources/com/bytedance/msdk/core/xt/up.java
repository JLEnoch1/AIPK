package com.bytedance.msdk.core.xt;

import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private final int[] cw;
    private final String j;
    private final float[] xt;

    public up(String str, JSONArray jSONArray, JSONArray jSONArray2) {
        this.j = str;
        this.xt = new float[jSONArray.length()];
        this.cw = new int[jSONArray2.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            this.xt[i] = (float) jSONArray.optDouble(i);
        }
        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
            this.cw[i2] = jSONArray2.optInt(i2);
        }
    }

    public int j(float f) {
        int[] iArr;
        int i;
        float[] fArr = this.xt;
        int i2 = -1;
        if (fArr == null || fArr.length == 0 || (iArr = this.cw) == null || iArr.length == 0) {
            return -1;
        }
        int length = fArr.length;
        int i3 = 0;
        while (i3 < length) {
            float[] fArr2 = this.xt;
            float f2 = fArr2[i3];
            if (f > f2 && (i = i3 + 1) < length && f <= fArr2[i]) {
                int[] iArr2 = this.cw;
                return i3 < iArr2.length ? iArr2[i3] : i2;
            }
            if (i3 == length - 1 && f > f2) {
                i2 = this.cw[i3];
            }
            i3++;
        }
        return i2;
    }
}
