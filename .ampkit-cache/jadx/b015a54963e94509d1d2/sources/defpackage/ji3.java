package defpackage;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class ji3 {
    public static String a(Context context) {
        return yz2.f(context, "cai_share_preference", "ACCESS_TOKEN");
    }

    public static boolean b(Context context, String str) {
        return yz2.a(context, "cai_share_preference", str, true);
    }

    public static br1 c(Context context) {
        int iD = d(context);
        br1 br1Var = new br1();
        try {
            if (iD == Integer.MIN_VALUE) {
                br1Var.p("status", -1);
            } else {
                Long lE = e(context);
                String strG = g(context);
                String strA = a(context);
                br1Var.p("status", Integer.valueOf(iD));
                if (lE != null) {
                    br1Var.p("userId", lE);
                }
                if (strG != null) {
                    br1Var.s("tokenType", strG);
                }
                if (strA != null) {
                    br1Var.s("accessToken", strA);
                }
            }
        } catch (Exception unused) {
        }
        return br1Var;
    }

    public static int d(Context context) {
        return yz2.c(context, "cai_share_preference", "LOGIN_STATUS", Integer.MIN_VALUE);
    }

    public static Long e(Context context) {
        return yz2.d(context, "cai_share_preference", "LOGIN_USER_ID");
    }

    public static String f(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return yz2.g(context, "cai_custom_h5_share_preference", "prefix__custom__" + str, "");
    }

    public static String g(Context context) {
        return yz2.f(context, "cai_share_preference", "TOKEN_TYPE");
    }

    public static void h(Context context, String str, boolean z) {
        yz2.h(context, "cai_share_preference", str, z);
    }

    public static void i(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        yz2.i(context, "cai_custom_h5_share_preference", "prefix__custom__" + str, str2);
    }
}
