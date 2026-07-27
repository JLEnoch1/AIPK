package com.icinfo.hxcertcore.utils;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f12958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f12959b;

    public static boolean a(Context context, String str) {
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                if (((Integer) Class.forName("android.content.Context").getMethod("checkSelfPermission", String.class).invoke(context, str)).intValue() != 0) {
                    return false;
                }
            } catch (Throwable unused) {
                return false;
            }
        } else if (context.getPackageManager().checkPermission(str, context.getPackageName()) != 0) {
            return false;
        }
        return true;
    }
}
