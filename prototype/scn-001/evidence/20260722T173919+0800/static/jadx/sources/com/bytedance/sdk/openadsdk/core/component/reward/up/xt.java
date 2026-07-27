package com.bytedance.sdk.openadsdk.core.component.reward.up;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.kt;
import com.bytedance.sdk.openadsdk.core.rn.ed;

/* JADX INFO: loaded from: classes3.dex */
public final class xt {
    public static float[] j(Context context, float f, int i) {
        float fMin;
        float fMax;
        float[] fArr = new float[2];
        float fR = ed.r(context, ed.g(context));
        float fR2 = ed.r(context, ed.oq(context));
        if (i == 2) {
            fMin = Math.max(fR, fR2);
            fMax = Math.min(fR, fR2);
        } else {
            fMin = Math.min(fR, fR2);
            fMax = Math.max(fR, fR2);
        }
        int iR = ed.r(context, ed.qv(context));
        if (ed.xt() || f != 100.0f) {
            if (i != 2) {
                fMax -= iR;
            } else {
                if ("SM-A207F".equals(kt.v())) {
                    iR *= 2;
                }
                fMin -= iR;
            }
        }
        fArr[0] = fMin;
        fArr[1] = fMax;
        return fArr;
    }

    public static int[] j(Context context, float f, float f2, int i) {
        int iMax;
        float[] fArrJ = j(context, f, i);
        float f3 = fArrJ[0];
        float f4 = fArrJ[1];
        int[] iArr = new int[4];
        int iMin = (int) (Math.min(f3, f4) * f2);
        if (i != 2) {
            float f5 = iMin;
            iMax = (int) Math.max((f4 - (((f3 - f5) - f5) / f)) / 2.0f, 0.0f);
        } else {
            float f6 = iMin;
            iMin = (int) Math.max((f3 - (((f4 - f6) - f6) * f)) / 2.0f, 0.0f);
            iMax = iMin;
        }
        iArr[0] = iMin;
        iArr[1] = iMax;
        iArr[2] = iMin;
        iArr[3] = iMax;
        return iArr;
    }
}
