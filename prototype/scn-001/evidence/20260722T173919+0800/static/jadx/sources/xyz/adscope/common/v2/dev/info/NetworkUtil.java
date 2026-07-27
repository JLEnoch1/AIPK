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
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getConnectType(android.content.Context r2) {
        /*
            if (r2 != 0) goto L9
            xyz.adscope.common.v2.dev.DeviceInfoConstants$ConnectType r2 = xyz.adscope.common.v2.dev.DeviceInfoConstants.ConnectType.CONNECT_TYPE_UNKNOWN
            int r2 = r2.getCode()
            return r2
        L9:
            android.content.Context r0 = r2.getApplicationContext()
            java.lang.String r1 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            if (r0 == 0) goto L24
            java.lang.String r1 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r2 = xyz.adscope.common.v2.dev.info.PermissionUtil.isPermissionGranted(r2, r1)     // Catch: java.lang.Throwable -> L24
            if (r2 == 0) goto L24
            android.net.NetworkInfo r2 = r0.getActiveNetworkInfo()     // Catch: java.lang.Throwable -> L24
            goto L25
        L24:
            r2 = 0
        L25:
            if (r2 != 0) goto L2e
            xyz.adscope.common.v2.dev.DeviceInfoConstants$ConnectType r2 = xyz.adscope.common.v2.dev.DeviceInfoConstants.ConnectType.CONNECT_TYPE_UNKNOWN
            int r2 = r2.getCode()
            return r2
        L2e:
            int r0 = r2.getType()
            r1 = 1
            if (r0 != r1) goto L3c
            xyz.adscope.common.v2.dev.DeviceInfoConstants$ConnectType r2 = xyz.adscope.common.v2.dev.DeviceInfoConstants.ConnectType.CONNECT_TYPE_WIFI
            int r2 = r2.getCode()
            return r2
        L3c:
            if (r0 != 0) goto L8c
            int r0 = r2.getSubtype()
            java.lang.String r2 = r2.getSubtypeName()
            switch(r0) {
                case 1: goto L77;
                case 2: goto L77;
                case 3: goto L70;
                case 4: goto L77;
                case 5: goto L70;
                case 6: goto L70;
                case 7: goto L77;
                case 8: goto L70;
                case 9: goto L70;
                case 10: goto L70;
                case 11: goto L77;
                case 12: goto L70;
                case 13: goto L69;
                case 14: goto L70;
                case 15: goto L70;
                case 16: goto L77;
                case 17: goto L70;
                case 18: goto L69;
                case 19: goto L49;
                case 20: goto L62;
                default: goto L49;
            }
        L49:
            java.lang.String r0 = "TD-SCDMA"
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 != 0) goto L85
            java.lang.String r0 = "WCDMA"
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 != 0) goto L85
            java.lang.String r0 = "CDMA2000"
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 == 0) goto L7e
            goto L85
        L62:
            xyz.adscope.common.v2.dev.DeviceInfoConstants$ConnectType r2 = xyz.adscope.common.v2.dev.DeviceInfoConstants.ConnectType.CONNECT_TYPE_5G
            int r2 = r2.getCode()
            return r2
        L69:
            xyz.adscope.common.v2.dev.DeviceInfoConstants$ConnectType r2 = xyz.adscope.common.v2.dev.DeviceInfoConstants.ConnectType.CONNECT_TYPE_4G
            int r2 = r2.getCode()
            return r2
        L70:
            xyz.adscope.common.v2.dev.DeviceInfoConstants$ConnectType r2 = xyz.adscope.common.v2.dev.DeviceInfoConstants.ConnectType.CONNECT_TYPE_3G
            int r2 = r2.getCode()
            return r2
        L77:
            xyz.adscope.common.v2.dev.DeviceInfoConstants$ConnectType r2 = xyz.adscope.common.v2.dev.DeviceInfoConstants.ConnectType.CONNECT_TYPE_2G
            int r2 = r2.getCode()
            return r2
        L7e:
            xyz.adscope.common.v2.dev.DeviceInfoConstants$ConnectType r2 = xyz.adscope.common.v2.dev.DeviceInfoConstants.ConnectType.CONNECT_TYPE_UNKNOWN
            int r2 = r2.getCode()
            return r2
        L85:
            xyz.adscope.common.v2.dev.DeviceInfoConstants$ConnectType r2 = xyz.adscope.common.v2.dev.DeviceInfoConstants.ConnectType.CONNECT_TYPE_3G
            int r2 = r2.getCode()
            return r2
        L8c:
            xyz.adscope.common.v2.dev.DeviceInfoConstants$ConnectType r2 = xyz.adscope.common.v2.dev.DeviceInfoConstants.ConnectType.CONNECT_TYPE_UNKNOWN
            int r2 = r2.getCode()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xyz.adscope.common.v2.dev.info.NetworkUtil.getConnectType(android.content.Context):int");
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
