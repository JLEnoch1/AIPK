package com.baidu.lbsapi.auth;

import android.content.Context;
import com.umeng.analytics.pro.ei;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class d {

    static class a {
        public static String a(byte[] bArr) {
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
            StringBuilder sb = new StringBuilder(bArr.length * 2);
            for (int i = 0; i < bArr.length; i++) {
                sb.append(cArr[(bArr[i] & 240) >> 4]);
                sb.append(cArr[bArr[i] & ei.m]);
            }
            return sb.toString();
        }
    }

    static String a() {
        return Locale.getDefault().getLanguage();
    }

    protected static String a(Context context) {
        String packageName = context.getPackageName();
        return a(context, packageName) + ";" + packageName;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009a A[LOOP:0: B:23:0x009a->B:32:0x00ba, LOOP_START, PHI: r1
      0x009a: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:22:0x0098, B:32:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String a(android.content.Context r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "getFingerPrint："
            r1 = 0
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            r3 = 28
            r4 = 64
            if (r2 < r3) goto L4e
            android.content.pm.PackageManager r2 = r5.getPackageManager()     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            r3 = 134217728(0x8000000, float:3.85186E-34)
            android.content.pm.PackageInfo r2 = r2.getPackageInfo(r6, r3)     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            android.content.pm.SigningInfo r2 = defpackage.gp2.a(r2)     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            if (r2 != 0) goto L26
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            android.content.pm.PackageInfo r5 = r5.getPackageInfo(r6, r4)     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
        L23:
            android.content.pm.Signature[] r5 = r5.signatures     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            goto L57
        L26:
            boolean r2 = defpackage.jp2.a(r2)     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            if (r2 == 0) goto L3d
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            android.content.pm.PackageInfo r5 = r5.getPackageInfo(r6, r3)     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            android.content.pm.SigningInfo r5 = defpackage.gp2.a(r5)     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            android.content.pm.Signature[] r5 = defpackage.hp2.a(r5)     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            goto L57
        L3d:
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            android.content.pm.PackageInfo r5 = r5.getPackageInfo(r6, r3)     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            android.content.pm.SigningInfo r5 = defpackage.gp2.a(r5)     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            android.content.pm.Signature[] r5 = defpackage.lp2.a(r5)     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            goto L57
        L4e:
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            android.content.pm.PackageInfo r5 = r5.getPackageInfo(r6, r4)     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            goto L23
        L57:
            java.lang.String r6 = "X.509"
            java.security.cert.CertificateFactory r6 = java.security.cert.CertificateFactory.getInstance(r6)     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            r5 = r5[r1]     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            byte[] r5 = r5.toByteArray()     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            r2.<init>(r5)     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            java.security.cert.Certificate r5 = r6.generateCertificate(r2)     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            java.security.cert.X509Certificate r5 = (java.security.cert.X509Certificate) r5     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            java.lang.String r5 = a(r5)     // Catch: java.security.cert.CertificateException -> L73 android.content.pm.PackageManager.NameNotFoundException -> L7a
            goto L93
        L73:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            goto L80
        L7a:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
        L80:
            r6.append(r0)
            java.lang.String r5 = r5.toString()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.baidu.lbsapi.auth.b.a(r5)
            java.lang.String r5 = ""
        L93:
            java.lang.StringBuffer r6 = new java.lang.StringBuffer
            r6.<init>()
            if (r5 == 0) goto Lbd
        L9a:
            int r0 = r5.length()
            if (r1 >= r0) goto Lbd
            char r0 = r5.charAt(r1)
            r6.append(r0)
            if (r1 <= 0) goto Lba
            int r0 = r1 % 2
            r2 = 1
            if (r0 != r2) goto Lba
            int r0 = r5.length()
            int r0 = r0 - r2
            if (r1 >= r0) goto Lba
            java.lang.String r0 = ":"
            r6.append(r0)
        Lba:
            int r1 = r1 + 1
            goto L9a
        Lbd:
            java.lang.String r5 = r6.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.lbsapi.auth.d.a(android.content.Context, java.lang.String):java.lang.String");
    }

    static String a(X509Certificate x509Certificate) {
        try {
            return a.a(a(x509Certificate.getEncoded()));
        } catch (CertificateEncodingException e) {
            b.a("getFingerprintAs：" + e.toString());
            return null;
        }
    }

    static byte[] a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA1").digest(bArr);
        } catch (NoSuchAlgorithmException e) {
            b.a("generateSHA1：" + e.toString());
            return null;
        }
    }

    protected static String[] b(Context context) {
        String packageName = context.getPackageName();
        String[] strArrB = b(context, packageName);
        if (strArrB == null || strArrB.length <= 0) {
            return null;
        }
        int length = strArrB.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = strArrB[i] + ";" + packageName;
            if (b.f3818a) {
                b.a("mcode" + strArr[i]);
            }
        }
        return strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String[] b(android.content.Context r7, java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.lbsapi.auth.d.b(android.content.Context, java.lang.String):java.lang.String[]");
    }
}
