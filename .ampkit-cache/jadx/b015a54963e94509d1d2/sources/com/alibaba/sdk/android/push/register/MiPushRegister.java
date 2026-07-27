package com.alibaba.sdk.android.push.register;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.alibaba.sdk.android.push.impl.XiaoMiMsgParseImpl;
import com.alibaba.sdk.android.push.utils.SysUtils;
import com.taobao.accs.utl.ALog;
import com.taobao.agoo.a.a.c;
import com.xiaomi.mipush.sdk.MiPushClient;

/* JADX INFO: loaded from: classes.dex */
public class MiPushRegister {
    private static final String REDMI = "Redmi";
    private static final String TAG = "MPS:MiPushRegistar";
    private static final String XIAOMI = "Xiaomi";
    private static Context mContext;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean checkDevice() {
        boolean z;
        PackageManager packageManager;
        String str;
        PackageInfo packageInfo;
        try {
            packageManager = mContext.getPackageManager();
            str = Build.BRAND;
        } catch (Throwable th) {
            ALog.e("MiPushRegistar", "checkDevice", th, new Object[0]);
        }
        if ((XIAOMI.equalsIgnoreCase(str.toLowerCase()) || REDMI.equalsIgnoreCase(str.toLowerCase())) && (packageInfo = packageManager.getPackageInfo("com.xiaomi.xmsf", 4)) != null) {
            z = packageInfo.versionCode >= 105;
        }
        ALog.d("MiPushRegistar", "checkDevice", "result", Boolean.valueOf(z));
        return z;
    }

    public static boolean register(Context context, String str, String str2, boolean z) {
        try {
            mContext = context;
        } catch (Throwable th) {
            ALog.e(TAG, c.JSON_CMD_REGISTER, th, new Object[0]);
        }
        if (!SysUtils.isMainProcess(context)) {
            ALog.e(TAG, "register not in main process, return", new Object[0]);
            return false;
        }
        if (checkDevice() || z) {
            ALog.i(TAG, "register begin", new Object[0]);
            ThirdPushManager.registerImpl(new XiaoMiMsgParseImpl());
            MiPushClient.registerPush(context, str, str2);
            return true;
        }
        return false;
    }

    public static void unregister(Context context) {
        try {
            MiPushClient.unregisterPush(context);
        } catch (Throwable th) {
            ALog.e(TAG, MiPushClient.COMMAND_UNREGISTER, th, new Object[0]);
        }
    }

    public static boolean register(Context context, String str, String str2) {
        return register(context, str, str2, false);
    }
}
