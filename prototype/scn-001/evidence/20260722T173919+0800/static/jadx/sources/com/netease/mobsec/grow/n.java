package com.netease.mobsec.grow;

import android.os.Build;
import android.text.TextUtils;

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
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r28) {
        /*
            Method dump skipped, instruction units count: 1592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.mobsec.grow.n.a(android.content.Context):java.lang.String");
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
