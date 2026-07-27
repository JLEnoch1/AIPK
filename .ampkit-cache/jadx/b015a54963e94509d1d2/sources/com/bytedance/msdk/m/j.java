package com.bytedance.msdk.m;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.bytedance.msdk.api.r.oq;
import com.bytedance.msdk.core.j.j.up;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static int cw(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return 0;
        }
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (TextUtils.isEmpty(str2)) {
            return 1;
        }
        if (str.startsWith("v") || str.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            str = str.substring(1);
        }
        if (str2.startsWith("v") || str2.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            str2 = str2.substring(1);
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
        for (int i = 0; i < iMin; i++) {
            if (strArrSplit[i].length() != strArrSplit2[i].length()) {
                return strArrSplit[i].length() > strArrSplit2[i].length() ? 1 : -1;
            }
            int iCompareTo = strArrSplit[i].compareTo(strArrSplit2[i]);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        if (strArrSplit.length == strArrSplit2.length) {
            return 0;
        }
        return strArrSplit.length > strArrSplit2.length ? 1 : -1;
    }

    public static void j() {
        try {
            if (com.bytedance.msdk.j.up.cw.xt() && oq.j()) {
                xt();
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean r(String str, String str2) {
        if (str == null || str2 == null || str.length() == 0 || str2.length() == 0 || str.length() > str2.length()) {
            return false;
        }
        if (str.startsWith("v") || str.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            str = str.substring(1);
        }
        if (str2.startsWith("v") || str2.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            str2 = str2.substring(1);
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        for (int i = 0; i < strArrSplit.length; i++) {
            if (strArrSplit[i].length() == strArrSplit[i].length() && strArrSplit[i].compareTo(strArrSplit2[i]) != 0) {
                return false;
            }
        }
        return true;
    }

    private static synchronized void xt() {
        if (com.bytedance.msdk.core.xt.getContext() == null) {
            return;
        }
        com.bytedance.msdk.ae.j.xt.j().r();
    }

    public static boolean j(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str.equals(MediationConstant.ADN_BAIDU) || str.equals(MediationConstant.ADN_ADMOB) || str.equals(MediationConstant.ADN_PANGLE)) {
            return true;
        }
        switch (str) {
            case "klevin":
                if (cw(str2, "2.11.0.3") != 0) {
                    com.bytedance.msdk.j.up.cw.r("TTMediationSDK_InitChecker", "klevin版本不符合, 要求版本等于2.11.0.3，当前是" + str2);
                    return false;
                }
                com.bytedance.msdk.j.up.cw.j("TTMediationSDK_InitChecker", "klevin版本正常, 要求版本等于2.11.0.3，当前是" + str2);
                return true;
            case "sigmob":
                if (cw(str2, "4.22.2") != 0) {
                    com.bytedance.msdk.j.up.cw.r("TTMediationSDK_InitChecker", "sigmob版本不符合, 要求版本等于4.22.2，当前是" + str2);
                    return false;
                }
                com.bytedance.msdk.j.up.cw.j("TTMediationSDK_InitChecker", "sigmob版本正常, 要求版本等于4.22.2，当前是" + str2);
                return true;
            case "xiaomi":
                if (cw(str2, "2.11.0.3.31") != 0) {
                    com.bytedance.msdk.j.up.cw.r("TTMediationSDK_InitChecker", "xiaomi版本不符合, 要求版本等于2.11.0.3.31，当前是" + str2);
                    return false;
                }
                com.bytedance.msdk.j.up.cw.j("TTMediationSDK_InitChecker", "xiaomi版本正常, 要求版本等于2.11.0.3.31，当前是" + str2);
                return true;
            case "ks":
                if (cw(str2, "3.3.76.5") != 0) {
                    com.bytedance.msdk.j.up.cw.r("TTMediationSDK_InitChecker", "快手版本不符合, 要求版本等于3.3.76.5，当前是" + str2);
                    return false;
                }
                com.bytedance.msdk.j.up.cw.j("TTMediationSDK_InitChecker", "快手版本正常, 要求版本等于3.3.76.5，当前是" + str2);
                return true;
            case "gdt":
                if (cw(str2, "4.640.1510") != 0) {
                    com.bytedance.msdk.j.up.cw.r("TTMediationSDK_InitChecker", "gdt版本不符合，要求等于4.640.1510，当前是" + str2);
                    return false;
                }
                com.bytedance.msdk.j.up.cw.j("TTMediationSDK_InitChecker", "gdt版本正常，要求等于4.640.1510，当前是" + str2);
                return true;
            case "unity":
                if (cw(str2, "4.3.0") != 0) {
                    com.bytedance.msdk.j.up.cw.r("TTMediationSDK_InitChecker", "unity版本不符合，要求等于4.3.0，当前是" + str2);
                    return false;
                }
                com.bytedance.msdk.j.up.cw.j("TTMediationSDK_InitChecker", "unity版本正常，要求等于4.3.0，当前是" + str2);
                return true;
            case "mintegral":
                if (!TextUtils.isEmpty(str2) && str2.contains("16.6.57")) {
                    com.bytedance.msdk.j.up.cw.j("TTMediationSDK_InitChecker", "Mintegral版本正常, 要求版本等于16.6.57，当前是" + str2);
                    return true;
                }
                com.bytedance.msdk.j.up.cw.r("TTMediationSDK_InitChecker", "Mintegral版本不符合, 要求版本等于16.6.57，当前是" + str2);
                return false;
            default:
                return false;
        }
    }

    public static boolean xt(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str.equals(MediationConstant.ADN_PANGLE)) {
            return true;
        }
        switch (str) {
            case "klevin":
                if (r("2.11.0.3", str2)) {
                    j("klevinAdapter", "2.11.0.3", str2);
                    return true;
                }
                xt("klevinAdapter", "2.11.0.3", str2);
                return false;
            case "sigmob":
                if (r("4.22.2", str2)) {
                    j("sigmobAdapter", "4.22.2", str2);
                    return true;
                }
                xt("sigmobAdapter", "4.22.2", str2);
                return false;
            case "xiaomi":
                if (r("2.11.0.3.31", str2)) {
                    j("xiaomiAdapter", "2.11.0.3.31", str2);
                    return true;
                }
                xt("xiaomiAdapter", "2.11.0.3.31", str2);
                return false;
            case "ks":
                if (up.cw(MediationConstant.ADN_KS) != null) {
                    return false;
                }
                if (r("3.3.76.5", str2)) {
                    j("ksAdapter", "3.3.76.5", str2);
                    return true;
                }
                xt("ksAdapter", "3.3.76.5", str2);
                return false;
            case "gdt":
                if (up.cw(MediationConstant.ADN_GDT) != null) {
                    return false;
                }
                if (r("4.640.1510", str2)) {
                    j("gdtAdapter", "4.640.1510", str2);
                    return true;
                }
                xt("gdtAdapter", "4.640.1510", str2);
                return false;
            case "admob":
                if (r("17.2.0", str2)) {
                    j("admobAdapter", "17.2.0", str2);
                    return true;
                }
                xt("admobAdapter", "17.2.0", str2);
                return false;
            case "baidu":
                if (r("9.3905", str2)) {
                    j("baiduAdapter", "9.3905", str2);
                    return true;
                }
                xt("baiduAdapter", "9.3905", str2);
                return false;
            case "unity":
                if (r("4.3.0", str2)) {
                    j("unityAdapter", "4.3.0", str2);
                    return true;
                }
                xt("unityAdapter", "4.3.0", str2);
                return false;
            case "mintegral":
                if (r("16.6.57", str2)) {
                    j("mtgAdapter", "16.6.57", str2);
                    return true;
                }
                xt("mtgAdapter", "16.6.57", str2);
                return false;
            default:
                return false;
        }
    }

    private static void j(String str, String str2, String str3) {
        com.bytedance.msdk.j.up.cw.j("TTMediationSDK_InitChecker", str + "接入版本正常, 要求版为：" + str2 + "，当前版本为：" + str3);
    }

    private static void xt(String str, String str2, String str3) {
        com.bytedance.msdk.j.up.cw.r("TTMediationSDK_InitChecker", str + "接入版本不符合, 要求版为：" + str2 + ".x，当前版本为：" + str3);
    }
}
