package com.bytedance.sdk.openadsdk.core.dislike.j;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static r cw = null;
    private static volatile boolean j = false;
    private static cw xt;

    public static void j(cw cwVar, r rVar) {
        if (j) {
            return;
        }
        j = true;
        xt = cwVar;
        cw = rVar;
    }

    public static r xt() {
        return cw;
    }

    public static cw j() {
        return xt;
    }
}
