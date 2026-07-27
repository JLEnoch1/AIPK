package com.bytedance.embedapplog;

import android.content.Context;
import com.bytedance.embedapplog.tk;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
final class qv implements tk {
    private static Method cw;
    private static Object j;
    private static Class<?> xt;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            xt = cls;
            j = cls.newInstance();
            cw = xt.getMethod("getOAID", Context.class);
        } catch (Exception e) {
            uc.j("Api#static reflect exception! " + e.getMessage());
        }
    }

    qv() {
    }

    static boolean j() {
        return (xt == null || j == null || cw == null) ? false : true;
    }

    @Override // com.bytedance.embedapplog.tk
    public tk.j xt(Context context) {
        try {
            tk.j jVar = new tk.j();
            jVar.xt = j(context, cw);
            return jVar;
        } catch (Exception e) {
            uc.j(e);
            return null;
        }
    }

    @Override // com.bytedance.embedapplog.tk
    public boolean j(Context context) {
        return j();
    }

    private static String j(Context context, Method method) {
        Object obj = j;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
