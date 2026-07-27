package com.netease.nimlib.o;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Uri f15887a = Uri.parse("content://telephony/carriers/preferapn");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f15888b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f15889c = null;

    public static int a(Context context) {
        NetworkInfo networkInfoD = d(context);
        if (networkInfoD == null) {
            return -1;
        }
        return networkInfoD.getType();
    }

    public static boolean b(Context context) {
        NetworkInfo networkInfoD = d(context);
        return networkInfoD != null && networkInfoD.isAvailable();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(Context context) {
        Network activeNetwork;
        boolean zHasCapability = false;
        try {
        } catch (Exception e) {
            e = e;
        }
        if (!h(context)) {
            return false;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            boolean z = activeNetworkInfo.isConnected();
            try {
                if (Build.VERSION.SDK_INT < 23) {
                    return z;
                }
                if (!z || (activeNetwork = connectivityManager.getActiveNetwork()) == null) {
                    return false;
                }
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities == null) {
                    return z;
                }
                zHasCapability = networkCapabilities.hasCapability(16);
                com.netease.nimlib.log.c.b.a.d("NetworkUtil", "isNetworkConnected validated = " + zHasCapability + ",internet = " + networkCapabilities.hasCapability(12));
            } catch (Exception e2) {
                e = e2;
                zHasCapability = z;
                com.netease.nimlib.log.c.b.a.d("NetworkUtil", "isNetworkConnected error ", e);
            }
        }
        return zHasCapability;
        com.netease.nimlib.log.c.b.a.d("NetworkUtil", "isNetworkConnected error ", e);
        return zHasCapability;
    }

    @Nullable
    public static NetworkInfo d(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (h(context)) {
                return connectivityManager.getActiveNetworkInfo();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean e(Context context) {
        int iJ = j(context);
        return iJ == 1 || iJ == 2 || iJ == 3 || iJ == 4;
    }

    public static boolean f(Context context) {
        try {
            NetworkInfo networkInfoD = d(context);
            if (networkInfoD != null) {
                if (networkInfoD.getType() == 1) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static String g(Context context) {
        NetworkInfo networkInfoD = d(context);
        if (networkInfoD == null) {
            return "";
        }
        if (networkInfoD.getType() == 1) {
            return networkInfoD.getTypeName();
        }
        return networkInfoD.getTypeName() + " [" + l(context) + "#" + networkInfoD.getSubtypeName() + "]";
    }

    public static boolean h(Context context) {
        if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getApplicationInfo().packageName) == 0) {
            return true;
        }
        com.netease.nimlib.log.c.b.a.e("NetworkUtil", "without permission to ACCESS_NETWORK_STATE");
        return false;
    }

    public static String i(Context context) {
        int iJ = j(context);
        return iJ == 1 ? "2G" : iJ == 2 ? "3G" : iJ == 3 ? "4G" : iJ == 4 ? "5G" : iJ == 10 ? "WIFI" : GrsBaseInfo.CountryCodeSource.UNKNOWN;
    }

    public static int j(Context context) {
        NetworkInfo networkInfoD = d(context);
        if (networkInfoD == null) {
            return 0;
        }
        if (networkInfoD.getType() != 0) {
            return networkInfoD.getType() == 1 ? 10 : 0;
        }
        int subtype = networkInfoD.getSubtype();
        if (subtype == 20) {
            return 4;
        }
        switch (subtype) {
        }
        return 0;
    }

    public static String k(Context context) {
        if (context == null) {
            return "";
        }
        if (!s.a(context, "android.permission.READ_PHONE_STATE")) {
            com.netease.nimlib.log.c.b.a.e("NetworkUtil", "getSimOperator without permission to READ_PHONE_STATE");
            return "";
        }
        if (f15889c != null) {
            com.netease.nimlib.log.c.b.a.d("NetworkUtil", "getSimOperator simOperator from cache = " + f15889c);
            return f15889c;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                String simOperator = telephonyManager.getSimOperator();
                f15889c = simOperator;
                if (simOperator == null) {
                    f15889c = "";
                }
                com.netease.nimlib.log.c.b.a.d("NetworkUtil", "first getSimOperator simOperator = " + f15889c);
            }
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("NetworkUtil", "getSimOperator exception", e);
            f15889c = "";
        }
        return f15889c;
    }

    public static String l(Context context) {
        if (context == null) {
            return "";
        }
        if (!s.a(context, "android.permission.READ_PHONE_STATE")) {
            com.netease.nimlib.log.c.b.a.e("NetworkUtil", "getNetworkOperatorName without permission to READ_PHONE_STATE");
            return "";
        }
        if (f15888b != null) {
            com.netease.nimlib.log.c.b.a.d("NetworkUtil", "getNetworkOperatorName networkOperatorName from cache = " + f15888b);
            return f15888b;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                f15888b = networkOperatorName;
                if (networkOperatorName == null) {
                    f15888b = "";
                }
                com.netease.nimlib.log.c.b.a.d("NetworkUtil", "first getNetworkOperatorName networkOperatorName = " + f15888b);
            }
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("NetworkUtil", "getNetworkOperatorName exception", e);
            f15888b = "";
        }
        return f15888b;
    }

    public static com.netease.nimlib.network.a.a m(Context context) {
        com.netease.nimlib.network.a.a aVar;
        com.netease.nimlib.network.a.a aVar2 = com.netease.nimlib.network.a.a.UNKNOWN;
        try {
            if (Build.VERSION.SDK_INT < 23) {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
                NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(1);
                aVar = (networkInfo == null || !networkInfo.isAvailable()) ? (networkInfo2 == null || !networkInfo2.isAvailable()) ? com.netease.nimlib.network.a.a.NONE : com.netease.nimlib.network.a.a.WIFI : com.netease.nimlib.network.a.a.MOBILE;
            } else {
                aVar = p(context) ? com.netease.nimlib.network.a.a.MOBILE : o(context) ? com.netease.nimlib.network.a.a.WIFI : com.netease.nimlib.network.a.a.NONE;
            }
            aVar2 = aVar;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NetworkUtil", "getNetWorkState exception", th);
        }
        com.netease.nimlib.log.c.b.a.d("NetworkUtil", "getNetWorkState result = " + aVar2);
        return aVar2;
    }

    public static boolean n(Context context) {
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            boolean z = activeNetworkInfo != null && activeNetworkInfo.isConnected();
            if (Build.VERSION.SDK_INT < 23) {
                return z;
            }
            if (!z) {
                return false;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return false;
            }
            boolean zHasCapability = networkCapabilities.hasCapability(16);
            boolean zHasCapability2 = networkCapabilities.hasCapability(12);
            com.netease.nimlib.log.c.b.a.d("NetworkUtil", "isOnline validated = " + zHasCapability + ",internet = " + zHasCapability2);
            return networkCapabilities.hasTransport(0) ? zHasCapability : zHasCapability || zHasCapability2;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NetworkUtil", "isOnline exception", th);
            return false;
        }
    }

    public static boolean o(Context context) {
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 23) {
            NetworkInfo networkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(1);
            if (networkInfo != null) {
                return networkInfo.isAvailable();
            }
        } else {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
                return networkCapabilities.hasTransport(1);
            }
        }
        return false;
    }

    public static boolean p(Context context) {
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 23) {
            NetworkInfo networkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(0);
            if (networkInfo != null) {
                return networkInfo.isAvailable();
            }
        } else {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
                return networkCapabilities.hasTransport(0);
            }
        }
        return false;
    }
}
