package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.util.SparseArray;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class v {
    private static final AtomicBoolean cw = new AtomicBoolean(false);
    private static volatile s<com.bytedance.sdk.openadsdk.core.jy.j> j;
    private static volatile Context r;
    private static volatile com.bytedance.sdk.openadsdk.core.p.oq xt;

    private static class j {

        @SuppressLint({"StaticFieldLeak"})
        private static volatile Application j;

        static {
            try {
                Object objXt = xt();
                j = (Application) objXt.getClass().getMethod("getApplication", new Class[0]).invoke(objXt, new Object[0]);
                com.bytedance.sdk.component.utils.vl.xt("MyApplication", "application get success");
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.xt("MyApplication", "application get failed", th);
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
                com.bytedance.sdk.component.utils.vl.xt("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }

    public static Context getContext() {
        if (r == null) {
            r = j.j();
        }
        return r;
    }

    public static synchronized void j(Context context) {
        if (r == null && context != null) {
            r = context.getApplicationContext();
        }
    }

    public static com.bytedance.sdk.openadsdk.core.p.oq xt() {
        if (xt == null) {
            synchronized (com.bytedance.sdk.openadsdk.core.p.oq.class) {
                if (xt == null) {
                    xt = new com.bytedance.sdk.openadsdk.core.p.oq();
                }
            }
        }
        return xt;
    }

    public static s<com.bytedance.sdk.openadsdk.core.jy.j> j() {
        if (j == null) {
            synchronized (v.class) {
                if (j == null) {
                    j = new a(getContext());
                }
            }
        }
        return j;
    }

    public static Function<SparseArray<Object>, Object> j(int i) {
        return wq.j().j(i);
    }
}
