package com.bytedance.msdk.j.up;

import java.util.IllegalFormatException;

/* JADX INFO: loaded from: classes2.dex */
public final class r {
    public static void j(Object obj) {
        j(obj, true, "Object can not be null.", "");
    }

    private static boolean j(Object obj, boolean z, String str, Object... objArr) {
        if (obj != null) {
            return true;
        }
        String strJ = j(str, objArr);
        if (z) {
            throw new NullPointerException(strJ);
        }
        cw.r("TTMediationSDK_ADAPTER", strJ);
        return false;
    }

    private static String j(String str, Object... objArr) {
        String strValueOf = String.valueOf(str);
        try {
            return String.format(strValueOf, objArr);
        } catch (IllegalFormatException e) {
            cw.r("TTMediationSDK_ADAPTER", "MoPub preconditions had a format exception: " + e.getMessage());
            return strValueOf;
        }
    }
}
