package com.bytedance.adsdk.lottie;

import android.content.Context;
import android.os.Trace;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class up {
    private static int ae = 0;
    private static boolean cw = true;
    private static com.bytedance.adsdk.lottie.cw.m g = null;
    public static boolean j = false;
    private static long[] m = null;
    private static com.bytedance.adsdk.lottie.cw.up oq = null;
    private static volatile com.bytedance.adsdk.lottie.cw.tl qv = null;
    private static boolean r = true;
    private static int tl = 0;
    private static String[] up = null;
    private static volatile com.bytedance.adsdk.lottie.cw.ae vl = null;
    private static boolean xt = false;

    public static void j(String str) {
        if (xt) {
            int i = ae;
            if (i == 20) {
                tl++;
                return;
            }
            up[i] = str;
            m[i] = System.nanoTime();
            Trace.beginSection(str);
            ae++;
        }
    }

    public static float xt(String str) {
        int i = tl;
        if (i > 0) {
            tl = i - 1;
            return 0.0f;
        }
        if (!xt) {
            return 0.0f;
        }
        int i2 = ae - 1;
        ae = i2;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(up[i2])) {
            Trace.endSection();
            return (System.nanoTime() - m[ae]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + up[ae] + ".");
    }

    public static com.bytedance.adsdk.lottie.cw.tl j(Context context) {
        com.bytedance.adsdk.lottie.cw.tl tlVar = qv;
        if (tlVar == null) {
            synchronized (com.bytedance.adsdk.lottie.cw.tl.class) {
                tlVar = qv;
                if (tlVar == null) {
                    com.bytedance.adsdk.lottie.cw.ae aeVarXt = xt(context);
                    com.bytedance.adsdk.lottie.cw.m xtVar = g;
                    if (xtVar == null) {
                        xtVar = new com.bytedance.adsdk.lottie.cw.xt();
                    }
                    tlVar = new com.bytedance.adsdk.lottie.cw.tl(aeVarXt, xtVar);
                    qv = tlVar;
                }
            }
        }
        return tlVar;
    }

    public static com.bytedance.adsdk.lottie.cw.ae xt(Context context) {
        if (!cw) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        com.bytedance.adsdk.lottie.cw.ae aeVar = vl;
        if (aeVar == null) {
            synchronized (com.bytedance.adsdk.lottie.cw.ae.class) {
                aeVar = vl;
                if (aeVar == null) {
                    com.bytedance.adsdk.lottie.cw.up upVar = oq;
                    if (upVar == null) {
                        upVar = new com.bytedance.adsdk.lottie.cw.up() { // from class: com.bytedance.adsdk.lottie.up.1
                            @Override // com.bytedance.adsdk.lottie.cw.up
                            public File j() {
                                return new File(com.bytedance.sdk.openadsdk.api.plugin.xt.xt(applicationContext), "lottie_network_cache");
                            }
                        };
                    }
                    aeVar = new com.bytedance.adsdk.lottie.cw.ae(upVar);
                    vl = aeVar;
                }
            }
        }
        return aeVar;
    }

    public static boolean j() {
        return r;
    }
}
