package com.bytedance.sdk.openadsdk;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.api.m;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class TTAppContextHolder {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Context j;

    private static class j {

        @SuppressLint({"StaticFieldLeak"})
        private static volatile Application j;

        static {
            try {
                Object objXt = xt();
                j = (Application) objXt.getClass().getMethod("getApplication", new Class[0]).invoke(objXt, new Object[0]);
                m.r("MyApplication", "application get success");
            } catch (Throwable th) {
                m.up("MyApplication", "application get failed", th);
            }
        }

        public static Application j() {
            return j;
        }

        private static Object xt() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
                method.setAccessible(true);
                return method.invoke(null, new Object[0]);
            } catch (Throwable th) {
                m.up("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }

    public static Context getContext() {
        if (j == null) {
            setContext(null);
        }
        return j;
    }

    public static synchronized void setContext(Context context) {
        if (j == null) {
            if (context != null) {
                j = context.getApplicationContext();
            } else if (j.j() != null) {
                try {
                    Application applicationJ = j.j();
                    j = applicationJ;
                    if (applicationJ != null) {
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }
}
