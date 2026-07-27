package com.bytedance.embedapplog.util;

import com.bytedance.embedapplog.uc;
import com.bytedance.sdk.openadsdk.l.m;

/* JADX INFO: loaded from: classes2.dex */
public class TTEncryptUtils {
    static {
        try {
            m.j("tobEmbedEncrypt");
        } catch (UnsatisfiedLinkError e) {
            uc.xt(e);
        }
    }

    public static byte[] a(byte[] bArr, int i) {
        try {
            return ttEncrypt(bArr, i);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static native byte[] ttEncrypt(byte[] bArr, int i);
}
