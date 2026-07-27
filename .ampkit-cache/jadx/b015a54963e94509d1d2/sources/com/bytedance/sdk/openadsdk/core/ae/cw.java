package com.bytedance.sdk.openadsdk.core.ae;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.wq;
import defpackage.ga5;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    private static ga5 j;

    public static void cw(String str, String str2) {
        ga5 ga5VarR = r();
        if (ga5VarR == null) {
            return;
        }
        ga5VarR.r(str, str2);
    }

    public static void j(xt xtVar) {
        if (r() == null) {
            return;
        }
        j.j(xtVar);
    }

    private static ga5 r() {
        if (j == null) {
            j = wq.j().up();
        }
        return j;
    }

    public static void xt(String str, String str2) {
        ga5 ga5VarR = r();
        if (ga5VarR == null) {
            return;
        }
        ga5VarR.cw(str, str2);
    }

    public static void cw() {
        ga5 ga5VarR = r();
        if (ga5VarR == null) {
            return;
        }
        ga5VarR.xt();
    }

    public static void j() {
        ga5 ga5VarR = r();
        if (ga5VarR == null) {
            return;
        }
        ga5VarR.j();
    }

    public static void xt(String str, String str2, Throwable th) {
        ga5 ga5VarR = r();
        if (ga5VarR == null) {
            return;
        }
        ga5VarR.xt(str, str2, th);
    }

    public static void r(String str, String str2) {
        ga5 ga5VarR = r();
        if (ga5VarR == null) {
            return;
        }
        ga5VarR.up(str, str2);
    }

    public static void j(int i) {
        ga5 ga5VarR = r();
        if (ga5VarR == null) {
            return;
        }
        ga5VarR.j(i);
    }

    public static void xt() {
        ga5 ga5VarR = r();
        if (ga5VarR == null) {
            return;
        }
        ga5VarR.cw();
    }

    public static void j(String str, String str2) {
        ga5 ga5VarR = r();
        if (ga5VarR == null) {
            return;
        }
        ga5VarR.xt(str, str2);
    }

    public static void j(String str, String str2, Throwable th) {
        ga5 ga5VarR = r();
        if (ga5VarR == null) {
            return;
        }
        ga5VarR.j(str, str2, th);
    }

    public static void j(String str, Throwable th) {
        ga5 ga5VarR = r();
        if (ga5VarR == null) {
            return;
        }
        ga5VarR.xt(str, th);
    }

    public static boolean j(Context context, JSONObject jSONObject) {
        ga5 ga5VarR = r();
        if (ga5VarR == null) {
            return false;
        }
        ga5VarR.a(context, jSONObject);
        return true;
    }

    public static void j(Context context, String str, String str2) {
        ga5 ga5VarR = r();
        if (ga5VarR == null) {
            return;
        }
        ga5VarR.j(context, str, str2);
    }

    public static void j(String str) {
        ga5 ga5VarR = r();
        if (ga5VarR == null) {
            return;
        }
        ga5VarR.j(str);
    }
}
