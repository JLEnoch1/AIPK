package com.alibaba.mtl.log.d;

import com.litepal_n.crud.LitePalSupport;
import com.umeng.analytics.pro.ei;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static char[] f3280a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            sb.append(f3280a[(bArr[i] & 240) >>> 4]);
            sb.append(f3280a[bArr[i] & ei.m]);
        }
        return sb.toString();
    }

    public static String b(byte[] bArr) {
        byte[] bArrM39a = m39a(bArr);
        return bArrM39a != null ? a(bArrM39a) : "0000000000000000";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static byte[] m39a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }
}
