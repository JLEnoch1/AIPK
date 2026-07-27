package com.icinfo.hxcertcore.utils.statusBar;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class SystemBarTintManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f12965a;

    public static class SystemBarConfig {
    }

    static {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class);
            declaredMethod.setAccessible(true);
            f12965a = (String) declaredMethod.invoke(null, "qemu.hw.mainkeys");
        } catch (Throwable unused) {
            f12965a = null;
        }
    }
}
