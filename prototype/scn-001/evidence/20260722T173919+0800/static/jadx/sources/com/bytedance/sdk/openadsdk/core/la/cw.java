package com.bytedance.sdk.openadsdk.core.la;

import com.litepal_n.crud.LitePalSupport;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    public static String j(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
            messageDigest.update(bArr);
            return qv.j(messageDigest.digest());
        } catch (Exception unused) {
            return "";
        }
    }
}
