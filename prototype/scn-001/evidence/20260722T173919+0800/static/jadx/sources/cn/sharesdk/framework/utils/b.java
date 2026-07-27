package cn.sharesdk.framework.utils;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f2874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2875b;

    public static boolean a() {
        return a("MIUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(java.lang.String r8) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "CheckRomAll getProp finally catch "
            r1 = 0
            r2 = 0
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L56
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L56
            r4.<init>()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L56
            java.lang.String r5 = "getprop "
            r4.append(r5)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L56
            r4.append(r8)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L56
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L56
            java.lang.Process r3 = r3.exec(r4)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L56
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L56
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L56
            java.io.InputStream r3 = r3.getInputStream()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L56
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L56
            r3 = 1024(0x400, float:1.435E-42)
            r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L56
            java.lang.String r3 = r4.readLine()     // Catch: java.io.IOException -> L52 java.lang.Throwable -> L9a
            r4.close()     // Catch: java.io.IOException -> L52 java.lang.Throwable -> L9a
            r4.close()     // Catch: java.io.IOException -> L38
            goto L51
        L38:
            r8 = move-exception
            com.mob.tools.log.NLog r2 = cn.sharesdk.framework.utils.SSDKLog.b()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            r4.append(r8)
            java.lang.String r8 = r4.toString()
            java.lang.Object[] r0 = new java.lang.Object[r1]
            r2.d(r8, r0)
        L51:
            return r3
        L52:
            r3 = move-exception
            goto L58
        L54:
            r8 = move-exception
            goto L9c
        L56:
            r3 = move-exception
            r4 = r2
        L58:
            com.mob.tools.log.NLog r5 = cn.sharesdk.framework.utils.SSDKLog.b()     // Catch: java.lang.Throwable -> L9a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9a
            r6.<init>()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r7 = "CheckRomAll unable to read prop "
            r6.append(r7)     // Catch: java.lang.Throwable -> L9a
            r6.append(r8)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r8 = " ex "
            r6.append(r8)     // Catch: java.lang.Throwable -> L9a
            r6.append(r3)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r8 = r6.toString()     // Catch: java.lang.Throwable -> L9a
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L9a
            r5.d(r8, r3)     // Catch: java.lang.Throwable -> L9a
            if (r4 == 0) goto L99
            r4.close()     // Catch: java.io.IOException -> L80
            goto L99
        L80:
            r8 = move-exception
            com.mob.tools.log.NLog r3 = cn.sharesdk.framework.utils.SSDKLog.b()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            r4.append(r8)
            java.lang.String r8 = r4.toString()
            java.lang.Object[] r0 = new java.lang.Object[r1]
            r3.d(r8, r0)
        L99:
            return r2
        L9a:
            r8 = move-exception
            r2 = r4
        L9c:
            if (r2 == 0) goto Lbb
            r2.close()     // Catch: java.io.IOException -> La2
            goto Lbb
        La2:
            r2 = move-exception
            com.mob.tools.log.NLog r3 = cn.sharesdk.framework.utils.SSDKLog.b()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = r4.toString()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r3.d(r0, r1)
        Lbb:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.sharesdk.framework.utils.b.b(java.lang.String):java.lang.String");
    }

    public static boolean a(String str) throws Throwable {
        String str2 = f2874a;
        if (str2 != null) {
            return str2.equals(str);
        }
        String strB = b("ro.miui.ui.version.name");
        f2875b = strB;
        if (TextUtils.isEmpty(strB)) {
            String strB2 = b("ro.build.version.emui");
            f2875b = strB2;
            if (TextUtils.isEmpty(strB2)) {
                String strB3 = b("ro.build.version.opporom");
                f2875b = strB3;
                if (TextUtils.isEmpty(strB3)) {
                    String strB4 = b("ro.vivo.os.version");
                    f2875b = strB4;
                    if (TextUtils.isEmpty(strB4)) {
                        String strB5 = b("ro.smartisan.version");
                        f2875b = strB5;
                        if (TextUtils.isEmpty(strB5)) {
                            String str3 = Build.DISPLAY;
                            f2875b = str3;
                            if (str3.toUpperCase().contains("FLYME")) {
                                f2874a = "FLYME";
                            } else {
                                f2875b = "unknown";
                                f2874a = Build.MANUFACTURER.toUpperCase();
                            }
                        } else {
                            f2874a = "SMARTISAN";
                        }
                    } else {
                        f2874a = "VIVO";
                    }
                } else {
                    f2874a = "OPPO";
                }
            } else {
                f2874a = "EMUI";
            }
        } else {
            f2874a = "MIUI";
        }
        return f2874a.equals(str);
    }
}
