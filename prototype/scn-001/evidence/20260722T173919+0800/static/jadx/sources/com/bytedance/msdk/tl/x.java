package com.bytedance.msdk.tl;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.bytedance.sdk.openadsdk.ats.AutoService;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.taobao.accs.utl.UtilityImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class x {
    private static final AtomicInteger j = new AtomicInteger(0);

    public static String a() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.ch() : "";
    }

    public static String ae() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.r() : "";
    }

    public static String av() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.ws() : "";
    }

    public static String az() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.jy() : "";
    }

    public static String ch() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.v() : "";
    }

    public static String cw() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.x() : "";
    }

    public static String f() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.mi() : "";
    }

    public static String g() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.m() : "";
    }

    public static int gq() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        if (jVar != null) {
            return jVar.h();
        }
        return 0;
    }

    public static String h() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.l() : "";
    }

    public static String i() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.az() : "";
    }

    private static int j(int i) {
        if (i == 0) {
            return 0;
        }
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                if (i == 4) {
                    return 1;
                }
                if (i == 5) {
                    return 4;
                }
                if (i != 6) {
                    return i;
                }
                return 5;
            }
        }
        return i2;
    }

    public static String j() {
        com.bytedance.sdk.component.r.xt xtVar = (com.bytedance.sdk.component.r.xt) AutoService.j(com.bytedance.sdk.component.r.xt.class);
        return xtVar != null ? xtVar.j() : "";
    }

    public static int jy() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        if (jVar != null) {
            return jVar.oq();
        }
        return 0;
    }

    public static String kt() {
        com.bytedance.sdk.component.r.j jVar;
        return (wq() && (jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class)) != null) ? jVar.i() : "";
    }

    public static String l() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.s() : "";
    }

    public static String la() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.p() : "";
    }

    public static String m() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        int iCw = 0;
        if (com.bytedance.msdk.core.j.qv().p().cw() && jVar != null) {
            iCw = jVar.cw();
        }
        return xt(iCw);
    }

    public static String mi() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.av() : "";
    }

    public static String oq() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.ae() : "";
    }

    public static int p() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        if (jVar != null) {
            return jVar.a();
        }
        return 1;
    }

    public static String qv() {
        com.bytedance.sdk.component.r.j jVar;
        return (wq() && (jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class)) != null) ? jVar.tl() : "";
    }

    public static String r() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.j() : "";
    }

    public static String rn() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.la() : "";
    }

    public static String s() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.f() : "";
    }

    public static String tj() {
        AtomicInteger atomicInteger = j;
        if (atomicInteger.intValue() > 5) {
            return null;
        }
        atomicInteger.incrementAndGet();
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        if (jVar != null) {
            return jVar.w();
        }
        return null;
    }

    public static String tl() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.up() : "";
    }

    public static int up() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        int iCw = 0;
        if (com.bytedance.msdk.core.j.qv().p().cw() && jVar != null) {
            iCw = jVar.cw();
        }
        return j(iCw);
    }

    public static String v() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.kt() : "";
    }

    public static String vl() {
        com.bytedance.sdk.component.r.j jVar;
        return (wq() && (jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class)) != null) ? jVar.g() : "";
    }

    public static String w() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.vl() : "";
    }

    private static boolean wq() {
        return com.bytedance.msdk.core.j.qv().p().cw() && r(com.bytedance.msdk.core.xt.getContext());
    }

    public static String ws() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.qv() : "";
    }

    public static String x() {
        com.bytedance.sdk.component.r.j jVar = (com.bytedance.sdk.component.r.j) AutoService.j(com.bytedance.sdk.component.r.j.class);
        return jVar != null ? jVar.tj() : "";
    }

    public static String xt() {
        com.bytedance.sdk.component.r.xt xtVar = (com.bytedance.sdk.component.r.xt) AutoService.j(com.bytedance.sdk.component.r.xt.class);
        return xtVar != null ? xtVar.xt() : "";
    }

    private static String xt(int i) {
        return i != 0 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? i != 6 ? UtilityImpl.NET_TYPE_MOBILE : NetworkUtil.NETWORK_CLASS_5G : NetworkUtil.NETWORK_CLASS_4G : "wifi" : NetworkUtil.NETWORK_CLASS_3G : NetworkUtil.NETWORK_CLASS_2G : "unknown";
    }

    public static boolean cw(Context context) {
        return com.bytedance.sdk.component.utils.ws.cw(context) == 2;
    }

    public static boolean j(Context context) {
        NetworkInfo[] allNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (allNetworkInfo = connectivityManager.getAllNetworkInfo()) != null) {
                for (NetworkInfo networkInfo : allNetworkInfo) {
                    if (networkInfo.getState() == NetworkInfo.State.CONNECTED || networkInfo.getState() == NetworkInfo.State.CONNECTING) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean r(Context context) {
        return com.bytedance.msdk.core.vl.cw.j(context, "android.permission.READ_PHONE_STATE") == 0;
    }

    public static boolean xt(Context context) {
        return com.bytedance.sdk.component.utils.ws.cw(context) == 3;
    }
}
