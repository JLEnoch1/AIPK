package com.netease.mobsec.grow;

import android.app.KeyguardManager;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.icinfo.fastjson.parser.JSONLexer;
import com.netease.mobsec.grow.a;
import com.netease.mobsec.grow.c;
import com.netease.mobsec.grow.d;
import com.netease.mobsec.grow.d0;
import com.netease.mobsec.grow.f0;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    public static j a(Context context, long j) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException(l(new char[]{'A', 179, 1, '}', 220, 1, 19, 143, 224, 190, 133, 'k', 192, 210, 'f', '_', 139, 250, '5', 234, 'H', 191, 'T', 160, 219, 'a', 128, 190, '\\', 'H', 'k', 'a', 160, 196, 221, 242, 170, ')', 'A', 252, 203, 1, 'u', 161, ' ', 'd', '4', 0, 19, 25, 214, 188, 165, 0, '*', 171, 224, 'f', '+', '`', ',', 18, 193, 222}, "ʻ˟ʅɸ̦ʏ"));
        }
        try {
            if ((context.getPackageManager().getPackageInfo(l(new char[]{11, '\"', '(', 216, 130, 'F', 27, 184, 'h', '[', 227, '.', '[', 'Y', 'x', ' ', 133, 'V', 133}, "̸ɛ͉ʇɶʻ"), 0).applicationInfo.flags & 1) == 0) {
                throw new IllegalStateException(l(new char[]{'`', 25, 175, '|', 205, 'S', 237, '.', 247, 197, JSONLexer.EOI, 192, 175, 169, '/', '^', 253, 25, 148, 138, 'a', 196, '%', 192, 218, 248, 248, 'e', '\r', 179, 171, 'K', 'v', 190, 210, 'X', 'k', '2'}, "ʢ˄˟͠ʭˈ"));
            }
            i iVar = new i(j);
            Intent intent = new Intent(l(new char[]{'j', 'e', 19, '%', 130, 222, 218, '^', 210, 132, 'e', 30, 250, '>', '\f', '?', 194, 191, 3, 30, 19, 191, 21, 223, 203, 165, 'Z', 252, 227, '_', 250, '<', 149, '$', 'B', 159, '|', '}', 205, '|', 'e', 4, '+', '_', 243, 29, 249, '9', 239, '\b', '9'}, "̵ɱ˶͢Ͱɵ"));
            intent.setPackage(l(new char[]{24, '>', 171, 159, 't', 31, 143, '=', 203, 7, '{', 223, 'W', 'e', '{', 183, 't', '~', '7', '=', '[', '7'}, "ˀͺ̽̾ˡɳ"));
            try {
                if (!context.bindService(intent, iVar, 1)) {
                    throw new IOException(l(new char[]{181, 226, 20, 127, 166, 242, 160, '<', 157, 196, '?', 161, '\b', 226, 197, '\\', 199, 248, 14, 218, '\f', '$', 215, 202, 24, 226, 'U', '?', 'g'}, "ˇ͕ʬ͔ͨ˟"));
                }
                try {
                    k kVar = new k(iVar.a());
                    return new j(kVar.f(), kVar.a(true));
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                context.unbindService(iVar);
            }
        } catch (Exception e2) {
            throw e2;
        }
    }

    public static String a(Context context) {
        return a(context, m.a(new char[]{'k', 142, 138, 19, 162, 255, 27, 143, 137, 195, ':', 159, 217, '.', 153}, "˨ʻ˹̥̇̽")) ? m.a(new char[]{'s', 148, 18, 164, 175, 'F', '3', 141, 240, '2', 254, 151, 209, '4', 17}, "ʨʋʽʛ͆ɦ") : a(context, m.a(new char[]{'~', 197, 245, 31, 208, 'B', 164, 186, 222, 151, '\n', 219, '\r', 'D'}, "͍͗̑ͧʾ̇")) ? m.a(new char[]{129, 16, 'A', 'B', 224, 214, 193, 17, 'B', 148, 251, 'I', 'B', 'q'}, "̿ʯ̷ʜ̿˲") : a(context, m.a(new char[]{']', 208, 27, 'D', 20, 'H', 5, 207, 249, 146, 198, 153, 175, 239, 201, '4', 149, 185}, "͘ʹͤʌʈɶ")) ? m.a(new char[]{198, 245, 149, 158, 243, 231, '|', 234, '~', 22, '+', 'w', 'F', 21, 'F', 158, '2', 'V'}, "̅ʐ͐ͻʧͥ") : m.a(new char[]{177, 150, ']', '`', 167, 246, 241, 135, 'f', 'X', '7', 168, 19, '&', '>'}, "ʾͺ̖ɭ̅˽");
    }

    public static String a(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 225) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 31) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static void a(Closeable... closeableArr) {
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    public static boolean a(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr, 0, 1024);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            a(inputStream);
        } catch (IOException unused) {
            a(inputStream);
            byteArrayOutputStream = null;
        } catch (Throwable th) {
            a(inputStream);
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static String b(Context context) {
        String str;
        try {
            String string = Settings.Global.getString(context.getContentResolver(), p(new char[]{240, 'i', 25, 134}, "͑\u0380̖ʎ˒˅"));
            if (!TextUtils.isEmpty(string) && string.length() == 32) {
                return string;
            }
            Object systemService = context.getSystemService(p(new char[]{242, 's', 224, 152, 'a', 250, 's', 205, 160, 'w', 150, 163, 145, 211}, "̤́ˈ̖˾ɢ"));
            if (systemService != null && (str = (String) systemService.getClass().getDeclaredMethod(p(new char[]{'j', 169, 234, 218, 144, 183, 'z'}, "ʎʆʙ\u0382͚ʝ"), new Class[0]).invoke(systemService, new Object[0])) != null) {
                if (str.length() == 32) {
                    return str;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String b(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 97) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 159) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static String c(Context context) {
        String strD = d(new char[]{'m', 239, ':', 182, 148, 166, 212, '5', ':', 'W', 173, ']', '|', 239, 'd', '%', 180, '=', 234, '-', 140, 198, 140, 6, 213, 'N', 'z', 't', 21, 204, 'U', 237, 156, 22}, "ɜ̅ː˅̜˅");
        String strD2 = d(new char[]{241}, "͠ʓͽɲɻ̢");
        try {
            Class<?> cls = Class.forName(d(new char[]{2, 253, 243, 204, 188, 227, 156, 253, '5', 148, 140, '\'', 3, 'm', 205, 205, 138, 7, 28, 20, '4', 181, 218, '{', 5, '7', 178}, "\u0381˞͈̄̕ɩ"));
            strD2 = (String) cls.getMethod(d(new char[]{'}', 'g', 197}, "ˋəɛͩɢ̀"), String.class, String.class).invoke(cls, strD, strD2);
        } catch (Exception unused) {
        }
        if (!d(new char[]{'j'}, "̕ʀ̌ͺˆˆ").equals(strD2)) {
            return null;
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(d(new char[]{196, 'k', 'i', 132, 14, 15, 28, 248, 'q', 149, 224, 206, 5, 131, 'X', 212, '@', 174, 'U', 130, 185, 221, 232, 'S', 227, '.', 169, 'e', '@', 'O', 227, 'R', 'i', 181, 157, 205, 2, '{', 158, 'T', 30, 143, 2, 2, 188, 'v', 168, 'R', 191, 238, 'd'}, "ʅ̳́͢ʤ̗")), null, null, null, null);
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                return null;
            }
            String string = cursorQuery.getString(cursorQuery.getColumnIndex(d(new char[]{'t', 30, 'a', 'T', 196}, "̂\u0380ʧˆ\u0383̡")));
            cursorQuery.close();
            if (string != null) {
                if (string.length() > 0) {
                    return string;
                }
            }
        } catch (Exception unused2) {
        }
        return null;
    }

    public static String c(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 114) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static String d(Context context) {
        try {
            Class<?> cls = Class.forName(q(new char[]{'v', '/', 202, 188, 167, 0, 206, 208, 11, 'l', '?', 217, 23, 'n', 210, 'T', 231, '>', 207, 'G', 'F', 251, 185, '~', 151, '0', 'J', 2, 230, '~', 202, 15, ')', '\r'}, "˱̗̫͘ɽʀ"));
            return (String) cls.getMethod(q(new char[]{'M', 219, '0', 'Z', 167, 133, 'q'}, "̮ʸ̔͝ɝ͂"), Context.class).invoke(cls.newInstance(), context);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String d(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_PLAY_SPEED) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 81) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static String e(Context context) {
        try {
            Class<?> cls = Class.forName(c(new char[]{211, 'u', '\f', 151, ']', 7, '2', 'U', 'T', '7', 199, 15, 220, 18, 205, 170, 237, 249, 208, '\f', 181, 245, '4', 134, 19, 211, '\r', 248, '\\', 's', 179, '\r', 245, 'x', '$', 185}, "̸͈̿̕\u0379̊"));
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(Context.class);
            declaredConstructor.setAccessible(true);
            Method declaredMethod = cls.getDeclaredMethod(c(new char[]{245, '%', 146, '\b', 28, 'f', 201}, "̽ʶ͛ʵɝ̧"), Context.class);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(declaredConstructor.newInstance(context), context);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String e(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 117) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static String f(Context context) {
        c c0524a;
        try {
            context.getPackageManager().getPackageInfo(k(new char[]{'v', 156, '8', 137, 207, 186, 169, '\'', 177, 'a', 'v', 'P'}, "\u0382ɼʂ̈́͐ː"), 0);
            if (!o(context)) {
                return null;
            }
            Intent intent = new Intent();
            intent.setClassName(k(new char[]{'O', 151, 227, 189, 'y', 244, 144, '$', 219, 253, 190, '.'}, "˛ɴ̰ɢ̇ʡ"), k(new char[]{129, 'q', 231, '_', '{', '>', '&', 'r', 247, 'W', 196, 220, 25, 218, 214, 164, '*', 165, 129, 'b', 22, '+', 180, 156, 219, 138, 'j', 20, 156, 132, 199, 144, 'n'}, "͉ˆːͷ˷̤"));
            intent.setAction(k(new char[]{209, ']', 'h', 16, 5, 220, 'V', '=', 'h', 152, 220, 239, 241, 172, '9', 'I', 'e', 6, '.', 'v', 166, '\b', 'B', 180, 'N', 'E', 233, 152, 3, 252, 240, 164, 230}, "ˏ̜ͦ\u0380̤˰"));
            intent.putExtra(k(new char[]{31, 156, 217, 'B', 'l', 'n', 'g', '|', 185, 211, '4', 135, 192, 167, 136, '\b', 219, 135, 192, 23, '\t', 'R', 'D', '/', ' '}, "͔ɼʁʎɰʴ"), context.getPackageName());
            o oVar = new o();
            if (context.bindService(intent, oVar, 1)) {
                try {
                    IBinder iBinderA = oVar.a();
                    int i = c.a.f14115a;
                    if (iBinderA == null) {
                        c0524a = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.bun.lib.MsaIdInterface");
                        c0524a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c)) ? new c.a.C0524a(iBinderA) : (c) iInterfaceQueryLocalInterface;
                    }
                    String strA = c0524a.a();
                    try {
                        context.unbindService(oVar);
                    } catch (Exception unused) {
                    }
                    return strA;
                } catch (Exception unused2) {
                    context.unbindService(oVar);
                } catch (Throwable th) {
                    try {
                        context.unbindService(oVar);
                    } catch (Exception unused3) {
                    }
                    throw th;
                }
            }
        } catch (Exception unused4) {
        }
        return null;
    }

    public static String f(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 154) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 102) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static String g(Context context) {
        try {
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService(o(new char[]{209, 199, ';', 'g', 'C', 168, 176, 151}, "ʰˎ͎˟̂͢"));
            if (keyguardManager == null) {
                return null;
            }
            Method declaredMethod = keyguardManager.getClass().getDeclaredMethod(o(new char[]{182, ':', 'N', 138, 'g', 146, 170, 195, 215, 19}, "ɼ̭ͤͳ˱ɼ"), new Class[0]);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(keyguardManager, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String g(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 120) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 136) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static String h(Context context) {
        d c0525a;
        try {
            context.getPackageManager().getPackageInfo(i(new char[]{189, 'V', '~', JSONLexer.EOI, 'X', 172, '%', '&', 232, 218, 201, 156, ',', 230, 25, 195, '(', 183, 180, 246, 198, 129, '>', 'D', 220, 156, ')'}, "ɪɱ̒͒̍ɾ"), 0);
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(i(new char[]{'v', 212, 's', 'O', '\r', 143, 238, 238, 245, 231, 212, 'g', 183, 239, ',', 214, 29, 'N', 238, 175, 'u', 28, '+', 'm', 150, 213, 'l'}, "ʝʾʻ˻ͧʸ"), i(new char[]{235, 14, '[', '*', 'A', 239, '[', 175, 221, 11, 224, 6, ':', 180, 4, 243, 'A', 't', 'd', 'l', 141, 145, 'G', 'M', '+', 21, 20, 203, 170, 'T', 't', '.', 155, 139, 245, 'L', 'q', 'T', 165, '1', 128, 206, '*'}, "˹ʴɻ˒͆ʵ")));
            o oVar = new o();
            if (context.bindService(intent, oVar, 1)) {
                try {
                    IBinder iBinderA = oVar.a();
                    int i = d.a.f14120a;
                    if (iBinderA == null) {
                        c0525a = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                        c0525a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof d)) ? new d.a.C0525a(iBinderA) : (d) iInterfaceQueryLocalInterface;
                    }
                    String strA = c0525a.a(context.getPackageName());
                    try {
                        context.unbindService(oVar);
                    } catch (Exception unused) {
                    }
                    return strA;
                } catch (Exception unused2) {
                    context.unbindService(oVar);
                } catch (Throwable th) {
                    try {
                        context.unbindService(oVar);
                    } catch (Exception unused3) {
                    }
                    throw th;
                }
            }
        } catch (Exception unused4) {
        }
        return null;
    }

    public static String h(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 121) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 135) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static String i(Context context) {
        a c0522a;
        try {
            context.getPackageManager().getPackageInfo(j(new char[]{223, 144, '{', 16, 25, 251, 231, 18, 155, 233, 136, 251, 175, JSONLexer.EOI, 'D', 216, 134, 235, 'w'}, "̠ʷ͝˺˼ʪ"), 0);
            Intent intent = new Intent(j(new char[]{31, 188, 129, 217, '(', 14, 'f', 188, '`', 211, 174, 204, 239, ',', 161, '#', '8', 'O', 128, 21, 206, 'S', ' ', 141, '!', 253}, "̬͔̤ɡ\u0379ʍ"));
            intent.setPackage(j(new char[]{'%', 177, 17, 31, 'X', 255, 188, 17, '1', 150, 191, 215, '%', 240, 241, 133, 201, 223, 3}, "̞ʮʱ̓˶̊"));
            o oVar = new o();
            if (context.bindService(intent, oVar, 1)) {
                try {
                    IBinder iBinderA = oVar.a();
                    int i = a.AbstractBinderC0521a.f14110a;
                    if (iBinderA == null) {
                        c0522a = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.android.creator.IdsSupplier");
                        c0522a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new a.AbstractBinderC0521a.C0522a(iBinderA) : (a) iInterfaceQueryLocalInterface;
                    }
                    String strA = c0522a.a();
                    try {
                        context.unbindService(oVar);
                    } catch (Exception unused) {
                    }
                    return strA;
                } catch (Exception unused2) {
                    context.unbindService(oVar);
                } catch (Throwable th) {
                    try {
                        context.unbindService(oVar);
                    } catch (Exception unused3) {
                    }
                    throw th;
                }
            }
        } catch (Exception unused4) {
        }
        return null;
    }

    public static String i(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + MediaPlayer.MEDIA_PLAYER_OPTION_SINGLE_PLAY_DOWNLOAD_BYTES) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 111) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static String j(Context context) {
        f0 c0529a;
        try {
            context.getPackageManager().getPackageInfo(g(new char[]{213, 198, 21, 245, '{', 1, 15, 222, 223, 180, 11, 127, 181, 247, 'f', 140, 'j', 254, 'o', 169, 142, 148, 152}, "͖ʣ̂͘ʸ˫"), 0);
            Intent intent = new Intent();
            intent.setClassName(g(new char[]{134, ',', 230, 149, 'G', 164, '?', 253, 207, 20, 190, JSONLexer.EOI, 134, 220, 'V', ',', '&', 'b', '\\', 3, 30, 180, 222}, "ˉʘʀɝ˚ˎ"), g(new char[]{19, 206, 137, 128, 254, '\n', 209, 166, 168, 'i', 135, 't', 242, 239, 249, '9', 239, 28, 178, 'q', 249, 217, 21, 'l', 213, 239, '*', 168, 221, 237, 177, 143, 'N', 232, 6, 179, 'Q', 206, 'x'}, "ͼɢʿʴʔ̒"));
            o oVar = new o();
            if (context.bindService(intent, oVar, 1)) {
                try {
                    try {
                        IBinder iBinderA = oVar.a();
                        int i = f0.a.f14129a;
                        if (iBinderA == null) {
                            c0529a = null;
                        } else {
                            IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.zui.deviceidservice.IDeviceidInterface");
                            c0529a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof f0)) ? new f0.a.C0529a(iBinderA) : (f0) iInterfaceQueryLocalInterface;
                        }
                        return c0529a.c();
                    } finally {
                        try {
                            context.unbindService(oVar);
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception unused2) {
                    context.unbindService(oVar);
                }
            }
        } catch (Exception unused3) {
        }
        return null;
    }

    public static String j(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 23) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 233) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static String k(Context context) {
        try {
            context.getPackageManager().getPackageInfo(n(new char[]{']', 217, '}', 132, 255, 164, 138, 'j', 132, 140, 208, 189, 'l', 233, 130, 't', 207, '>', 21, 185, 5, 197, '7', 188, ':'}, "̷̇ˈ˓ɧ˛"), 0);
            try {
                Cursor cursorQuery = context.getContentResolver().query(Uri.parse(n(new char[]{143, 133, 189, 'Y', 31, ')', 240, 214, 173, 144, 'g', 248, 177, ']', 'c', 'K', 'p', 'y', 208, '%', 196, 'H', 'V', 200, 206, '-', ']', 184, 222, 200, '0', '^', '\"', 210, 241, 17}, "ɵˊ˙̰ɶ̭")), null, null, new String[]{n(new char[]{207, 'Z', 247, 223}, "ͧ˭ˠˌ̢̖")}, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    return null;
                }
                int columnIndex = cursorQuery.getColumnIndex(n(new char[]{7, 'W', 'O', 31, 'R'}, "ʧ̸̕ˇ͉ɦ"));
                String string = columnIndex > 0 ? cursorQuery.getString(columnIndex) : null;
                cursorQuery.close();
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                return string;
            } catch (Throwable unused) {
                return null;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    public static String k(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 161) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 95) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static String l(Context context) {
        Bundle bundleCall;
        Uri uri = Uri.parse(f(new char[]{230, 166, 29, 'h', 168, 206, 190, 'O', 'M', 177, 218, 174, 127, 182, 255, 25, 251, 175, 135, 168, 165, 'v', 139, 145, 231, 135, '|', 177, 203, 'o', '\\', 182, 'g', '\b', 'X', 'p'}, "ɧ͝\u0378͔ˇ̍"));
        try {
            int i = Build.VERSION.SDK_INT;
            ContentProviderClient contentProviderClientAcquireContentProviderClient = context.getContentResolver().acquireContentProviderClient(uri);
            bundleCall = contentProviderClientAcquireContentProviderClient.call(f(new char[]{6, ']', 139, '/', 19, 'a', JSONLexer.EOI}, "ɪʲ̩̤͝ʾ"), null, null);
            if (i >= 24) {
                contentProviderClientAcquireContentProviderClient.close();
            } else {
                contentProviderClientAcquireContentProviderClient.release();
            }
        } catch (Exception unused) {
        }
        if (bundleCall == null) {
            throw new IOException(f(new char[]{220, 165, 29, 'n', 221, 246, 4, 189, 172, ')', 166, 6, 'M', 165, 31}, "ʴɿɢ̳͐̈́"));
        }
        if (bundleCall.getInt(f(new char[]{198, 207, 's', 228}, "Ͱ̱̄̌ʞʪ"), -1) == 0) {
            return bundleCall.getString(f(new char[]{212, 180}, "˺˦̈ˆˈ˄"));
        }
        return null;
    }

    public static String l(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 101) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 155) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static String m(Context context) {
        d0 c0526a;
        try {
            context.getPackageManager().getPackageInfo(a(new char[]{201, 155, 183, 'H', '{', 169, 'y', ' ', 192, '@', 5, 177, 249, 'K', 166, 192, '\f', 'r', '^', '{', 206, 139, 218, 'j', 201, ' ', '@', 19, '{', 200, 159, 2, 193, 'Z', 'D'}, "̛͈͂ͅ˵ʖ"), 0);
            Intent intent = new Intent();
            intent.setClassName(a(new char[]{253, 221, 154, 11, 'd', 145, '%', 'G', '{', 11, 221, 217, 141, 141, 'E', 'r', 164, 138, 'Z', 189, '-', 155, 195, 'r', 157, 252, 245, 195, '$', 240, 235, 'F', 28, 176, 28}, "\u0379Ͷɲˌ̾˗"), a(new char[]{171, 134, '}', 'P', 'I', 225, 219, 246, 132, '8', 174, 137, '[', 150, 162, 168, 215, 160, 202, 'n', 'b', 's', 168, 160, 'k', 'M', 252, 'k', ')', '*', 'u', 'W', 5, 'r', 15, 137, '>', 188, 221, '*', 182, 187, 209, 228, 'G', 147, 200, 128, 173, '\r', 130}, "ˤ˱̻\u0382ʇɘ"));
            o oVar = new o();
            if (context.bindService(intent, oVar, 1)) {
                try {
                    IBinder iBinderA = oVar.a();
                    int i = d0.a.f14122a;
                    if (iBinderA == null) {
                        c0526a = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.samsung.android.deviceidservice.IDeviceIdService");
                        c0526a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof d0)) ? new d0.a.C0526a(iBinderA) : (d0) iInterfaceQueryLocalInterface;
                    }
                    String strB = c0526a.b();
                    try {
                        context.unbindService(oVar);
                    } catch (Exception unused) {
                    }
                    return strB;
                } catch (Exception unused2) {
                    context.unbindService(oVar);
                } catch (Throwable th) {
                    try {
                        context.unbindService(oVar);
                    } catch (Exception unused3) {
                    }
                    throw th;
                }
            }
        } catch (Exception unused4) {
        }
        return null;
    }

    public static String m(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 18) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 238) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static String n(Context context) {
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), h(new char[]{172, ' ', 228, '4'}, "ɣˆͧˬʂɿ"));
            if (!TextUtils.isEmpty(string) && string.length() == 36) {
                if (!h(new char[]{159, 'd', 'A', 18, 145, 'A', 135, '\\', 190, 251, 'q', 'A', 'o', 191, 'A', 227, 145, 'A', 1, 28, 'A', '\n', 145, 194, 127, '$', 'A', 243, 'q', 'A', 'g', 28, 192, JSONLexer.EOI, 145, 192}, "ʃ˹ʐʇ̓ʐ").equals(string)) {
                    return string;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String n(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 51) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 205) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static String o(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 71) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 185) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static boolean o(Context context) {
        try {
            Intent intent = new Intent();
            intent.setClassName(k(new char[]{6, 185, 233, 'U', '\b', 'm', 190, 'J', 0, 133, '8', 245}, "̝ʄ̧̀\u0383ͮ"), k(new char[]{205, 211, 175, 'U', 198, 'Y', 244, '+', 'O', 133, 137, 201, 'R', '2', 136, 222, 233, 200, 197, 11, '?', 'y', 'y', 185, 176, 211, 140, '~', 'Y', 'c', 244, '(', 184}, "˯ʓʖ̧̙̍"));
            intent.setAction(k(new char[]{159, 222, 235, 209, 161, 138, 230, 164, 235, 'X', 'A', ';', '/', '_', 180, 137, 1, 250, 254, 29, 188, 'r', 135, '\"', 7, '%', 170, '8', 239, 235, 'g', 223}, "ɘ̺˰\u0382͉͖"));
            intent.putExtra(k(new char[]{'F', 138, 158, ' ', 164, 'M', 217, 170, 166, 136, '<', '|', 152, 177, 191, ':', 195, 132, 'h', 17, 25, 217, '<', 'D', '\t'}, "̃ˍ̱̎́ɼ"), context.getPackageName());
            intent.putExtra(k(new char[]{166, '2', 211, 169, '\n', 182, 249, 243, 179, 218, 155, '\f', '8', 'H', 146, 192, 253, 245, 136, 184, 243, 193, 132, 't', 168, 184}, "̀ʐʱͅͽˡ"), true);
            context.startService(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String p(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 206) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 50) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static String q(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 250) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 6) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static boolean a() {
        int iMyUid = Process.myUid() % ComplexPt.TEN_THOUSAND;
        return (iMyUid >= 99000 && iMyUid <= 99999) || (iMyUid >= 90000 && iMyUid <= 98999);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(android.content.Context r1, java.lang.String r2) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L16
            if (r1 != 0) goto L9
            goto L16
        L9:
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: java.lang.Exception -> L16
            if (r1 == 0) goto L16
            r0 = 128(0x80, float:1.8E-43)
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r2, r0)     // Catch: java.lang.Exception -> L16
            goto L17
        L16:
            r1 = 0
        L17:
            if (r1 == 0) goto L1b
            r1 = 1
            goto L1c
        L1b:
            r1 = 0
        L1c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.mobsec.grow.h.a(android.content.Context, java.lang.String):boolean");
    }
}
