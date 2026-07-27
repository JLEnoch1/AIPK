package com.baidu.mshield.b.a;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static String a() {
        try {
            String[] strArr = Build.SUPPORTED_ABIS;
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                sb.append(str);
                sb.append(',');
            }
            return sb.toString().substring(0, r0.length() - 1);
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
            return "";
        }
    }

    public static int b() {
        try {
            return Runtime.getRuntime().availableProcessors();
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
            return 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        com.baidu.mshield.b.c.a.a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean c() {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 22
            if (r0 <= r1) goto Lb
            boolean r0 = defpackage.b35.a()
            return r0
        Lb:
            r0 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7e
            r1.<init>()     // Catch: java.lang.Throwable -> L7e
            java.lang.String r2 = "/proc/"
            r1.append(r2)     // Catch: java.lang.Throwable -> L7e
            int r2 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L7e
            r1.append(r2)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r2 = "/maps"
            r1.append(r2)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L7e
            java.lang.String r2 = "/system/lib64/libc.so"
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L7e
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L7e
            boolean r1 = r3.exists()     // Catch: java.lang.Throwable -> L7e
            if (r1 == 0) goto L7d
            boolean r1 = r3.isDirectory()     // Catch: java.lang.Throwable -> L7e
            if (r1 == 0) goto L3a
            goto L7d
        L3a:
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L60
            java.io.FileReader r4 = new java.io.FileReader     // Catch: java.lang.Throwable -> L60
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L60
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L60
        L44:
            java.lang.String r3 = r1.readLine()     // Catch: java.lang.Throwable -> L5e
            if (r3 == 0) goto L5a
            boolean r3 = r3.contains(r2)     // Catch: java.lang.Throwable -> L5e
            if (r3 == 0) goto L44
            r1.close()     // Catch: java.io.IOException -> L54 java.lang.Throwable -> L7e
            goto L58
        L54:
            r1 = move-exception
            com.baidu.mshield.b.c.a.a(r1)     // Catch: java.lang.Throwable -> L7e
        L58:
            r0 = 1
            return r0
        L5a:
            r1.close()     // Catch: java.io.IOException -> L6c java.lang.Throwable -> L7e
            goto L82
        L5e:
            r2 = move-exception
            goto L63
        L60:
            r1 = move-exception
            r2 = r1
            r1 = 0
        L63:
            com.baidu.mshield.b.c.a.a(r2)     // Catch: java.lang.Throwable -> L71
            if (r1 == 0) goto L82
            r1.close()     // Catch: java.io.IOException -> L6c java.lang.Throwable -> L7e
            goto L82
        L6c:
            r1 = move-exception
            com.baidu.mshield.b.c.a.a(r1)     // Catch: java.lang.Throwable -> L7e
            goto L82
        L71:
            r2 = move-exception
            if (r1 == 0) goto L7c
            r1.close()     // Catch: java.io.IOException -> L78 java.lang.Throwable -> L7e
            goto L7c
        L78:
            r1 = move-exception
            com.baidu.mshield.b.c.a.a(r1)     // Catch: java.lang.Throwable -> L7e
        L7c:
            throw r2     // Catch: java.lang.Throwable -> L7e
        L7d:
            return r0
        L7e:
            r1 = move-exception
            com.baidu.mshield.b.c.a.a(r1)
        L82:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.b.a.e.c():boolean");
    }
}
