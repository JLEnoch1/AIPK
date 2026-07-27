package xyz.adscope.common.v2.dev.info;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collections;
import java.util.Iterator;
import xyz.adscope.common.v2.dev.DeviceInfoConstants;
import xyz.adscope.common.v2.log.SDKLog;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkUtil {
    private static final String PROXY_HOST = "http.proxyHost";
    private static final String PROXY_PORT = "http.proxyPort";
    private static final String VPN_MARK_PPP = "ppp0";
    private static final String VPN_MARK_TUN = "tun0";

    private NetworkUtil() {
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getConnectType(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null) {
            return DeviceInfoConstants.ConnectType.CONNECT_TYPE_UNKNOWN.getCode();
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager != null) {
            activeNetworkInfo = PermissionUtil.isPermissionGranted(context, "android.permission.ACCESS_NETWORK_STATE") ? connectivityManager.getActiveNetworkInfo() : null;
        }
        if (activeNetworkInfo == null) {
            return DeviceInfoConstants.ConnectType.CONNECT_TYPE_UNKNOWN.getCode();
        }
        int type = activeNetworkInfo.getType();
        if (type == 1) {
            return DeviceInfoConstants.ConnectType.CONNECT_TYPE_WIFI.getCode();
        }
        if (type != 0) {
            return DeviceInfoConstants.ConnectType.CONNECT_TYPE_UNKNOWN.getCode();
        }
        int subtype = activeNetworkInfo.getSubtype();
        String subtypeName = activeNetworkInfo.getSubtypeName();
        switch (subtype) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                break;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                break;
            case 13:
            case 18:
                break;
            case 19:
            default:
                if (!"TD-SCDMA".equalsIgnoreCase(subtypeName) && !"WCDMA".equalsIgnoreCase(subtypeName) && !"CDMA2000".equalsIgnoreCase(subtypeName)) {
                }
                break;
            case 20:
                break;
        }
        return DeviceInfoConstants.ConnectType.CONNECT_TYPE_UNKNOWN.getCode();
    }

    @SuppressLint({"MissingPermission"})
    public static boolean isNetworkValid(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || !PermissionUtil.isPermissionGranted(context, "android.permission.ACCESS_NETWORK_STATE")) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                return connectivityManager.getActiveNetwork() != null;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isAvailable();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isProxyConnected(Context context) {
        return (TextUtils.isEmpty(System.getProperty(PROXY_HOST)) || TextUtils.isEmpty(System.getProperty(PROXY_PORT))) ? false : true;
    }

    public static boolean isVPNConnected() {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                String name = ((NetworkInterface) it.next()).getName();
                if (VPN_MARK_TUN.equals(name) || VPN_MARK_PPP.equals(name)) {
                    return true;
                }
            }
            return false;
        } catch (SocketException e) {
            SDKLog.stack(e);
            return false;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static boolean isWifiConnected(Context context) {
        if (!PermissionUtil.isPermissionGranted(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return false;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (Build.VERSION.SDK_INT >= 23) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            return networkCapabilities != null && networkCapabilities.hasTransport(1);
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && "wifi".equalsIgnoreCase(activeNetworkInfo.getTypeName().trim());
    }
}
