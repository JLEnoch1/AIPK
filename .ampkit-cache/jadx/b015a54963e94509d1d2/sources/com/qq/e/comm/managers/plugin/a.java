package com.qq.e.comm.managers.plugin;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Method f17707a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f17708b = false;

    private static void a(Throwable th) throws Throwable {
        if (f17708b) {
            return;
        }
        if (f17707a == null) {
            Method declaredMethod = Class.forName("com.tencent.bugly.crashreport.CrashReport").getDeclaredMethod("postCatchedException", Throwable.class);
            f17707a = declaredMethod;
            declaredMethod.setAccessible(true);
        }
        f17707a.invoke(null, th);
    }

    public static void a(Throwable th, String str) {
        try {
            a(new Exception("插件错误：" + str, th));
        } catch (Throwable unused) {
            f17708b = true;
        }
    }
}
