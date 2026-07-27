package com.bytedance.pangle.util;

import android.os.Build;
import android.text.TextUtils;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    public static boolean ae() {
        return Build.VERSION.SDK_INT <= 25;
    }

    public static boolean av() {
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            return i == 28 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    public static boolean az() {
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            return i == 27 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    public static boolean cw() {
        return false;
    }

    public static boolean g() {
        int i = Build.VERSION.SDK_INT;
        return i >= 29 && i <= 30;
    }

    public static boolean i() {
        return Build.VERSION.SDK_INT == 29;
    }

    public static boolean j() {
        return true;
    }

    public static boolean jy() {
        int i = Build.VERSION.SDK_INT;
        return i >= 24 && i <= 28;
    }

    public static boolean kt() {
        return TextUtils.equals(Build.BRAND.toLowerCase(), AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI);
    }

    public static boolean m() {
        return Build.VERSION.SDK_INT < 23;
    }

    public static boolean mi() {
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            return i == 30 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    public static boolean oq() {
        return Build.VERSION.SDK_INT >= 23;
    }

    public static boolean qv() {
        return Build.VERSION.SDK_INT > 23;
    }

    public static boolean r() {
        return Build.VERSION.SDK_INT <= 28;
    }

    public static boolean tj() {
        return TextUtils.equals(Build.BRAND.toLowerCase(), "samsung");
    }

    public static boolean tl() {
        int i = Build.VERSION.SDK_INT;
        return i >= 26 && i <= 28;
    }

    public static boolean up() {
        return Build.VERSION.SDK_INT <= 23;
    }

    public static boolean vl() {
        int i = Build.VERSION.SDK_INT;
        return i >= 24 && i <= 25;
    }

    public static boolean w() {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            return i == 29 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    public static boolean ws() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static boolean xt() {
        return Build.VERSION.SDK_INT > 22;
    }
}
