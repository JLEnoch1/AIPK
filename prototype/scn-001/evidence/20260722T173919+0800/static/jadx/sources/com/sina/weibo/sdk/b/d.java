package com.sina.weibo.sdk.b;

import com.litepal_n.crud.LitePalSupport;
import com.umeng.analytics.pro.ei;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final char[] aj = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr = new char[32];
            int i = 0;
            for (int i2 = 0; i2 < 16; i2++) {
                byte b2 = bArrDigest[i2];
                int i3 = i + 1;
                char[] cArr2 = aj;
                cArr[i] = cArr2[(b2 >>> 4) & 15];
                i = i3 + 1;
                cArr[i3] = cArr2[b2 & ei.m];
            }
            return new String(cArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String f(String str) {
        try {
            return a(str.getBytes());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
