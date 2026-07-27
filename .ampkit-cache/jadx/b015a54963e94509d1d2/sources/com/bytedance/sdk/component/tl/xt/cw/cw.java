package com.bytedance.sdk.component.tl.xt.cw;

import android.text.TextUtils;
import com.bytedance.sdk.component.tl.j.r;
import com.bytedance.sdk.component.tl.j.up;
import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static up cw(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return com.bytedance.sdk.component.tl.xt.j.up(str);
    }

    private static boolean j(String str) {
        r rVarR;
        up upVarCw = cw(str);
        if (upVarCw == null || (rVarR = upVarCw.r()) == null) {
            return false;
        }
        return rVarR.j();
    }

    public static void r(String str, up upVar) {
        if (upVar == null) {
            return;
        }
        j(null, str, upVar.up(), 100);
    }

    private static String xt(String str) {
        r rVarR;
        up upVarCw = cw(str);
        if (upVarCw == null || (rVarR = upVarCw.r()) == null) {
            return null;
        }
        return rVarR.xt();
    }

    public static void cw(String str, up upVar) {
        if (upVar == null) {
            return;
        }
        j(null, str, upVar.up(), 6);
    }

    public static void cw(String str, String str2, up upVar) {
        if (upVar == null) {
            return;
        }
        j(str, str2, upVar.up(), 6);
    }

    public static void j(String str, up upVar) {
        if (upVar == null) {
            return;
        }
        j(null, str, upVar.up(), 4);
    }

    public static void xt(String str, up upVar) {
        if (upVar == null) {
            return;
        }
        j(null, str, upVar.up(), 5);
    }

    public static void j(String str, String str2, up upVar) {
        if (upVar == null) {
            return;
        }
        j(str, str2, upVar.up(), 4);
    }

    public static void xt(String str, String str2, up upVar) {
        if (upVar == null) {
            return;
        }
        j(str, str2, upVar.up(), 5);
    }

    public static void j(String str, String str2, String str3) {
        j(str, str2, str3, 4);
    }

    private static void j(String str, String str2, String str3, int i) {
        try {
            if (j(str3) || i == 100) {
                String strXt = xt(str3);
                if (strXt == null) {
                    strXt = "";
                }
                String str4 = strXt + "log";
                if (!TextUtils.isEmpty(str)) {
                    str4 = str4 + str;
                }
                if (i == 4) {
                    vl.j(str4, str2);
                    return;
                }
                if (i == 5) {
                    vl.xt(str4, str2);
                } else if (i == 6 || i == 100) {
                    vl.r(str4, str2);
                }
            }
        } catch (Exception e) {
            vl.j(e);
        }
    }
}
