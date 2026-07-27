package com.bytedance.msdk.core;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static volatile com.bytedance.msdk.up.xt.j<com.bytedance.msdk.up.j> cw;

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Context j;
    private static volatile com.bytedance.msdk.core.ws.cw xt;

    public static class j {

        @SuppressLint({"StaticFieldLeak"})
        private static volatile Application j;

        static {
            try {
                Object objXt = xt();
                j = (Application) objXt.getClass().getMethod("getApplication", new Class[0]).invoke(objXt, new Object[0]);
                com.bytedance.msdk.j.up.cw.r("MyApplication", "application get success");
            } catch (Throwable th) {
                com.bytedance.msdk.j.up.cw.xt("MyApplication", "application get failed", th);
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
                com.bytedance.msdk.j.up.cw.xt("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }

    public static Context getContext() {
        if (j == null) {
            j(null);
        }
        return j;
    }

    public static com.bytedance.msdk.up.xt.j<com.bytedance.msdk.up.j> j() {
        if (cw == null) {
            synchronized (xt.class) {
                if (cw == null) {
                    cw = new com.bytedance.msdk.up.xt.xt();
                }
            }
        }
        return cw;
    }

    public static com.bytedance.msdk.core.ws.cw xt() {
        if (xt == null) {
            synchronized (com.bytedance.msdk.core.ws.cw.class) {
                if (xt == null) {
                    xt = new com.bytedance.msdk.core.ws.cw();
                }
            }
        }
        return xt;
    }

    public static synchronized void j(Context context) {
        if (j == null) {
            synchronized (xt.class) {
                if (j.j() != null) {
                    try {
                        Application applicationJ = j.j();
                        j = applicationJ;
                        if (applicationJ != null) {
                            return;
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (context != null) {
                    j = context.getApplicationContext();
                }
            }
        }
    }
}
