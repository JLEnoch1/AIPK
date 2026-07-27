package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class vl {
    private static com.bytedance.sdk.component.j cw = null;
    private static boolean j = false;
    private static String r = "";
    private static int xt = 4;

    public static boolean cw() {
        return j;
    }

    public static void j(com.bytedance.sdk.component.j jVar) {
        cw = jVar;
    }

    public static void r(String str, String str2) {
        com.bytedance.sdk.component.j jVar = cw;
        if (jVar != null) {
            jVar.cw(r(str), str2);
        }
        if (j && str2 != null && xt <= 6) {
            Log.e(r(str), str2);
        }
    }

    public static void xt() {
        j = true;
        j(3);
    }

    public static void cw(String str, String str2) {
        com.bytedance.sdk.component.j jVar = cw;
        if (jVar != null) {
            jVar.j(r(str), str2);
        }
        if (str2 == null) {
            return;
        }
        if (str == null) {
            str = "Logger";
        }
        Log.i(r(str), str2);
    }

    public static void j(int i) {
        xt = i;
    }

    public static boolean j() {
        return xt <= 3;
    }

    public static void xt(String str) {
        if (j) {
            xt("Logger", str);
        }
    }

    public static void j(String str) {
        if (j) {
            j("Logger", str);
        }
    }

    public static void cw(String str) {
        if (j) {
            r("Logger", str);
        }
    }

    public static void xt(String str, String str2) {
        com.bytedance.sdk.component.j jVar = cw;
        if (jVar != null) {
            jVar.xt(r(str), str2);
        }
        if (j && str2 != null && xt <= 5) {
            Log.w(r(str), str2);
        }
    }

    public static void j(String str, String str2) {
        com.bytedance.sdk.component.j jVar = cw;
        if (jVar != null) {
            jVar.j(r(str), str2);
        }
        if (j && str2 != null && xt <= 4) {
            Log.i(r(str), str2);
        }
    }

    public static String r(String str) {
        if (TextUtils.isEmpty(r)) {
            return str;
        }
        return j("[" + r + "]-[" + str + "]");
    }

    public static void cw(String str, String str2, Throwable th) {
        com.bytedance.sdk.component.j jVar = cw;
        if (jVar != null) {
            jVar.xt(r(str), str2, th);
        }
        if (j) {
            if (!(str2 == null && th == null) && xt <= 6) {
                Log.e(r(str), str2, th);
            }
        }
    }

    public static void xt(String str, String str2, Throwable th) {
        com.bytedance.sdk.component.j jVar = cw;
        if (jVar != null) {
            jVar.j(r(str), str2, th);
        }
        if (j) {
            if (!(str2 == null && th == null) && xt <= 5) {
                Log.w(r(str), str2, th);
            }
        }
    }

    public static void j(String str, String str2, Throwable th) {
        com.bytedance.sdk.component.j jVar = cw;
        if (jVar != null) {
            jVar.j(r(str), str2 + Log.getStackTraceString(th));
        }
        if (j) {
            if (!(str2 == null && th == null) && xt <= 4) {
                Log.i(r(str), str2, th);
            }
        }
    }

    public static void cw(String str, Object... objArr) {
        com.bytedance.sdk.component.j jVar = cw;
        if (jVar != null) {
            jVar.cw(r(str), j(objArr));
        }
        if (j && objArr != null && xt <= 6) {
            Log.e(r(str), j(objArr));
        }
    }

    public static void xt(String str, Object... objArr) {
        com.bytedance.sdk.component.j jVar = cw;
        if (jVar != null) {
            jVar.xt(r(str), j(objArr));
        }
        if (j && objArr != null && xt <= 5) {
            Log.w(r(str), j(objArr));
        }
    }

    public static void j(String str, Object... objArr) {
        com.bytedance.sdk.component.j jVar = cw;
        if (jVar != null) {
            jVar.j(r(str), j(objArr));
        }
        if (j && objArr != null && xt <= 4) {
            Log.i(r(str), j(objArr));
        }
    }

    private static String j(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            if (obj != null) {
                sb.append(obj.toString());
            } else {
                sb.append(" null ");
            }
            sb.append(" ");
        }
        return sb.toString();
    }

    public static void j(Throwable th) {
        xt(r, "", th);
    }

    public static void j(int i, String str, String str2) {
        j(str, str2);
    }
}
