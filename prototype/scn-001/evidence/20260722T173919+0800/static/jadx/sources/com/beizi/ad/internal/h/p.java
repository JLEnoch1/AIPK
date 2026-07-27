package com.beizi.ad.internal.h;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Method f6634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f6635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f6636c;

    static {
        try {
            for (Method method : Class.forName("android.os.SystemProperties").getMethods()) {
                String name = method.getName();
                if (name.equals("getLong")) {
                    f6634a = method;
                } else if (name.equals("set")) {
                    f6636c = method;
                } else if (name.equals("get")) {
                    f6635b = method;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static String a(String str, String str2) {
        try {
            return (String) f6635b.invoke(null, str, str2);
        } catch (Throwable th) {
            th.printStackTrace();
            return str2;
        }
    }
}
