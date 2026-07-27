package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: loaded from: classes2.dex */
public class ws {
    public static String ae(Context context) {
        int iCw = cw(context);
        return iCw != 2 ? iCw != 3 ? iCw != 4 ? iCw != 5 ? iCw != 6 ? UtilityImpl.NET_TYPE_MOBILE : NetworkUtil.NETWORK_CLASS_5G : NetworkUtil.NETWORK_CLASS_4G : "wifi" : NetworkUtil.NETWORK_CLASS_3G : NetworkUtil.NETWORK_CLASS_2G;
    }

    public static int cw(Context context) {
        return ch.j(context, 60000L);
    }

    public static void j(az azVar) {
        ch.j(azVar);
    }

    public static boolean m(Context context) {
        return cw(context) == 6;
    }

    public static boolean r(Context context) {
        return cw(context) == 4;
    }

    public static boolean up(Context context) {
        return cw(context) == 5;
    }

    public static int xt(Context context) {
        int iCw = cw(context);
        if (iCw == 1) {
            return 0;
        }
        if (iCw == 4) {
            return 1;
        }
        if (iCw == 5) {
            return 4;
        }
        if (iCw != 6) {
            return iCw;
        }
        return 6;
    }

    public static boolean j(Context context) {
        return cw(context) != 0;
    }

    public static boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http://") || str.startsWith("https://");
    }
}
