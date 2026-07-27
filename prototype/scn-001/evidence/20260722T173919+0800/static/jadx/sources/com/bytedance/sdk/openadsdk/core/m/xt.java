package com.bytedance.sdk.openadsdk.core.m;

import com.bytedance.sdk.openadsdk.core.v;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static volatile Random j = null;
    private static volatile boolean xt = false;

    private static Random cw() {
        if (j != null) {
            return j;
        }
        Random randomCw = com.bytedance.sdk.component.utils.j.cw();
        j = randomCw;
        return randomCw;
    }

    public static boolean j() {
        return xt;
    }

    public static void xt() {
        j(v.xt().n(), true);
    }

    public static boolean j(float f, boolean z) {
        if (f <= 0.0f) {
            if (z) {
                xt = false;
            }
            return false;
        }
        int iNextInt = cw().nextInt(100);
        int i = (int) (f * 100.0f);
        if (z) {
            xt = iNextInt < i;
        }
        return iNextInt < i;
    }
}
