package com.netease.mobsec.grow;

import android.content.Context;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f14149a = a(new char[]{6, '`', 'x', 157}, "Ͷʿ˩̣͙ͨ");

    /* JADX WARN: Code restructure failed: missing block: B:18:0x009a, code lost:
    
        if (r0.versionCode >= 1) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.String a(android.content.Context r29) {
        /*
            Method dump skipped, instruction units count: 707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.mobsec.grow.p.a(android.content.Context):java.lang.String");
    }

    public static String a(e eVar, Context context) {
        String strA;
        if (eVar == null) {
            return null;
        }
        try {
            String packageName = context.getPackageName();
            strA = eVar.a(packageName, a(context, packageName), a(new char[]{130, 'B', 221, 134}, "͖ɲ̝͝ʊ̛"));
        } catch (Exception unused) {
            strA = null;
        }
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return strA;
    }

    public static String a(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 59) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static String a(Context context, String str) {
        Signature[] signatureArr;
        try {
            signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Exception unused) {
            signatureArr = null;
        }
        if (signatureArr == null || signatureArr.length <= 0) {
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance(f14149a).digest(signatureArr[0].toByteArray());
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
            }
            return sb.toString();
        } catch (Exception unused2) {
            return null;
        }
    }
}
