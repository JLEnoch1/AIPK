package com.netease.mobsec.grow;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import com.icinfo.fastjson.parser.JSONLexer;
import com.netease.mobsec.grow.b;
import com.netease.mobsec.grow.m;

/* JADX INFO: loaded from: classes4.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f14142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f14143b;

    static {
        int i = Build.VERSION.SDK_INT;
        f14142a = i >= 29;
        f14143b = i >= 28;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x03c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Context context) {
        String string;
        String string2;
        m.a aVar;
        b c0523a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalArgumentException(a(new char[]{'2', 138, 'N', 192, ',', 222, 211, 154, 182, 246, 20, 24, 'Q', '\\', 'd', 233, 222, 222, 144, 'Z', 23, 'i', 'd', '_', 18, 234}, "̱̎ˠˁʳʝ"));
        }
        String str = Build.MANUFACTURER;
        String upperCase = str.toUpperCase();
        if (a(new char[]{241, 'F', '-', '`'}, "̪ͽːʭɝɿ").equals(upperCase) && f14142a) {
            try {
                context.getPackageManager().getPackageInfo(h.e(new char[]{166, 148, 'R', 'j', 233, 'n', 217, 15, 154, 138, 14, 140, 206, 250, '-', 17, 215, 21, 159, 'L', 'S', JSONLexer.EOI, 'N', 'l', 136, 175, '\'', 239, ','}, "̼ˁˑ˳ʨˎ"), 0);
                Intent intent = new Intent();
                intent.setAction(h.e(new char[]{'4', 192, 191, 'K', 24, 195, 'r', '@', 255, 171, 223, '\b', 'm', 'J', 127, 'p', 232, 'I', 141, 168, ';', 175, 149, 't', 239, 'D', 4, 'n', 220, '\\'}, "ˈɿ̵˺̪̫"));
                intent.setComponent(new ComponentName(h.e(new char[]{195, 200, ']', 27, 4, 224, '|', '8', 141, 192, 195, '!', '[', '<', 'b', '`', 227, 128, 130, 250, '$', 11, 'b', 224, 165, 137, '@', '?', '`'}, "͈͛̿ɽ͋͢"), h.e(new char[]{'^', 'z', '5', 'j', 145, 250, ' ', 1, 178, 138, 'G', 194, 184, 5, '\n', 17, 'o', '0', 22, 243, 237, JSONLexer.EOI, 214, 178, '@', 193, 249, 239, 212, 'H', 28, 'A', 154, '1', '0', 208, 15, '+', 'J', 177, 'q', '+', 161, 222, 137, 143, 178, 176, 193, 'a', 'u', 'P', 17}, "ɾͱʎ˳˧ˡ")));
                o oVar = new o();
                if (context.bindService(intent, oVar, 1)) {
                    try {
                        IBinder iBinderA = oVar.a();
                        int i = b.a.f14112a;
                        if (iBinderA == null) {
                            c0523a = null;
                        } else {
                            IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                            c0523a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new b.a.C0523a(iBinderA) : (b) iInterfaceQueryLocalInterface;
                        }
                        String strB = c0523a.b();
                        try {
                            context.unbindService(oVar);
                            return strB;
                        } catch (Exception unused) {
                            return strB;
                        }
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
        String upperCase2 = str.toUpperCase();
        String str2 = Build.BRAND;
        if (a(new char[]{152, 215, 179, 233, 251, 183}, "˨˯̸ͼ\u0379ͳ").equals(upperCase2) || a(new char[]{15, 200, 'S', 153, 'x'}, "̜ɭ̸˧Ͳʏ").equals(upperCase2) || a(new char[]{21492, 20066}, "ʺ͘˸˂Ϳ͋").equals(str2.toUpperCase())) {
            String str3 = m.f14138a;
            if (Build.VERSION.SDK_INT >= 24) {
                try {
                    string = Settings.Global.getString(context.getContentResolver(), m.f14138a);
                    string2 = Settings.Global.getString(context.getContentResolver(), m.f14139b);
                } catch (Throwable unused5) {
                }
                if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                    aVar = m.a(context);
                } else {
                    m.f14140c.execute(new l(context));
                    aVar = new m.a(string, Boolean.parseBoolean(string2));
                }
            }
            if (aVar == null) {
                return null;
            }
            return aVar.f14141a;
        }
        String upperCase3 = str.toUpperCase();
        if ((a(new char[]{155, 178, 135, 16, 127, 139}, "˴˔̖̣̎ʗ").equals(upperCase3) || a(new char[]{'6', '#', 'N', 23, 18, '~', 206, 219}, "ˀ͚˚˻̰ʠ").equals(upperCase3) || a(new char[]{192, 239, ':'}, "ʻ̮˦ɪ̰͜").equals(str2.toUpperCase())) && f14142a) {
            return h.j(context);
        }
        if (a(new char[]{JSONLexer.EOI, 136, 201, 'U', 7}, "˱ͥͣʜ́Ͱ").equals(upperCase) && f14142a) {
            return h.k(context);
        }
        if (a(new char[]{208, 141, 141, '[', 250}, "̬̝ˊɞɵʄ").equals(upperCase) && f14142a) {
            return h.l(context);
        }
        if (b() && f14142a) {
            return p.a(context);
        }
        if (a(new char[]{'9', 171, 178, 179, 'R', 185, 170}, "˶̘̼ʊ̻ͤ").equals(upperCase) && f14142a) {
            return h.m(context);
        }
        if (a(new char[]{147, 192, '-', 217}, "̮ʨ˓˥ˮ́").equals(upperCase) && f14143b) {
            return h.c(context);
        }
        if (d() && f14143b) {
            return h.d(context);
        }
        if (a(new char[]{140, 246, 255}, "̚˧əʝɸ͌").equals(upperCase) && f14142a) {
            String strE = h.e(context);
            return (strE == null || strE.length() < 32) ? h.f(context) : strE;
        }
        if ((a(new char[]{'1', '@', 205, '\t', '=', '~', 16, 0}, "̣ʸ˘Ͷ̋ʪ").equals(upperCase) || a()) && f14142a) {
            return h.i(context);
        }
        if (c() && f14142a) {
            return h.n(context);
        }
        if ((a(new char[]{3, 176, 231, 235, 'Z'}, "ʶ̤̙˙ɤ˱").equals(str.toUpperCase()) || a(new char[]{'D', 'e', 'h', 'M', '\\'}, "ɛ͂ɽ˄̔ɨ").equals(str2.toUpperCase())) && f14142a) {
            return h.b(context);
        }
        if (a(new char[]{252, '}', 5, 200, 187, 30, 5}, "\u0380ʈ̋ɮɪʽ").equals(upperCase) && f14142a) {
            return h.h(context);
        }
        if (a(new char[]{16, 135, 'U', 'i', 27}, "̼ɪʏͽɰͺ").equals(upperCase) && f14142a) {
            return h.g(context);
        }
        return null;
    }

    public static String a(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 234) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 22) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static boolean b() {
        String upperCase = Build.MANUFACTURER.toUpperCase();
        return a(new char[]{156, 139, 'e', 195}, "ʏ̗̈̕͡˕").equals(upperCase) || a(new char[]{230, 'l', 141, 'h', 'o', 'W', '^'}, "ɜ̑ˍɯʛ͢").equals(upperCase) || a(new char[]{219, ';', '\n', 'O', 'Z', 'u'}, "˨ʐͽ̺͢˂").equals(upperCase) || Build.PRODUCT.toUpperCase().startsWith(a(new char[]{139, 239, '}', 'D', ':', 'E', 248}, "ɷ̵͍̎ɢ͓"));
    }

    public static boolean c() {
        return a(new char[]{'\t', 194, 166, 'z', '0', 154, 248, '<', 'L'}, "ͷ̩̘̐͂͟").equals(Build.BRAND.toUpperCase()) || a(new char[]{155, '^', 128, '`', 'R', 200, 202, 'A', '\"'}, "˼ʫʳʪ̯˫").equals(Build.MANUFACTURER.toUpperCase());
    }

    public static boolean d() {
        String upperCase = Build.MANUFACTURER.toUpperCase();
        return a(new char[]{234, 7, 243, 'Z', 'L', 'b'}, "ɫɽ̺̀ʓ͆").equals(upperCase) || a(new char[]{135, '^', 'v', 200, '=', 183, 190, 1, 255, 201}, "͚ʢʎɡ̍ɩ").equals(upperCase) || a(new char[]{'0', 187, 248, 179, 'X'}, "̯ʜ˧ʔɶɾ").equals(upperCase) || a(new char[]{'r', 166, '=', 171, 219}, "̢ʹ͏ˍͮʕ").equals(Build.BRAND.toUpperCase());
    }

    public static boolean a() {
        String str;
        String strA = a(new char[]{'X', '7', 'g', 182, 'H', 'S', 136, 'H', 'o', 23, 155, 171, 137, 'G', 255, '@', '9', 'T', 'Z', '8', 230}, "ˌ˚ɹ˓ˋ˿");
        if (TextUtils.isEmpty(strA)) {
            str = null;
        } else {
            try {
                Class<?> cls = Class.forName(a(new char[]{203, 245, 'R', 194, 132, 225, 'X', 229, 17, 234, 164, 'r', 184, '3', '0', 21, 196, 186, 'i', 205, 211, 220, 223, 127, 202, 't', 'S'}, "͛˥̠̊ɯ\u0383"));
                str = (String) cls.getMethod(a(new char[]{187, '+', 159}, "˞̰ɭʶʦͣ"), String.class, String.class).invoke(cls, strA, a(new char[]{229, 20, '`', 186, 155, 5, '~'}, ";ˢʕͼ͖ͳ"));
            } catch (Exception unused) {
                str = null;
            }
        }
        return !TextUtils.isEmpty(str) && a(new char[]{251, 135, 255, 139, 'i', 249, 202, 151}, "˽͙ͪ˝˪ͩ").equalsIgnoreCase(str);
    }
}
