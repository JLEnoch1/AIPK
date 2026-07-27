package com.bytedance.msdk.j.up;

import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    private static float cw = -1.0f;
    private static float j = -1.0f;
    private static int r = -1;
    private static int up = -1;
    private static int xt = -1;

    static {
        j(com.bytedance.msdk.core.xt.getContext());
    }

    public static int cw(Context context) {
        j(context);
        return up;
    }

    public static void j(Context context) {
        Context context2 = context == null ? com.bytedance.msdk.core.xt.getContext() : context;
        if (context2 == null) {
            return;
        }
        DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
        j = displayMetrics.density;
        xt = displayMetrics.densityDpi;
        cw = displayMetrics.scaledDensity;
        r = displayMetrics.widthPixels;
        up = displayMetrics.heightPixels;
        if (context == null || context.getResources() == null || context.getResources().getConfiguration() == null) {
            return;
        }
        if (context.getResources().getConfiguration().orientation == 1) {
            int i = r;
            int i2 = up;
            if (i > i2) {
                r = i2;
                up = i;
                return;
            }
            return;
        }
        int i3 = r;
        int i4 = up;
        if (i3 < i4) {
            r = i4;
            up = i3;
        }
    }

    public static float r(Context context) {
        j(context);
        return j;
    }

    public static int up(Context context) {
        j(context);
        return xt;
    }

    public static int xt(Context context) {
        j(context);
        return r;
    }

    public static int xt(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int j(Context context, float f) {
        j(context);
        float fR = r(context);
        if (fR <= 0.0f) {
            fR = 1.0f;
        }
        return (int) ((f / fR) + 0.5f);
    }
}
