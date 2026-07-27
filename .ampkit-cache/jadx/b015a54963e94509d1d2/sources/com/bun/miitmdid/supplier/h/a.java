package com.bun.miitmdid.supplier.h;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f7982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Class<?> f7983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f7984c;
    private static Method d;
    private static Method e;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f7983b = cls;
            f7982a = cls.newInstance();
        } catch (Exception e2) {
            com.bun.miitmdid.utils.a.a("IdentifierManager", "reflect exception!", e2);
        }
        try {
            f7984c = f7983b.getMethod("getOAID", Context.class);
        } catch (Exception e3) {
            com.bun.miitmdid.utils.a.a("IdentifierManager", "reflect exception!", e3);
        }
        try {
            d = f7983b.getMethod("getVAID", Context.class);
        } catch (Exception e4) {
            com.bun.miitmdid.utils.a.a("IdentifierManager", "reflect exception!", e4);
        }
        try {
            e = f7983b.getMethod("getAAID", Context.class);
        } catch (Exception e5) {
            com.bun.miitmdid.utils.a.a("IdentifierManager", "reflect exception!", e5);
        }
    }

    public static native String a(Context context);

    private static native String a(Context context, Method method);

    public static native boolean a();

    public static native String b(Context context);

    public static native String c(Context context);
}
