package com.alibaba.sdk.android.push.register;

import android.content.Context;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean checkDevice() {
        /*
            java.lang.String r0 = "checkDevice"
            java.lang.String r1 = "MiPushRegistar"
            r2 = 1
            r3 = 0
            android.content.Context r4 = com.alibaba.sdk.android.push.register.MiPushRegister.mContext     // Catch: java.lang.Throwable -> L37
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: java.lang.Throwable -> L37
            java.lang.String r5 = "Xiaomi"
            java.lang.String r6 = android.os.Build.BRAND     // Catch: java.lang.Throwable -> L37
            java.lang.String r7 = r6.toLowerCase()     // Catch: java.lang.Throwable -> L37
            boolean r5 = r5.equalsIgnoreCase(r7)     // Catch: java.lang.Throwable -> L37
            if (r5 != 0) goto L26
            java.lang.String r5 = "Redmi"
            java.lang.String r6 = r6.toLowerCase()     // Catch: java.lang.Throwable -> L37
            boolean r5 = r5.equalsIgnoreCase(r6)     // Catch: java.lang.Throwable -> L37
            if (r5 == 0) goto L3d
        L26:
            java.lang.String r5 = "com.xiaomi.xmsf"
            r6 = 4
            android.content.pm.PackageInfo r4 = r4.getPackageInfo(r5, r6)     // Catch: java.lang.Throwable -> L37
            if (r4 == 0) goto L3d
            int r4 = r4.versionCode     // Catch: java.lang.Throwable -> L37
            r5 = 105(0x69, float:1.47E-43)
            if (r4 < r5) goto L3d
            r4 = 1
            goto L3e
        L37:
            r4 = move-exception
            java.lang.Object[] r5 = new java.lang.Object[r3]
            com.taobao.accs.utl.ALog.e(r1, r0, r4, r5)
        L3d:
            r4 = 0
        L3e:
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "result"
            r5[r3] = r6
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r4)
            r5[r2] = r3
            com.taobao.accs.utl.ALog.d(r1, r0, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.sdk.android.push.register.MiPushRegister.checkDevice():boolean");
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
