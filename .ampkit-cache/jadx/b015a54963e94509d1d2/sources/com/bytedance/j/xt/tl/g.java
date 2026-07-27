package com.bytedance.j.xt.tl;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.bytedance.j.xt.ae.xt;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: com.bytedance.j.xt.tl.g$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[xt.EnumC0221xt.values().length];
            j = iArr;
            try {
                iArr[xt.EnumC0221xt.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[xt.EnumC0221xt.MOBILE_2G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                j[xt.EnumC0221xt.MOBILE_3G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                j[xt.EnumC0221xt.MOBILE_4G.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                j[xt.EnumC0221xt.MOBILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private static xt.EnumC0221xt cw(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return xt.EnumC0221xt.NONE;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (1 == type) {
                    return xt.EnumC0221xt.WIFI;
                }
                if (type != 0) {
                    return xt.EnumC0221xt.MOBILE;
                }
                switch (((TelephonyManager) context.getSystemService("phone")).getNetworkType()) {
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return xt.EnumC0221xt.MOBILE_3G;
                    case 4:
                    case 7:
                    case 11:
                    default:
                        return xt.EnumC0221xt.MOBILE;
                    case 13:
                        return xt.EnumC0221xt.MOBILE_4G;
                }
            }
            return xt.EnumC0221xt.NONE;
        } catch (Throwable unused) {
            return xt.EnumC0221xt.MOBILE;
        }
    }

    public static String j(Context context) {
        return j(cw(context));
    }

    public static boolean xt(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                if (activeNetworkInfo.isAvailable()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static String j(xt.EnumC0221xt enumC0221xt) {
        try {
            int i = AnonymousClass1.j[enumC0221xt.ordinal()];
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "" : UtilityImpl.NET_TYPE_MOBILE : NetworkUtil.NETWORK_CLASS_4G : NetworkUtil.NETWORK_CLASS_3G : NetworkUtil.NETWORK_CLASS_2G : "wifi";
        } catch (Exception unused) {
            return "";
        }
    }
}
