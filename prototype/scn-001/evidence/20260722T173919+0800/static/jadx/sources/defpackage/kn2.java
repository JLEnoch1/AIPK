package defpackage;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class kn2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Method f23413a;

    public static final boolean a() {
        Context context = null;
        try {
            if (f23413a == null) {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]);
                f23413a = method;
                method.setAccessible(true);
            }
            context = (Context) f23413a.invoke(null, new Object[0]);
        } catch (Exception e) {
            Log.e("OpenIdHelper", "ActivityThread:currentApplication --> " + e.toString());
        }
        if (context == null) {
            return false;
        }
        return bu4.b().g(context, false);
    }

    public static String b(Context context) {
        bu4 bu4VarB = bu4.b();
        return bu4VarB.c(context.getApplicationContext(), bu4VarB.f2268b);
    }
}
