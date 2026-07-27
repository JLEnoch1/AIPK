package com.alibaba.mtl.log.d;

import android.os.Process;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public class i {
    private static boolean L = false;
    private static boolean M = false;
    private static String aj = "UTAnalytics:";

    public static void a(String str, Object... objArr) {
        if (M) {
            String str2 = aj + str;
            StringBuilder sb = new StringBuilder();
            sb.append("pid:");
            sb.append(Process.myPid());
            sb.append(" ");
            if (objArr != null) {
                for (Object obj : objArr) {
                    if (obj != null) {
                        String string = obj.toString();
                        if (string.endsWith(Constants.COLON_SEPARATOR) || string.endsWith(": ")) {
                            sb.append(string);
                        } else {
                            sb.append(string);
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                }
            }
            Log.d(str2, sb.toString());
        }
    }

    public static void d(boolean z) {
        M = z;
    }

    public static boolean k() {
        return L;
    }

    public static boolean l() {
        return M;
    }

    public static void a(String str, Object obj, Throwable th) {
        if (l() || k()) {
            Log.w(str + aj, obj + "", th);
        }
    }

    public static void a(String str, Object obj) {
        if (l() || k()) {
            Log.w(str + aj, obj + "");
        }
    }

    public static void a(String str, String... strArr) {
        if (M) {
            String str2 = aj + str;
            StringBuilder sb = new StringBuilder();
            sb.append("pid:");
            sb.append(Process.myPid());
            sb.append(" ");
            if (strArr != null) {
                for (String str3 : strArr) {
                    if (str3 != null) {
                        if (!str3.endsWith(Constants.COLON_SEPARATOR) && !str3.endsWith(": ")) {
                            sb.append(str3);
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        } else {
                            sb.append(str3);
                        }
                    }
                }
            }
            Log.i(str2, sb.toString());
        }
    }
}
