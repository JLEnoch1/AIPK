package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import android.os.SystemClock;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes4.dex */
public class g extends b implements Callable<e> {
    private static final String i = "g";

    public g(String str, int i2, a aVar, Context context, String str2, GrsBaseInfo grsBaseInfo) {
        super(str, i2, aVar, context, str2, grsBaseInfo, null);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public e call() {
        long j;
        long jCurrentTimeMillis;
        long jElapsedRealtime;
        String str = i;
        Logger.i(str, "Get call execute");
        long jCurrentTimeMillis2 = 0;
        try {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } catch (IOException e) {
            e = e;
            j = 0;
        }
        try {
            jCurrentTimeMillis2 = System.currentTimeMillis();
            HttpsURLConnection httpsURLConnectionA = com.huawei.hms.framework.network.grs.h.f.a.a(c(), b(), e());
            byte[] bArr = null;
            InputStream inputStream = null;
            if (httpsURLConnectionA == null) {
                Logger.w(str, "create HttpsURLConnection instance by url return null.");
                return null;
            }
            httpsURLConnectionA.setRequestMethod("GET");
            httpsURLConnectionA.connect();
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
        } catch (IOException e2) {
            e = e2;
            long j2 = jCurrentTimeMillis2;
            jCurrentTimeMillis2 = jElapsedRealtime;
            j = j2;
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            jCurrentTimeMillis = System.currentTimeMillis();
            Logger.w(i, "RequestCallable run task catch IOException", e);
            this.f12254a = new e(e, jElapsedRealtime3 - jCurrentTimeMillis2);
            jCurrentTimeMillis2 = j;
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
