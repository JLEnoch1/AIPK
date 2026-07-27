package com.bytedance.sdk.openadsdk.core.rn;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class wq {
    private static String j;

    /* JADX WARN: Removed duplicated region for block: B:47:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String j(java.lang.String r7) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            java.lang.String r2 = "com.union_test.toutiao"
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56
            java.lang.String r5 = "data/data/"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56
            r4.append(r2)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56
            java.lang.String r2 = "/"
            r4.append(r2)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56
            r4.append(r7)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56
            java.lang.String r7 = r4.toString()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56
            boolean r7 = r3.exists()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56
            if (r7 != 0) goto L2a
            return r1
        L2a:
            java.io.FileReader r7 = new java.io.FileReader     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56
            r7.<init>(r3)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
        L34:
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L6e
            if (r1 == 0) goto L3e
            r0.append(r1)     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L6e
            goto L34
        L3e:
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L6e
            r7.close()     // Catch: java.lang.Throwable -> L45
        L45:
            r2.close()     // Catch: java.lang.Throwable -> L48
        L48:
            return r0
        L49:
            r1 = move-exception
            goto L5a
        L4b:
            r0 = move-exception
            r2 = r1
            goto L6f
        L4e:
            r2 = move-exception
            r6 = r2
            r2 = r1
            r1 = r6
            goto L5a
        L53:
            r0 = move-exception
            r2 = r1
            goto L70
        L56:
            r7 = move-exception
            r2 = r1
            r1 = r7
            r7 = r2
        L5a:
            com.bytedance.sdk.component.utils.vl.j(r1)     // Catch: java.lang.Throwable -> L6e
            if (r7 == 0) goto L64
            r7.close()     // Catch: java.lang.Throwable -> L63
            goto L64
        L63:
        L64:
            if (r2 == 0) goto L69
            r2.close()     // Catch: java.lang.Throwable -> L69
        L69:
            java.lang.String r7 = r0.toString()
            return r7
        L6e:
            r0 = move-exception
        L6f:
            r1 = r7
        L70:
            if (r1 == 0) goto L77
            r1.close()     // Catch: java.lang.Throwable -> L76
            goto L77
        L76:
        L77:
            if (r2 == 0) goto L7c
            r2.close()     // Catch: java.lang.Throwable -> L7c
        L7c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.rn.wq.j(java.lang.String):java.lang.String");
    }

    public static String xt(String str) {
        try {
            if (!j()) {
                return str;
            }
            String strB = com.bytedance.sdk.openadsdk.core.oq.i().b();
            return TextUtils.isEmpty(strB) ? str : Uri.parse(str).buildUpon().appendQueryParameter(xt(), strB).appendQueryParameter("aid", "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    public static String xt() {
        if (TextUtils.isEmpty(j)) {
            j = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return j;
    }

    public static boolean j() {
        if (com.bytedance.sdk.component.utils.vl.cw()) {
            return com.bytedance.sdk.openadsdk.core.oq.i().z();
        }
        return false;
    }

    public static String j(String str, String str2) {
        return str.contains("https://api-access.pangolin-sdk-toutiao.com") ? str.replace("https://api-access.pangolin-sdk-toutiao.com", str2) : str;
    }

    public static void j(Map<String, String> map) {
        if (j()) {
            map.put("x-app-id", "5001121");
            String strB = com.bytedance.sdk.openadsdk.core.oq.i().b();
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            map.put("x-device-id", strB);
        }
    }
}
