package com.bytedance.embedapplog;

/* JADX INFO: loaded from: classes2.dex */
public class uc {
    public static boolean j = false;
    public static boolean xt = false;

    public static void cw(String str, Throwable th) {
        com.bytedance.sdk.component.utils.vl.cw("TeaLog", str, th);
    }

    public static void j(String str) {
    }

    public static void j(String str, Throwable th) {
    }

    public static void j(Throwable th) {
        com.bytedance.sdk.component.utils.vl.cw("TeaLog", "", th);
    }

    public static void r(String str, Throwable th) {
        com.bytedance.sdk.component.utils.vl.j("TeaLog", str, th);
    }

    public static void xt(String str) {
        xt(str, null);
    }

    public static void xt(String str, Throwable th) {
        com.bytedance.sdk.component.utils.vl.xt("TeaLog", str, th);
    }

    public static void xt(Throwable th) {
        if (th != null) {
            com.bytedance.sdk.component.utils.vl.j("TeaLog", th.getMessage());
        }
    }
}
