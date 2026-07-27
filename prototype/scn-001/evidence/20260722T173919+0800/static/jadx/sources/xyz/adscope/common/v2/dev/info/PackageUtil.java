package xyz.adscope.common.v2.dev.info;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import xyz.adscope.common.v2.log.SDKLog;

/* JADX INFO: loaded from: classes6.dex */
public class PackageUtil {
    private static final String PACKAGE_HMS = "com.huawei.hwid";
    private static final String PACKAGE_HMS_STORE = "com.huawei.appmarket";
    private static final String TAG = "PackageUtil";

    public static class PackageInfoHolder {
        private static volatile PackageInfoHolder instance;
        private volatile PackageInfo info;

        private PackageInfoHolder() {
        }

        public static PackageInfoHolder getInstance() {
            if (instance == null) {
                synchronized (PackageInfoHolder.class) {
                    if (instance == null) {
                        instance = new PackageInfoHolder();
                    }
                }
            }
            return instance;
        }

        public PackageInfo getSelfPackageInfo(Context context) {
            if (this.info == null) {
                synchronized (PackageInfoHolder.class) {
                    if (this.info == null) {
                        try {
                            this.info = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                        } catch (PackageManager.NameNotFoundException unused) {
                            this.info = null;
                        }
                    }
                }
            }
            return this.info;
        }
    }

    private PackageUtil() {
    }

    public static long getAppInstallDate(Context context) {
        PackageInfo selfPackageInfo = PackageInfoHolder.getInstance().getSelfPackageInfo(context);
        if (selfPackageInfo != null) {
            return selfPackageInfo.firstInstallTime;
        }
        return 0L;
    }

    public static long getAppLastUpdateTime(Context context) {
        PackageInfo selfPackageInfo = PackageInfoHolder.getInstance().getSelfPackageInfo(context);
        if (selfPackageInfo != null) {
            return selfPackageInfo.lastUpdateTime;
        }
        return 0L;
    }

    public static String getAppName(Context context) {
        PackageManager packageManager;
        if (context != null && (packageManager = context.getPackageManager()) != null) {
            try {
                return packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0)).toString();
            } catch (PackageManager.NameNotFoundException e) {
                SDKLog.stack(e);
            }
        }
        return "";
    }

    public static String getAppVersionCode(Context context) {
        return getPackageVersionCode(context);
    }

    public static String getAppVersionName(Context context) {
        return getPackageVersionName(context);
    }

    public static String getHmsCoreVersionCode(Context context) {
        return getPackageVersionCode(context, "com.huawei.hwid");
    }

    public static String getHmsStoreVersionCode(Context context) {
        return getPackageVersionCode(context, "com.huawei.appmarket");
    }

    public static String getPackageVersionCode(Context context) {
        int i;
        PackageInfo selfPackageInfo = PackageInfoHolder.getInstance().getSelfPackageInfo(context);
        return (selfPackageInfo == null || (i = selfPackageInfo.versionCode) == 0) ? "" : String.valueOf(i);
    }

    public static String getPackageVersionName(Context context) {
        PackageInfo selfPackageInfo = PackageInfoHolder.getInstance().getSelfPackageInfo(context);
        return selfPackageInfo != null ? selfPackageInfo.versionName : "";
    }

    public static boolean isInstall(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getPackageInfo(str, 0) != null;
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static String getPackageVersionCode(Context context, String str) {
        int i;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return "";
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            return (packageInfo == null || (i = packageInfo.versionCode) == 0) ? "" : String.valueOf(i);
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }
}
