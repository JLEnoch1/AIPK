package com.bytedance.msdk.tl;

import com.bytedance.sdk.openadsdk.ats.AutoService;

/* JADX INFO: loaded from: classes2.dex */
public class az {
    private static boolean j = true;

    static {
        try {
            com.bytedance.sdk.openadsdk.l.m.j("tobEmbedEncrypt");
        } catch (UnsatisfiedLinkError unused) {
            j = false;
        }
    }

    public static byte[] j(byte[] bArr, int i) {
        com.bytedance.sdk.component.r.xt xtVar = (com.bytedance.sdk.component.r.xt) AutoService.j(com.bytedance.sdk.component.r.xt.class);
        return xtVar != null ? xtVar.j(bArr, i) : new byte[0];
    }

    public static boolean j() {
        com.bytedance.msdk.j.up.cw.xt("TMe", "applogSOLoadSuccess = " + j);
        return j;
    }
}
