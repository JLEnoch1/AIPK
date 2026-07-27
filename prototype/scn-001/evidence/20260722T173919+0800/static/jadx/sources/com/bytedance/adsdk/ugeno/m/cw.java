package com.bytedance.adsdk.ugeno.m;

import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes2.dex */
public final class cw {
    public static float j(String str, float f) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            vl.j(e);
            return f;
        }
    }

    public static int j(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            vl.j(e);
            return i;
        }
    }

    public static long j(String str, long j) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            vl.j(e);
            return j;
        }
    }

    public static double j(String str, double d) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException e) {
            vl.j(e);
            return d;
        }
    }

    public static boolean j(String str, boolean z) {
        try {
            return Boolean.parseBoolean(str);
        } catch (NumberFormatException e) {
            vl.j(e);
            return z;
        }
    }
}
