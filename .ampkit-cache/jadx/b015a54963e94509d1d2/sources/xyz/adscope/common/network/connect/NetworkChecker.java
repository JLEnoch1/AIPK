package xyz.adscope.common.network.connect;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkChecker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConnectivityManager f28095a;

    /* JADX INFO: renamed from: xyz.adscope.common.network.connect.NetworkChecker$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28096a;

        static {
            int[] iArr = new int[NetType.values().length];
            f28096a = iArr;
            try {
                iArr[NetType.Wifi.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28096a[NetType.Wired.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28096a[NetType.Mobile.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28096a[NetType.Mobile2G.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f28096a[NetType.Mobile3G.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f28096a[NetType.Mobile4G.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum NetType {
        Wifi,
        Wired,
        Mobile,
        Mobile2G,
        Mobile3G,
        Mobile4G
    }

    public NetworkChecker(Context context) {
        this.f28095a = (ConnectivityManager) context.getSystemService("connectivity");
    }

    private static boolean a(NetType netType, NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return false;
        }
        switch (AnonymousClass1.f28096a[netType.ordinal()]) {
            case 1:
                if (a(networkInfo) && networkInfo.getType() == 1) {
                }
                break;
            case 2:
                if (a(networkInfo) && networkInfo.getType() == 9) {
                }
                break;
            case 3:
                if (a(networkInfo) && networkInfo.getType() == 0) {
                }
                break;
            case 4:
                if (a(NetType.Mobile, networkInfo)) {
                    break;
                }
                break;
            case 5:
                if (a(NetType.Mobile, networkInfo)) {
                    break;
                }
                break;
            case 6:
                if (a(NetType.Mobile, networkInfo)) {
                    break;
                }
                break;
        }
        return false;
    }

    private static boolean b(NetType netType, NetworkInfo networkInfo) {
        switch (networkInfo.getType()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return netType == NetType.Mobile2G;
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
                return netType == NetType.Mobile3G;
            case 13:
            case 18:
                return netType == NetType.Mobile4G;
            default:
                String subtypeName = networkInfo.getSubtypeName();
                return (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) && netType == NetType.Mobile3G;
        }
    }

    public boolean isAvailable() {
        return isWifiConnected() || isWiredConnected() || isMobileConnected();
    }

    public final boolean isMobile2GConnected() {
        return isAvailable(NetType.Mobile2G);
    }

    public final boolean isMobile3GConnected() {
        return isAvailable(NetType.Mobile3G);
    }

    public final boolean isMobile4GConnected() {
        return isAvailable(NetType.Mobile4G);
    }

    public final boolean isMobileConnected() {
        return isAvailable(NetType.Mobile);
    }

    public final boolean isWifiConnected() {
        return isAvailable(NetType.Wifi);
    }

    public final boolean isWiredConnected() {
        return isAvailable(NetType.Wired);
    }

    public final boolean isAvailable(NetType netType) {
        return a(netType, this.f28095a.getActiveNetworkInfo());
    }

    private static boolean a(NetworkInfo networkInfo) {
        return networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnected();
    }
}
