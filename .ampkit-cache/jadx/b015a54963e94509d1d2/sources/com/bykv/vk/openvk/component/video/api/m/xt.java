package com.bykv.vk.openvk.component.video.api.m;

import android.text.TextUtils;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.analytics.pro.ei;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static final MessageDigest j = j();
    private static final char[] xt = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private xt() {
    }

    private static MessageDigest j() {
        try {
            return MessageDigest.getInstance(FileAttachment.KEY_MD5);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static String j(String str) {
        byte[] bArrDigest;
        MessageDigest messageDigest = j;
        if (messageDigest == null || TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes(Charset.forName("UTF-8"));
        synchronized (xt.class) {
            bArrDigest = messageDigest.digest(bytes);
        }
        return j(bArrDigest);
    }

    public static String j(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            char[] cArr2 = xt;
            cArr[i] = cArr2[(b2 & 240) >> 4];
            i = i2 + 1;
            cArr[i2] = cArr2[b2 & ei.m];
        }
        return new String(cArr);
    }
}
