package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.haoge.easyandroid.easy.EasyPermissions;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class de2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f20123a = false;

    class a extends xr2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AlertDialog f20124a;

        a(AlertDialog alertDialog) {
            this.f20124a = alertDialog;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(Activity activity, DialogInterface dialogInterface, int i) {
            c(activity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(Activity activity, AlertDialog alertDialog, DialogInterface dialogInterface, int i) {
            a(activity);
            alertDialog.dismiss();
        }

        @Override // defpackage.xr2
        public void d(String[] strArr, final Activity activity) {
            AlertDialog.Builder positiveButton = new AlertDialog.Builder(activity).setTitle("设备信息权限使用说明").setMessage("为了获取用户网络状态等信息，需要申请设备信息权限。请在设置中开启【允许访问设备信息】").setPositiveButton("去设置", new DialogInterface.OnClickListener() { // from class: zd2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f28668a.g(activity, dialogInterface, i);
                }
            });
            final AlertDialog alertDialog = this.f20124a;
            AlertDialog alertDialogCreate = positiveButton.setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: be2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f2080a.h(activity, alertDialog, dialogInterface, i);
                }
            }).create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
        }
    }

    public static String b(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) {
            return null;
        }
        if (activeNetworkInfo.getType() != 0) {
            if (activeNetworkInfo.getType() != 1) {
                if (activeNetworkInfo.getType() == 9) {
                    return c();
                }
                return null;
            }
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            if (wifiManager != null) {
                return f(wifiManager.getConnectionInfo().getIpAddress());
            }
            return null;
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return null;
        } catch (SocketException unused) {
            return null;
        }
    }

    private static String c() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return "0.0.0.0";
        } catch (SocketException unused) {
            return "0.0.0.0";
        }
    }

    public static Map<String, String> d(Context context) {
        NetworkInfo activeNetworkInfo;
        WifiManager wifiManager;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        HashMap map = new HashMap();
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isAvailable()) {
            map.put("type", "NONE");
            return map;
        }
        String strB = b(context);
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
        if (networkInfo != null) {
            NetworkInfo.State state = networkInfo.getState();
            if ((state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING) && (wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi")) != null) {
                WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                map.put("type", "WIFI");
                map.put("ip", strB);
                map.put(DispatchConstants.BSSID, connectionInfo.getBSSID());
                map.put("ssid", connectionInfo.getSSID());
                return map;
            }
            Activity activity = (Activity) context;
            if (ContextCompat.checkSelfPermission(activity, "android.permission.READ_PHONE_STATE") == 0) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    switch (telephonyManager.getNetworkType()) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            map.put("type", "2G");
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
                            map.put("type", "3G");
                            break;
                        case 13:
                            map.put("type", "4G");
                            break;
                        default:
                            map.put("type", "MOBILE");
                            break;
                    }
                    return map;
                }
            } else if (!f20123a) {
                f20123a = true;
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle("设备信息权限使用说明").setMessage("为了获取用户网络状态等信息，需要申请设备信息权限");
                final AlertDialog alertDialogCreate = builder.create();
                alertDialogCreate.getWindow().setGravity(48);
                alertDialogCreate.show();
                EasyPermissions.h("android.permission.READ_PHONE_STATE").g(new e31() { // from class: xd2
                    @Override // defpackage.e31
                    public final Object invoke(Object obj) {
                        return de2.h(alertDialogCreate, (Boolean) obj);
                    }
                }).f(new a(alertDialogCreate)).i(activity);
            }
        }
        map.put("type", "NONE");
        return map;
    }

    public static String e(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        return telephonyManager != null ? telephonyManager.getSimOperatorName() : "unknown";
    }

    private static String f(int i) {
        return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
    }

    public static boolean g(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getState() == NetworkInfo.State.CONNECTED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ k34 h(AlertDialog alertDialog, Boolean bool) {
        alertDialog.dismiss();
        return k34.f23233a;
    }
}
