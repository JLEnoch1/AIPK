package com.bytedance.j.xt.tl;

/* JADX INFO: loaded from: classes2.dex */
public final class av {
    public static Thread j(Runnable runnable, String str) {
        if (runnable == null) {
            return null;
        }
        com.bytedance.sdk.component.oq.r.cw cwVar = str == null ? new com.bytedance.sdk.component.oq.r.cw(runnable, "hreadExecutor") : new com.bytedance.sdk.component.oq.r.cw(runnable, str);
        cwVar.start();
        return cwVar;
    }

    public static Thread j(Runnable runnable) {
        return j(runnable, null);
    }
}
