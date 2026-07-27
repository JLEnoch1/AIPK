package xyz.adscope.common.v2.dev.oaid.cn.oa.helpers;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import xyz.adscope.common.v2.log.SDKLog;

/* JADX INFO: loaded from: classes6.dex */
public class DevicesIDsHelper {
    private static final String TAG = "DevicesIDsHelper";
    private AppIdsUpdater _listener;

    public interface AppIdsUpdater {
        void OnIdsValid(String str);
    }

    public DevicesIDsHelper(AppIdsUpdater appIdsUpdater) {
        this._listener = appIdsUpdater;
    }

    private String getBrand() {
        return Build.BRAND.toUpperCase();
    }

    private void getIDFromNewThead(Context context) {
        if (context == null) {
            return;
        }
        try {
            if ("ASUS".equalsIgnoreCase(getManufacturer())) {
                new ASUSDeviceIDHelper(context).getID(this._listener);
            } else if (isHuawei()) {
                new HWDeviceIDHelper(context).getHWID(this._listener);
            } else if (isOppo()) {
                new OppoDeviceIDHelper(context).getID(this._listener);
            } else if ("ONEPLUS".equalsIgnoreCase(getManufacturer())) {
                new OnePlusDeviceIDHelper(context).getID(this._listener);
            } else if ("ZTE".equalsIgnoreCase(getManufacturer()) || "FERRMEOS".equalsIgnoreCase(getManufacturer()) || isFreeMeOS() || "SSUI".equalsIgnoreCase(getManufacturer()) || isSSUIOS()) {
                new ZTEDeviceIDHelper(context).getID(this._listener);
            } else if ("SAMSUNG".equalsIgnoreCase(getManufacturer())) {
                new SamsungDeviceIDHelper(context).getSumsungID(this._listener);
            }
        } catch (Throwable th) {
            SDKLog.e(TAG, "getIDFromNewThead exception");
            SDKLog.stack(th);
        }
    }

    private String getManufacturer() {
        return Build.MANUFACTURER.toUpperCase();
    }

    private String getProperty(String str) {
        if (str == null) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "unknown");
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean isHuawei() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("HUAWEI")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("HUAWEI") && !str.equalsIgnoreCase("HONOR")) {
                return false;
            }
        }
        return true;
    }

    public static boolean isOppo() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("OPPO")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("OPPO") && !str.equalsIgnoreCase("REALME") && TextUtils.isEmpty(sysProperty("ro.build.version.opporom", ""))) {
                return false;
            }
        }
        return true;
    }

    public static String sysProperty(String str, String str2) {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            SDKLog.e(TAG, "System property invoke error: " + e);
            SDKLog.stack(e);
            str3 = null;
        }
        return str3 == null ? "" : str3;
    }

    public void getOAID(Context context) {
        String oaid;
        AppIdsUpdater appIdsUpdater;
        try {
            SDKLog.d(TAG, "init oaid " + getManufacturer());
            if ("ASUS".equalsIgnoreCase(getManufacturer()) || isHuawei()) {
                getIDFromNewThead(context);
            } else if ("LENOVO".equalsIgnoreCase(getManufacturer()) || "MOTOLORA".equalsIgnoreCase(getManufacturer())) {
                new LenovoDeviceIDHelper(context).getIdRun(this._listener);
            } else {
                if (!"MEIZU".equalsIgnoreCase(getManufacturer())) {
                    if ("NUBIA".equalsIgnoreCase(getManufacturer())) {
                        oaid = new NubiaDeviceIDHelper(context).getNubiaID();
                    } else if (isOppo() || "SAMSUNG".equalsIgnoreCase(getManufacturer())) {
                        getIDFromNewThead(context);
                    } else if ("VIVO".equalsIgnoreCase(getManufacturer())) {
                        oaid = new VivoDeviceIDHelper(context).getOaid();
                    } else if ("XIAOMI".equalsIgnoreCase(getManufacturer()) || "BLACKSHARK".equalsIgnoreCase(getManufacturer())) {
                        oaid = new XiaomiDeviceIDHelper(context).getOAID();
                    } else if ("ONEPLUS".equalsIgnoreCase(getManufacturer()) || "ZTE".equalsIgnoreCase(getManufacturer()) || "FERRMEOS".equalsIgnoreCase(getManufacturer()) || isFreeMeOS() || "SSUI".equalsIgnoreCase(getManufacturer()) || isSSUIOS()) {
                        getIDFromNewThead(context);
                    }
                    appIdsUpdater = this._listener;
                    if (appIdsUpdater != null || oaid == null) {
                    }
                    appIdsUpdater.OnIdsValid(oaid);
                    return;
                }
                new MeizuDeviceIDHelper(context).getMeizuID(this._listener);
            }
            oaid = null;
            appIdsUpdater = this._listener;
            if (appIdsUpdater != null) {
            }
        } catch (Throwable th) {
            SDKLog.stack(th);
        }
    }

    public boolean isFreeMeOS() {
        String property = getProperty("ro.build.freeme.label");
        return !TextUtils.isEmpty(property) && property.equalsIgnoreCase("FREEMEOS");
    }

    public boolean isSSUIOS() {
        String property = getProperty("ro.ssui.product");
        return (TextUtils.isEmpty(property) || property.equalsIgnoreCase("unknown")) ? false : true;
    }
}
