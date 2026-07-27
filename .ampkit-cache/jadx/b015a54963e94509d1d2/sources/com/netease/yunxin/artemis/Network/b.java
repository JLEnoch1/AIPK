package com.netease.yunxin.artemis.Network;

import android.content.Context;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static b f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f17585a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17587c = AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;
    private int d = AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;
    private boolean e = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, String> f17586b = new LinkedHashMap();

    private b() {
    }

    public static b a() {
        if (f == null) {
            f = new b();
        }
        return f;
    }

    public final void b(String str, c cVar, a aVar, HashMap<String, String> map) {
        a(str, HttpRequestMethod.POST, cVar, aVar, map);
    }

    private void a(String str, HttpRequestMethod httpRequestMethod, c cVar, a aVar, HashMap<String, String> map) {
        if (cVar == null) {
            cVar = new c();
        }
        if (httpRequestMethod != HttpRequestMethod.POST && httpRequestMethod != HttpRequestMethod.PUT && cVar.f17589b.size() > 0) {
            str = str + "?" + cVar.a();
        }
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection2.setConnectTimeout(this.f17587c);
                httpURLConnection2.setReadTimeout(this.d);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.setInstanceFollowRedirects(this.e);
                httpURLConnection2.setRequestMethod(httpRequestMethod.toString());
                httpURLConnection2.setDoInput(true);
                for (Map.Entry<String, String> entry : this.f17586b.entrySet()) {
                    httpURLConnection2.setRequestProperty(entry.getKey(), entry.getValue());
                }
                aVar.onStart(httpURLConnection2);
                if (map != null) {
                    for (Map.Entry<String, String> entry2 : map.entrySet()) {
                        httpURLConnection2.setRequestProperty(entry2.getKey(), entry2.getValue());
                    }
                }
                if (httpRequestMethod == HttpRequestMethod.POST) {
                    httpURLConnection2.setDoOutput(true);
                    byte[] bytes = cVar.f17590c;
                    if (bytes == null) {
                        bytes = cVar.b().getBytes();
                    }
                    httpURLConnection2.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection2.setFixedLengthStreamingMode(bytes.length);
                    OutputStream outputStream = httpURLConnection2.getOutputStream();
                    try {
                        outputStream.write(bytes);
                        outputStream.close();
                    } finally {
                    }
                }
                aVar.a(httpURLConnection2);
                httpURLConnection2.disconnect();
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                try {
                    aVar.onException(th);
                    if (httpURLConnection == null) {
                        return;
                    } else {
                        httpURLConnection.disconnect();
                    }
                } catch (Throwable th2) {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        aVar.onFinish();
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        aVar.onFinish();
    }

    public final void a(String str, c cVar, a aVar, HashMap<String, String> map) {
        a(str, HttpRequestMethod.GET, cVar, aVar, map);
    }
}
