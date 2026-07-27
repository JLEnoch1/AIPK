package com.netease.mobsec.grow;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.icinfo.fastjson.parser.JSONLexer;
import com.netease.mobsec.grow.e;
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
    */
    public static synchronized String a(Context context) {
        boolean z;
        String strA;
        Intent intent;
        o oVar;
        e c0527a;
        PackageInfo packageInfo;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return null;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(a(new char[]{'\'', 'w', 'A', 'r', 5, 'k', 223, 198, 159, 18, 196, 192, 248, 140, '!', '+', 131}, "͝ʯ\u0383˖ɥʅ"), 0);
        } catch (Exception unused) {
        }
        if (Build.VERSION.SDK_INT >= 28) {
            z = packageInfo != null && packageInfo.getLongVersionCode() >= 1;
        } else {
            if (packageInfo != null) {
            }
        }
        if (!z) {
            return null;
        }
        try {
            intent = new Intent();
            intent.setComponent(new ComponentName(a(new char[]{155, 160, 210, '\b', 'S', 191, 202, 193, '4', 176, 'z', '|', 141, 171, 'L', 145, 213}, "ʢʆ˶̛˷ͦ"), a(new char[]{'L', 190, '\f', 195, '\n', 213, 244, '_', 'r', 3, 179, 'n', 219, 133, '\f', 219, 156, '6', 7, 29, 19, 195, 138, 'O', 'm', 5, 184, JSONLexer.EOI, '+', 15, 250, '<', 19}, "̴ʹ˸͍ʭ˶")));
            intent.setAction(a(new char[]{247, 169, 188, 20, 137, '\"', 224, 153, 'e', '}', 129, '[', 'W', 'b', 188, 230, 248, 235, 'x', '{', 'b', 'm', 'H', 152, 160, 222, 'I', 'r', 21, 'D', 140, 253, 230, 224, 'R', 158, 'U', 229, '^', 130}, "˅͑ɿʼ˞͈"));
            oVar = new o();
        } catch (Exception unused2) {
        }
        if (context.bindService(intent, oVar, 1)) {
            try {
                IBinder iBinderA = oVar.a();
                int i = e.a.f14124a;
                if (iBinderA == null) {
                    c0527a = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.heytap.openid.IOpenID");
                    c0527a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof e)) ? new e.a.C0527a(iBinderA) : (e) iInterfaceQueryLocalInterface;
                }
                strA = a(c0527a, context);
                try {
                    context.unbindService(oVar);
                } catch (Exception unused3) {
                }
            } catch (Exception unused4) {
                context.unbindService(oVar);
                strA = null;
            } catch (Throwable th) {
                try {
                    context.unbindService(oVar);
                } catch (Exception unused5) {
                }
                throw th;
            }
        } else {
            strA = null;
        }
        return strA;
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
