package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import android.os.SystemClock;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes4.dex */
public class h extends b implements Callable<e> {
    private static final String i = "h";

    public h(String str, int i2, a aVar, Context context, String str2, GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.c cVar) {
        super(str, i2, aVar, context, str2, grsBaseInfo, cVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public e call() {
        long j;
        long jCurrentTimeMillis;
        String str = i;
        Logger.i(str, "Post call execute");
        long jCurrentTimeMillis2 = 0;
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                jCurrentTimeMillis2 = System.currentTimeMillis();
                HttpsURLConnection httpsURLConnectionA = com.huawei.hms.framework.network.grs.h.f.a.a(c(), b(), e());
                byte[] bArr = null;
                InputStream inputStream = null;
                if (httpsURLConnectionA == null) {
                    Logger.w(str, "create HttpsURLConnection instance by url return null.");
                    return null;
                }
                httpsURLConnectionA.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                httpsURLConnectionA.setRequestMethod("POST");
                httpsURLConnectionA.setDoOutput(true);
                httpsURLConnectionA.setDoInput(true);
                httpsURLConnectionA.connect();
                OutputStream outputStream = httpsURLConnectionA.getOutputStream();
                outputStream.write(f().a("services", "").getBytes("UTF-8"));
                outputStream.close();
                int responseCode = httpsURLConnectionA.getResponseCode();
                if (responseCode == 200) {
                    try {
                        inputStream = httpsURLConnectionA.getInputStream();
                        byte[] byteArray = IoUtils.toByteArray(inputStream);
                        IoUtils.closeSecure(inputStream);
                        bArr = byteArray;
                    } catch (Throwable th) {
                        IoUtils.closeSecure(inputStream);
                        throw th;
                    }
                }
                Map<String, List<String>> headerFields = httpsURLConnectionA.getHeaderFields();
                httpsURLConnectionA.disconnect();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                jCurrentTimeMillis = System.currentTimeMillis();
                this.f12254a = new e(responseCode, headerFields, bArr == null ? new byte[0] : bArr, jElapsedRealtime2 - jElapsedRealtime);
            } catch (IOException e) {
                e = e;
                long j2 = jCurrentTimeMillis2;
                jCurrentTimeMillis2 = jElapsedRealtime;
                j = j2;
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                jCurrentTimeMillis = System.currentTimeMillis();
                Logger.w(i, "RequestCallableV2 run task catch IOException", e);
                this.f12254a = new e(e, jElapsedRealtime3 - jCurrentTimeMillis2);
                jCurrentTimeMillis2 = j;
            }
        } catch (IOException e2) {
            e = e2;
            j = 0;
        }
        this.f12254a.a(c());
        this.f12254a.a(d());
        this.f12254a.b(jCurrentTimeMillis2);
        this.f12254a.a(jCurrentTimeMillis);
        if (a() != null) {
            a().a(this.f12254a);
        }
        return this.f12254a;
    }
}
