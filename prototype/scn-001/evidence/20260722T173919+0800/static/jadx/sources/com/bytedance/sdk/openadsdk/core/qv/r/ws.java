package com.bytedance.sdk.openadsdk.core.qv.r;

import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes3.dex */
public class ws {

    public static class j {
        public int cw;
        public InputStream j;
        public HttpURLConnection r;
        public Map<String, String> xt;

        public j(InputStream inputStream, Map<String, String> map, int i, HttpURLConnection httpURLConnection) {
            this.j = inputStream;
            this.xt = map;
            this.cw = i;
            this.r = httpURLConnection;
        }
    }

    public static HttpURLConnection j(String str, Map<String, String> map) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        } catch (Exception unused) {
        }
        try {
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestProperty("accept", "*/*");
            httpURLConnection.setRequestProperty("connection", "Keep-Alive");
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            return ((responseCode < 200 || responseCode >= 300) && responseCode >= 300 && responseCode < 400) ? j(httpURLConnection.getHeaderField("Location"), map) : httpURLConnection;
        } catch (Exception unused2) {
            httpURLConnection2 = httpURLConnection;
            return httpURLConnection2;
        }
    }

    public static Map<String, String> j(HttpURLConnection httpURLConnection) {
        HashMap map = new HashMap();
        int size = httpURLConnection.getHeaderFields().size();
        for (int i = 0; i < size; i++) {
            map.put(httpURLConnection.getHeaderFieldKey(i), httpURLConnection.getHeaderField(i));
        }
        return map;
    }

    public static j j(String str, List<com.ss.android.socialbase.downloader.ae.up> list) throws IOException {
        int responseCode;
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            for (com.ss.android.socialbase.downloader.ae.up upVar : list) {
                map.put(upVar.j(), upVar.xt());
            }
        }
        HttpURLConnection httpURLConnectionJ = j(str, map);
        if (httpURLConnectionJ == null || (responseCode = httpURLConnectionJ.getResponseCode()) < 200 || responseCode >= 300) {
            return null;
        }
        Map<String, String> mapJ = j(httpURLConnectionJ);
        InputStream inputStream = httpURLConnectionJ.getInputStream();
        String contentEncoding = httpURLConnectionJ.getContentEncoding();
        if (!TextUtils.isEmpty(contentEncoding) && contentEncoding.contains("gzip")) {
            inputStream = new GZIPInputStream(inputStream);
        }
        return new j(inputStream, mapJ, responseCode, httpURLConnectionJ);
    }
}
