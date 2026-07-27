package com.bytedance.sdk.openadsdk.core.ws;

/* JADX INFO: loaded from: classes3.dex */
public class j extends xt {
    private static volatile j j;

    private j() {
    }

    public static xt j() {
        if (j == null) {
            synchronized (xt.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ws.xt
    protected synchronized long cw() {
        return com.bytedance.sdk.openadsdk.core.cw.up.j().xt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ws.xt
    protected synchronized int xt() {
        int iCw = com.bytedance.sdk.openadsdk.core.cw.up.j().cw();
        if (com.bytedance.sdk.openadsdk.core.cw.up.j().r() <= 0.0f) {
            return iCw;
        }
        return (int) Math.ceil(r1 * iCw);
    }
}
