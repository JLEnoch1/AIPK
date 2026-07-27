package defpackage;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class oh1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f24829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Class<?> f24830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f24831c;
    private static Method d;
    private static Method e;
    private static Method f;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f24830b = cls;
            f24829a = cls.newInstance();
            f24831c = f24830b.getMethod("getUDID", Context.class);
            d = f24830b.getMethod("getOAID", Context.class);
            e = f24830b.getMethod("getVAID", Context.class);
            f = f24830b.getMethod("getAAID", Context.class);
        } catch (Exception e2) {
            Log.e("IdentifierManager", "reflect exception!", e2);
        }
    }

    private static String a(Context context, Method method) {
        Object obj = f24829a;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception e2) {
            Log.e("IdentifierManager", "invoke exception!", e2);
            return null;
        }
    }

    public static boolean b() {
        return (f24830b == null || f24829a == null) ? false : true;
    }

    public static String c(Context context) {
        return a(context, d);
    }
}
