package defpackage;

import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes5.dex */
public final class yi4 {
    private static String a(String str) {
        return iq3.R(iq3.R(iq3.R(str, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "\\-"), ".", "\\."), Constants.COLON_SEPARATOR, "\\:");
    }

    public static int b(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '_') {
                return 11;
            }
            if (c(cCharAt)) {
                return 12;
            }
        }
        return 10;
    }

    public static boolean c(char c2) {
        return c2 >= 'A' && c2 <= 'Z';
    }

    public static String d(String str) {
        return a(str);
    }

    public static String e(String str) {
        return a(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String f(java.lang.String r6) {
        /*
            r0 = 0
            r1 = 0
        L2:
            int r2 = r6.length()
            r3 = 34
            r4 = 92
            if (r0 >= r2) goto L3c
            char r2 = r6.charAt(r0)
            if (r0 != 0) goto L19
            boolean r5 = defpackage.iq3.A(r2)
            if (r5 == 0) goto L1f
            goto L39
        L19:
            boolean r5 = defpackage.iq3.z(r2)
            if (r5 != 0) goto L39
        L1f:
            r5 = 64
            if (r2 == r5) goto L39
            if (r1 == 0) goto L27
            if (r1 != r4) goto L34
        L27:
            r1 = 45
            if (r2 == r1) goto L37
            r1 = 46
            if (r2 == r1) goto L37
            r1 = 58
            if (r2 != r1) goto L34
            goto L37
        L34:
            r1 = 34
            goto L3c
        L37:
            r1 = 92
        L39:
            int r0 = r0 + 1
            goto L2
        L3c:
            if (r1 == 0) goto L51
            if (r1 == r3) goto L4d
            if (r1 != r4) goto L47
            java.lang.String r6 = a(r6)
            return r6
        L47:
            freemarker.core.BugException r6 = new freemarker.core.BugException
            r6.<init>()
            throw r6
        L4d:
            java.lang.String r6 = defpackage.iq3.x(r6)
        L51:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi4.f(java.lang.String):java.lang.String");
    }
}
