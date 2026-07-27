package xyz.adscope.common.v2.encrypt.impl;

import com.litepal_n.crud.LitePalSupport;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes6.dex */
public class MD5Util {
    public static String md5(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance(LitePalSupport.MD5).digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b2 : bArrDigest) {
                int i = b2 & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
