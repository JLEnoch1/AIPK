package com.bytedance.j.xt;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ae {
    private static boolean cw = false;
    private static boolean j = false;
    private static boolean r = false;
    private static boolean xt = false;

    public static synchronized void j(@NonNull Context context, @NonNull up upVar, boolean z, boolean z2) {
        j(context, upVar, z, false, z2);
    }

    public static synchronized void j(@NonNull Context context, @NonNull up upVar, boolean z, boolean z2, boolean z3) {
        j(context, upVar, z, z, z2, z3);
    }

    public static synchronized void j(@NonNull final Context context, @NonNull up upVar, boolean z, boolean z2, boolean z3, final boolean z4) {
        if (j) {
            return;
        }
        if (context == null) {
            throw new IllegalArgumentException("context must be not null.");
        }
        if (upVar != null) {
            if (!(context instanceof Application)) {
                context = context.getApplicationContext();
            }
            if (com.bytedance.j.xt.tl.j.cw(context)) {
                return;
            }
            tl.j(context, upVar);
            com.bytedance.j.xt.up.j.up.j(context);
            if (z || z2) {
                com.bytedance.j.xt.r.j jVarJ = com.bytedance.j.xt.r.j.j();
                if (z) {
                    jVarJ.j(new com.bytedance.j.xt.r.cw(context));
                }
                xt = true;
            }
            r = z3;
            j = true;
            cw = z4;
            com.bytedance.j.xt.up.ae.xt().post(new Runnable() { // from class: com.bytedance.j.xt.ae.1
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.j.xt.xt.j.j().j(context);
                    com.bytedance.j.xt.ae.r.j(context);
                    if (z4) {
                        com.bytedance.j.xt.j.m.j(context).j();
                    }
                }
            });
            return;
        }
        throw new IllegalArgumentException("params must be not null.");
    }

    @Deprecated
    public static void j(String str) {
        if (tl.up().j()) {
            com.bytedance.j.xt.r.j.j(str);
        }
    }

    public static void j(m mVar) {
        tl.xt().j(mVar);
    }

    public static void j(Map<? extends String, ? extends String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        tl.xt().j(map);
    }

    public static void j(final com.bytedance.j.j.xt xtVar) {
        com.bytedance.j.xt.up.ae.xt().post(new Runnable() { // from class: com.bytedance.j.xt.ae.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.j.j.j.j(xtVar);
            }
        });
    }
}
