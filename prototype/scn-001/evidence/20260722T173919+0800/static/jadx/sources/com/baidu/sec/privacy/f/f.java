package com.baidu.sec.privacy.f;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    public static boolean a(Context context, int i) {
        if (com.baidu.sec.privacy.d.a.b(i)) {
            return b(context, i);
        }
        return false;
    }

    public static boolean b(Context context, int i) {
        if (com.baidu.sec.privacy.d.a.a(i)) {
            return true;
        }
        return c.d(context);
    }

    public static int a(Context context, int i, String str, int i2, boolean z, com.baidu.sec.privacy.e.d.a<Integer> aVar, Object... objArr) {
        int iA;
        try {
            if (!com.baidu.sec.privacy.d.a.b(i)) {
                return i2;
            }
            String str2 = i + "";
            if (!TextUtils.isEmpty(str)) {
                str2 = str2 + Base64.encodeToString(str.getBytes(), 0);
            }
            if (!a(str2)) {
                if (com.baidu.sec.privacy.d.a.a(str2) && (iA = com.baidu.sec.privacy.d.a.a(str2, i2)) != i2) {
                    return iA;
                }
                if (b(context, i)) {
                    int iIntValue = aVar.a(str, objArr).intValue();
                    if (iIntValue != i2) {
                        com.baidu.sec.privacy.d.a.b(str2, iIntValue);
                    }
                    return iIntValue;
                }
                return a(context, i2, z);
            }
            if (b(context, i)) {
                int iIntValue2 = aVar.a(str, objArr).intValue();
                if (iIntValue2 == i2) {
                    return com.baidu.sec.privacy.d.a.a(str2) ? com.baidu.sec.privacy.d.a.a(str2, i2) : i2;
                }
                com.baidu.sec.privacy.d.a.b(str2, iIntValue2);
                return iIntValue2;
            }
            if (com.baidu.sec.privacy.d.a.a(str2)) {
                int iA2 = com.baidu.sec.privacy.d.a.a(str2, i2);
                return iA2 == i2 ? a(context, i2, z) : iA2;
            }
            return a(context, i2, z);
        } catch (Throwable th) {
            c.a(th);
            return i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r6, int r7, java.lang.String r8, boolean r9, com.baidu.sec.privacy.e.d.a<java.lang.String> r10, java.lang.Object... r11) {
        /*
            r0 = 64
            r1 = 0
            java.lang.String r2 = ""
            r3 = 1
            if (r7 != r0) goto L13
            boolean r0 = com.baidu.sec.privacy.d.a.b()     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto L13
            r0 = 0
            goto L14
        L10:
            r6 = move-exception
            goto Lbc
        L13:
            r0 = 1
        L14:
            if (r0 == 0) goto L1d
            boolean r4 = com.baidu.sec.privacy.d.a.b(r7)     // Catch: java.lang.Throwable -> L10
            if (r4 != 0) goto L1d
            return r2
        L1d:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L10
            r4.<init>()     // Catch: java.lang.Throwable -> L10
            r4.append(r7)     // Catch: java.lang.Throwable -> L10
            r4.append(r2)     // Catch: java.lang.Throwable -> L10
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L10
            boolean r5 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Throwable -> L10
            if (r5 != 0) goto L49
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L10
            r5.<init>()     // Catch: java.lang.Throwable -> L10
            r5.append(r4)     // Catch: java.lang.Throwable -> L10
            byte[] r4 = r8.getBytes()     // Catch: java.lang.Throwable -> L10
            java.lang.String r1 = android.util.Base64.encodeToString(r4, r1)     // Catch: java.lang.Throwable -> L10
            r5.append(r1)     // Catch: java.lang.Throwable -> L10
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L10
        L49:
            boolean r1 = a(r4)     // Catch: java.lang.Throwable -> L10
            if (r1 != 0) goto L7d
            boolean r1 = com.baidu.sec.privacy.d.a.a(r4)     // Catch: java.lang.Throwable -> L10
            if (r1 == 0) goto L60
            java.lang.String r1 = com.baidu.sec.privacy.d.a.a(r4, r2)     // Catch: java.lang.Throwable -> L10
            boolean r5 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L10
            if (r5 != 0) goto L60
            return r1
        L60:
            if (r0 == 0) goto L66
            boolean r3 = b(r6, r7)     // Catch: java.lang.Throwable -> L10
        L66:
            if (r3 == 0) goto L78
            java.lang.Object r6 = r10.a(r8, r11)     // Catch: java.lang.Throwable -> L10
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L10
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L10
            if (r7 != 0) goto L77
            com.baidu.sec.privacy.d.a.b(r4, r6)     // Catch: java.lang.Throwable -> L10
        L77:
            return r6
        L78:
            java.lang.String r6 = a(r6, r9)     // Catch: java.lang.Throwable -> L10
            return r6
        L7d:
            if (r0 == 0) goto L83
            boolean r3 = b(r6, r7)     // Catch: java.lang.Throwable -> L10
        L83:
            if (r3 == 0) goto La1
            java.lang.Object r6 = r10.a(r8, r11)     // Catch: java.lang.Throwable -> L10
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L10
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L10
            if (r7 == 0) goto L9d
            boolean r6 = com.baidu.sec.privacy.d.a.a(r4)     // Catch: java.lang.Throwable -> L10
            if (r6 == 0) goto L9c
            java.lang.String r6 = com.baidu.sec.privacy.d.a.a(r4, r2)     // Catch: java.lang.Throwable -> L10
            return r6
        L9c:
            return r2
        L9d:
            com.baidu.sec.privacy.d.a.b(r4, r6)     // Catch: java.lang.Throwable -> L10
            return r6
        La1:
            boolean r7 = com.baidu.sec.privacy.d.a.a(r4)     // Catch: java.lang.Throwable -> L10
            if (r7 == 0) goto Lb7
            java.lang.String r7 = com.baidu.sec.privacy.d.a.a(r4, r2)     // Catch: java.lang.Throwable -> L10
            boolean r8 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L10
            if (r8 == 0) goto Lb6
            java.lang.String r6 = a(r6, r9)     // Catch: java.lang.Throwable -> L10
            return r6
        Lb6:
            return r7
        Lb7:
            java.lang.String r6 = a(r6, r9)     // Catch: java.lang.Throwable -> L10
            return r6
        Lbc:
            com.baidu.sec.privacy.f.c.a(r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.sec.privacy.f.f.a(android.content.Context, int, java.lang.String, boolean, com.baidu.sec.privacy.e.d.a, java.lang.Object[]):java.lang.String");
    }

    public static String a(Context context, int i, boolean z, com.baidu.sec.privacy.e.d.a<String> aVar, Object... objArr) {
        return a(context, i, null, z, aVar, objArr);
    }

    public static boolean a(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("la_in");
        return System.currentTimeMillis() - com.baidu.sec.privacy.d.a.a(sb.toString(), 0L) >= 86400000;
    }

    public static String a(Context context, boolean z) {
        return !z ? "" : !c.c(context) ? "-1000" : "-1001";
    }

    public static int a(Context context, int i, boolean z) {
        return !z ? i : !c.c(context) ? -1000 : -1001;
    }
}
