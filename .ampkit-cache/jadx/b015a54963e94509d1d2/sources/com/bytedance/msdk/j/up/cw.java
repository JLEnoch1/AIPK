package com.bytedance.msdk.j.up;

import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static int cw = 4;
    static boolean j = true;
    private static boolean xt = false;

    public static void cw(String str, String str2) {
        if (xt() && str2 != null && cw <= 5) {
            vl.xt(str, str2);
        }
    }

    public static void j(int i) {
        cw = i;
    }

    public static void r(String str, String str2) {
        if (xt() && str2 != null && cw <= 6) {
            vl.r(str, str2);
        }
    }

    public static boolean xt() {
        return com.bytedance.msdk.tl.vl.j || xt;
    }

    public static void j() {
        xt = true;
        j(3);
    }

    public static void xt(String str) {
        if (xt()) {
            xt("Logger", str);
        }
    }

    public static void cw(String str) {
        if (xt()) {
            r("Logger", str);
        }
    }

    public static void j(String str) {
        if (xt()) {
            j("Logger", str);
        }
    }

    public static void xt(String str, String str2) {
        if (xt() && str2 != null && cw <= 4) {
            vl.j(str, str2);
        }
    }

    public static void j(String str, String str2) {
        xt();
    }

    public static void j(String str, String str2, Throwable th) {
        xt();
    }

    public static void xt(String str, String str2, Throwable th) {
        if (xt()) {
            if (!(str2 == null && th == null) && cw <= 6) {
                vl.cw(str, str2, th);
            }
        }
    }
}
