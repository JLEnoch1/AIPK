package com.bytedance.sdk.openadsdk.api;

import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    private static boolean j = false;
    private static int xt = 4;

    public static void cw(String str, String str2) {
        if (j && str2 != null && xt <= 4) {
            vl.j(str, str2);
        }
    }

    public static void j(int i) {
        xt = i;
    }

    public static void j(String str, String str2) {
    }

    public static void j(String str, String str2, Throwable th) {
    }

    public static void r(String str, String str2) {
        if (j && str2 != null && xt <= 5) {
            vl.xt(str, str2);
        }
    }

    public static void up(String str, String str2) {
        if (j && str2 != null && xt <= 6) {
            vl.r(str, str2);
        }
    }

    public static void xt(String str) {
        if (j) {
            r("TTLogger", str);
        }
    }

    public static void xt(String str, String str2) {
    }

    public static void xt(String str, String str2, Throwable th) {
    }

    public static void j() {
        j = true;
        j(3);
    }

    public static void xt(String str, Object... objArr) {
        if (j && objArr != null && xt <= 5) {
            j(objArr);
        }
    }

    public static void cw(String str, String str2, Throwable th) {
        if (j) {
            if (!(str2 == null && th == null) && xt <= 4) {
                vl.j(str, str2, th);
            }
        }
    }

    public static void j(String str, Object... objArr) {
        if (j && objArr != null && xt <= 3) {
            j(objArr);
        }
    }

    public static void r(String str, String str2, Throwable th) {
        if (j) {
            if (!(str2 == null && th == null) && xt <= 5) {
                vl.xt(str, str2, th);
            }
        }
    }

    public static void up(String str, String str2, Throwable th) {
        if (j) {
            if (!(str2 == null && th == null) && xt <= 6) {
                vl.cw(str, str2, th);
            }
        }
    }

    public static void cw(String str) {
        if (j) {
            up("TTLogger", str);
        }
    }

    public static void j(String str) {
        if (j) {
            cw("TTLogger", str);
        }
    }

    public static void j(Throwable th) {
        r("TTLogger", "", th);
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
}
