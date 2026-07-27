package com.mob.commons.b;

import android.content.Context;
import com.mob.commons.b.h;
import com.mob.tools.MobLog;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class q extends h {
    public q(Context context) {
        super(context);
    }

    private String a(Context context, Object obj, Method method) {
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    @Override // com.mob.commons.b.h
    protected h.b b() {
        Class<?> cls;
        Object objNewInstance;
        Method method = null;
        try {
            cls = Class.forName(com.mob.commons.a.l.a("034d7elegemNefZedekelejedemejedemejegHkh1emffedhmekeleeejed)g2ekffeg0kh"));
            try {
                objNewInstance = cls.newInstance();
            } catch (Throwable th) {
                th = th;
                MobLog.getInstance().d(th);
                objNewInstance = null;
            }
        } catch (Throwable th2) {
            th = th2;
            cls = null;
        }
        if (cls != null && objNewInstance != null) {
            try {
                method = cls.getMethod(com.mob.commons.a.l.a("007Gfk gj1higeffgm"), Context.class);
            } catch (Throwable th3) {
                MobLog.getInstance().d(th3);
            }
        }
        h.b bVar = new h.b();
        bVar.f13348a = a(this.f13342a, objNewInstance, method);
        return bVar;
    }
}
