package com.efs.sdk.net.a.a;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.net.a.a.f;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map<String, Long> f8878a = new HashMap();

    static long a(f.b bVar) {
        try {
            if (bVar.d() != null) {
                return r2.length;
            }
            return 0L;
        } catch (IOException | OutOfMemoryError e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static InputStream a(String str, String str2, String str3, InputStream inputStream) {
        Log.i("NetTrace-Interceptor", "save interpret response stream");
        com.efs.sdk.net.a.c cVarA = com.efs.sdk.net.a.a.a().a(str);
        cVarA.j = str2;
        if (str2 != null) {
            if (str2.contains("text") || str2.contains(BodyData.TYPE_JSON)) {
                ByteArrayOutputStream byteArrayOutputStreamA = a(inputStream, cVarA, str3);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStreamA.toByteArray());
                try {
                    byteArrayOutputStreamA.close();
                } catch (IOException e) {
                    Log.e("NetTrace-Interceptor", "save interpret response stream, e is ".concat(String.valueOf(e)));
                }
                return byteArrayInputStream;
            }
        }
        cVarA.m = 0L;
        return inputStream;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|(4:32|3|(1:5)(1:36)|30)|6|(1:8)(1:9)|10|(3:11|(1:13)(1:37)|30)|14|34|15|(1:25)|26|30) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.io.ByteArrayOutputStream a(java.io.InputStream r4, com.efs.sdk.net.a.c r5, java.lang.String r6) {
        /*
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r1]
        L9:
            int r2 = r4.read(r1)     // Catch: java.io.IOException -> La3
            if (r2 < 0) goto L14
            r3 = 0
            r0.write(r1, r3, r2)     // Catch: java.io.IOException -> La3
            goto L9
        L14:
            r0.flush()     // Catch: java.io.IOException -> La3
            java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream     // Catch: java.io.IOException -> La3
            byte[] r1 = r0.toByteArray()     // Catch: java.io.IOException -> La3
            r4.<init>(r1)     // Catch: java.io.IOException -> La3
            java.lang.String r1 = "gzip"
            boolean r6 = r1.equals(r6)     // Catch: java.io.IOException -> La3
            if (r6 == 0) goto L38
            java.util.zip.GZIPInputStream r6 = new java.util.zip.GZIPInputStream     // Catch: java.io.IOException -> La3
            r6.<init>(r4)     // Catch: java.io.IOException -> La3
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.io.IOException -> La3
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.io.IOException -> La3
            r1.<init>(r6)     // Catch: java.io.IOException -> La3
            r4.<init>(r1)     // Catch: java.io.IOException -> La3
            goto L43
        L38:
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: java.io.IOException -> La3
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.io.IOException -> La3
            r1.<init>(r4)     // Catch: java.io.IOException -> La3
            r6.<init>(r1)     // Catch: java.io.IOException -> La3
            r4 = r6
        L43:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.io.IOException -> La3
            r6.<init>()     // Catch: java.io.IOException -> La3
        L48:
            java.lang.String r1 = r4.readLine()     // Catch: java.io.IOException -> La3
            if (r1 == 0) goto L63
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> La3
            r2.<init>()     // Catch: java.io.IOException -> La3
            r2.append(r1)     // Catch: java.io.IOException -> La3
            r1 = 10
            r2.append(r1)     // Catch: java.io.IOException -> La3
            java.lang.String r1 = r2.toString()     // Catch: java.io.IOException -> La3
            r6.append(r1)     // Catch: java.io.IOException -> La3
            goto L48
        L63:
            java.lang.String r4 = r6.toString()     // Catch: java.io.IOException -> La3
            com.efs.sdk.net.NetConfigManager r6 = com.efs.sdk.net.NetManager.getNetConfigManager()     // Catch: java.lang.Throwable -> L9a
            boolean r6 = r6.getNetResponseBodyCollectState()     // Catch: java.lang.Throwable -> L9a
            if (r6 == 0) goto L9a
            byte[] r6 = r4.getBytes()     // Catch: java.lang.Throwable -> L9a
            int r6 = r6.length     // Catch: java.lang.Throwable -> L9a
            r1 = 10240(0x2800, float:1.4349E-41)
            if (r6 >= r1) goto L9a
            java.lang.String r6 = r5.j     // Catch: java.lang.Throwable -> L9a
            java.lang.String r1 = "application/json"
            boolean r6 = r6.contains(r1)     // Catch: java.lang.Throwable -> L9a
            if (r6 != 0) goto L98
            java.lang.String r6 = r5.j     // Catch: java.lang.Throwable -> L9a
            java.lang.String r1 = "application/x-www-form-urlencoded"
            boolean r6 = r6.contains(r1)     // Catch: java.lang.Throwable -> L9a
            if (r6 != 0) goto L98
            java.lang.String r6 = r5.j     // Catch: java.lang.Throwable -> L9a
            java.lang.String r1 = "text/plain"
            boolean r6 = r6.contains(r1)     // Catch: java.lang.Throwable -> L9a
            if (r6 == 0) goto L9a
        L98:
            r5.k = r4     // Catch: java.lang.Throwable -> L9a
        L9a:
            byte[] r4 = r4.getBytes()     // Catch: java.io.IOException -> La3
            int r4 = r4.length     // Catch: java.io.IOException -> La3
            long r1 = (long) r4     // Catch: java.io.IOException -> La3
            r5.m = r1     // Catch: java.io.IOException -> La3
            goto Lb3
        La3:
            r4 = move-exception
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r5 = "parse and save body, e is "
            java.lang.String r4 = r5.concat(r4)
            java.lang.String r5 = "NetTrace-Interceptor"
            com.efs.sdk.base.core.util.Log.e(r5, r4)
        Lb3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.efs.sdk.net.a.a.b.a(java.io.InputStream, com.efs.sdk.net.a.c, java.lang.String):java.io.ByteArrayOutputStream");
    }
}
