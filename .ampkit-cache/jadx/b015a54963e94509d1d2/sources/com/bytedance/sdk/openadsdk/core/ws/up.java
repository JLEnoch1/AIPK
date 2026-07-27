package com.bytedance.sdk.openadsdk.core.ws;

/* JADX INFO: loaded from: classes3.dex */
public class up extends xt {
    private static volatile up j;

    private up() {
    }

    public static xt j() {
        if (j == null) {
            synchronized (xt.class) {
                if (j == null) {
                    j = new up();
                }
            }
        }
        return j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ws.xt
    protected long cw() {
        return com.bytedance.sdk.openadsdk.core.cw.up.j().xt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ws.xt
    protected int xt() {
        return com.bytedance.sdk.openadsdk.core.cw.up.j().cw();
    }
}
