package com.bytedance.sdk.openadsdk.core.r;

import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.oq;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static AtomicBoolean j;

    public static boolean ae() {
        return com.bytedance.sdk.openadsdk.core.cw.cw.j().g();
    }

    public static boolean cw() {
        boolean z = h.j;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean j() {
        /*
            r0 = 0
            java.util.concurrent.atomic.AtomicBoolean r1 = com.bytedance.sdk.openadsdk.core.r.j.j     // Catch: java.lang.Throwable -> L45
            if (r1 == 0) goto La
            boolean r0 = r1.get()     // Catch: java.lang.Throwable -> L45
            return r0
        La:
            android.content.Context r1 = com.bytedance.sdk.openadsdk.core.v.getContext()     // Catch: java.lang.Throwable -> L45
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L45
            java.io.File r1 = com.bytedance.sdk.openadsdk.api.plugin.xt.j(r1)     // Catch: java.lang.Throwable -> L45
            java.lang.String r1 = r1.getParent()     // Catch: java.lang.Throwable -> L45
            java.lang.String r3 = "/pangle_p/com.byted.pangle"
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L45
            r2.getAbsolutePath()     // Catch: java.lang.Throwable -> L45
            boolean r1 = r2.exists()     // Catch: java.lang.Throwable -> L45
            if (r1 == 0) goto L40
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L45
            java.lang.String r3 = "^version-(\\d+)$"
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L45
            r2.listFiles()     // Catch: java.lang.Throwable -> L45
            com.bytedance.sdk.openadsdk.core.r.j$1 r3 = new com.bytedance.sdk.openadsdk.core.r.j$1     // Catch: java.lang.Throwable -> L45
            r3.<init>()     // Catch: java.lang.Throwable -> L45
            java.io.File[] r1 = r2.listFiles(r3)     // Catch: java.lang.Throwable -> L45
            if (r1 == 0) goto L40
            int r1 = r1.length     // Catch: java.lang.Throwable -> L45
            if (r1 == 0) goto L40
            r1 = 1
            goto L41
        L40:
            r1 = 0
        L41:
            j(r1)     // Catch: java.lang.Throwable -> L45
            return r1
        L45:
            r1 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.r.j.j():boolean");
    }

    public static boolean m() {
        return up() && oq.i().la();
    }

    public static int r() {
        return h.j ? 1 : 0;
    }

    public static boolean tl() {
        return !oq.i().vl() && oq.i().ae();
    }

    public static boolean up() {
        return h.j;
    }

    public static boolean xt() {
        return up() && !com.bytedance.sdk.openadsdk.core.cw.cw.j().tl() && j();
    }

    public static void j(boolean z) {
        if (j == null) {
            j = new AtomicBoolean();
        }
        j.set(z);
        oq.i().av();
    }
}
