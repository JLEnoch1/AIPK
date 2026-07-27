package com.alibaba.sdk.android.push.common.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import com.alibaba.sdk.android.ams.common.logger.AmsLogger;
import com.cntrust.securecore.bean.Algorithm;

/* JADX INFO: loaded from: classes.dex */
public class AppInfoUtil {
    private static final String TAG = "MPS:AppInfoUtil";
    private static final AmsLogger LOGGER = AmsLogger.getLogger(TAG);

    public static String getAppVersionName(Context context) {
        if (context == null) {
            LOGGER.e("Get app version name failed: context null");
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            LOGGER.e("version name not found!", e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isComponentExists(Context context, String str, String str2) {
        byte b2;
        if (context == null) {
            LOGGER.e("Get component info failed: context null");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        ComponentName componentName = new ComponentName(context.getPackageName(), str);
        try {
            int iHashCode = str2.hashCode();
            if (iHashCode != -1655966961) {
                if (iHashCode != -808719889) {
                    b2 = (iHashCode == 1984153269 && str2.equals("service")) ? (byte) 0 : (byte) -1;
                } else if (str2.equals("receiver")) {
                    b2 = 2;
                }
            } else if (str2.equals("activity")) {
                b2 = 1;
            }
            if (b2 == 0) {
                packageManager.getServiceInfo(componentName, Algorithm.SGD_SM2_1_ID);
            } else if (b2 == 1) {
                packageManager.getActivityInfo(componentName, Algorithm.SGD_SM2_1_ID);
            } else {
                if (b2 != 2) {
                    return false;
                }
                packageManager.getReceiverInfo(componentName, Algorithm.SGD_SM2_1_ID);
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            LOGGER.e("component:" + str + " not found!");
            return false;
        }
    }
}
