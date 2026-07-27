package xyz.adscope.common.v2.dev.info;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.provider.Settings;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class SettingCheckCompilation {
    private static final String HUAWEI = "HUAWEI";
    private static final String HYPER = "XIAOMI";
    private static final String MAGIC = "HONOR";
    private static final String OPPO = "OPPO";
    private static final String VIVO = "VIVO";

    private static int checkHuaweiIntentPrompt(Context context) {
        if (Settings.Global.getInt(context.getContentResolver(), "adb_enabled", -1) == 1) {
            return 0;
        }
        Method declaredMethod = Class.forName("com.huawei.android.os.SystemPropertiesEx").getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
        declaredMethod.setAccessible(true);
        return ((Boolean) declaredMethod.invoke(null, "hw_sc.appswitch_interceptor", Boolean.FALSE)).booleanValue() ? 1 : 0;
    }

    private static int checkHyperIntentPrompt(Context context) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        Class cls = Integer.TYPE;
        Method declaredMethod = AppOpsManager.class.getDeclaredMethod("checkOpNoThrow", cls, cls, String.class);
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
        if (applicationInfo != null) {
            return Integer.valueOf(declaredMethod.invoke(appOpsManager, 10049, Integer.valueOf(applicationInfo.uid), context.getPackageName()).toString()).intValue();
        }
        return -1;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int checkIntentPrompt(android.content.Context r7) {
        /*
            r0 = -1
            java.lang.String r1 = android.os.Build.BRAND     // Catch: java.lang.Throwable -> L6a
            java.lang.String r1 = r1.toUpperCase()     // Catch: java.lang.Throwable -> L6a
            int r2 = r1.hashCode()     // Catch: java.lang.Throwable -> L6a
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            switch(r2) {
                case -1706170181: goto L3b;
                case 2432928: goto L31;
                case 2634924: goto L27;
                case 68924490: goto L1d;
                case 2141820391: goto L13;
                default: goto L12;
            }     // Catch: java.lang.Throwable -> L6a
        L12:
            goto L45
        L13:
            java.lang.String r2 = "HUAWEI"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L6a
            if (r1 == 0) goto L45
            r1 = 3
            goto L46
        L1d:
            java.lang.String r2 = "HONOR"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L6a
            if (r1 == 0) goto L45
            r1 = 4
            goto L46
        L27:
            java.lang.String r2 = "VIVO"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L6a
            if (r1 == 0) goto L45
            r1 = 2
            goto L46
        L31:
            java.lang.String r2 = "OPPO"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L6a
            if (r1 == 0) goto L45
            r1 = 0
            goto L46
        L3b:
            java.lang.String r2 = "XIAOMI"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L6a
            if (r1 == 0) goto L45
            r1 = 1
            goto L46
        L45:
            r1 = -1
        L46:
            if (r1 == 0) goto L65
            if (r1 == r6) goto L60
            if (r1 == r5) goto L5b
            if (r1 == r4) goto L56
            if (r1 == r3) goto L51
            return r0
        L51:
            int r7 = checkMagicIntentPrompt(r7)     // Catch: java.lang.Throwable -> L6a
            return r7
        L56:
            int r7 = checkHuaweiIntentPrompt(r7)     // Catch: java.lang.Throwable -> L6a
            return r7
        L5b:
            int r7 = checkVivoIntentPrompt(r7)     // Catch: java.lang.Throwable -> L6a
            return r7
        L60:
            int r7 = checkHyperIntentPrompt(r7)     // Catch: java.lang.Throwable -> L6a
            return r7
        L65:
            int r7 = checkOppoIntentPrompt(r7)     // Catch: java.lang.Throwable -> L6a
            return r7
        L6a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: xyz.adscope.common.v2.dev.info.SettingCheckCompilation.checkIntentPrompt(android.content.Context):int");
    }

    private static int checkMagicIntentPrompt(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "application_auto_jump_switch", -1);
    }

    private static int checkOppoIntentPrompt(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "app_start_confirm_rus_enable", -1);
    }

    private static int checkVivoIntentPrompt(Context context) {
        Intent intent = new Intent("com.vivo.appfilter.ACTION_APP_JUMP_PROMPT");
        intent.setPackage("com.vivo.appfilter");
        return !context.getPackageManager().queryIntentActivities(intent, 0).isEmpty() ? 1 : 0;
    }
}
