package com.netease.mobsec.grow;

import android.text.TextUtils;
import android.util.Base64;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f14114a = {48, -127, -97, 48, ei.k, 6, 9, 42, -122, 72, -122, -9, ei.k, 1, 1, 1, 5, 0, 3, -127, -115, 0, 48, -127, -119, 2, -127, -127, 0, -48, 22, -2, -53, 122, -121, 8, -104, -78, 91, -120, 99, 82, -67, -58, ei.k, 19, 123, 74, -87, -28, 125, -97, -4, -94, 104, 31, -93, -31, -120, -115, 115, -49, -22, 29, 127, -115, -14, 27, -8, -4, 1, 114, -7, -32, -35, 113, -71, 68, 41, 103, -127, -103, -124, 64, ei.k, 124, -8, 51, -13, -123, -20, -53, -53, -54, -33, -32, 99, 98, 124, -66, 73, -54, 40, -64, 19, -44, -75, -52, 112, -125, 68, 105, 56, -40, Framer.ENTER_FRAME_PREFIX, 51, 70, 4, -110, -75, -96, 81, -36, -3, -48, 109, Framer.STDERR_FRAME_PREFIX, -86, -96, -15, -61, -96, 61, -35, 11, -107, 12, 60, -125, -28, -32, 16, -20, -27, 73, -17, 75, 112, 7, 3, 77, 119, -43, -47, -77, 108, -111, 2, 3, 1, 0, 1};

    public static String a(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 226) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 30) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static boolean a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(a(new char[]{'X', 189, '\f'}, "ɯ̛͖͊ʟ͇")).generatePublic(new X509EncodedKeySpec(f14114a));
                Signature signature = Signature.getInstance(a(new char[]{'x', 145, 'm', 174, 18, 'B', 14, 206, 192, 235}, "ɳʢ̳ʘʓ˸"));
                signature.initVerify(publicKeyGeneratePublic);
                signature.update(str.getBytes());
                return signature.verify(Base64.decode(str2.getBytes(), 0));
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
