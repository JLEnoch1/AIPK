package com.bytedance.j.xt;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class tl {
    private static String cw = "default";
    private static Context j = null;
    private static volatile int oq = 0;
    private static volatile String qv = null;
    private static boolean r = false;
    private static volatile ConcurrentHashMap<Integer, String> tl;

    @SuppressLint({"StaticFieldLeak"})
    private static com.bytedance.j.xt.up.j up;
    private static long xt;
    private static com.bytedance.j.xt.up.xt m = new com.bytedance.j.xt.up.xt();
    private static xt ae = new xt();
    private static com.bytedance.j.xt.up.tl g = null;

    public static String ae() {
        return cw;
    }

    public static com.bytedance.j.xt.up.tl cw() {
        if (g == null) {
            synchronized (tl.class) {
                g = new com.bytedance.j.xt.up.tl(j);
            }
        }
        return g;
    }

    public static ConcurrentHashMap<Integer, String> g() {
        return tl;
    }

    public static com.bytedance.j.xt.up.j j() {
        return up;
    }

    public static long m() {
        return xt;
    }

    public static int oq() {
        return oq;
    }

    public static String qv() {
        return qv;
    }

    public static Context r() {
        return j;
    }

    public static boolean tl() {
        return r;
    }

    public static com.bytedance.j.xt.up.xt up() {
        return m;
    }

    public static xt xt() {
        return ae;
    }

    static void j(Context context, up upVar) {
        xt = System.currentTimeMillis();
        j = context;
        up = new com.bytedance.j.xt.up.j(context, upVar);
    }
}
