package com.alibaba.sdk.android.ams.common.util;

import android.content.Context;
import android.util.Base64;
import com.alibaba.sdk.android.ams.common.logger.AmsLogger;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AmsLogger f3306a = AmsLogger.getLogger("MPS:httpClient");

    /* JADX INFO: renamed from: com.alibaba.sdk.android.ams.common.util.a$a, reason: collision with other inner class name */
    private static class C0038a extends IOException {
        public C0038a(IOException iOException, int i) {
            super(iOException.getMessage() + " code " + i, iOException);
        }
    }

    public static HttpURLConnection a(String str, Map<String, String> map, String str2) {
        return "POST".equals(str2) ? a(str, map, str2, 0, null) : a(str, map, str2, 0);
    }

    @Deprecated
    private static HttpURLConnection a(String str, Map<String, String> map, String str2, int i) throws IOException {
        if (i >= 3) {
            throw new C0038a(new IOException("redirectCount > 3"), 300);
        }
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getValue() == null) {
                    f3306a.w("skip empty entry " + entry.getKey());
                } else {
                    sb.append(entry.getKey());
                    sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                    sb.append(URLEncoder.encode(entry.getValue(), "utf-8"));
                    sb.append("&");
                }
            }
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str + "?" + ((Object) sb)).openConnection();
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod(str2 == null ? "GET" : str2);
        httpURLConnection.setReadTimeout(6000);
        httpURLConnection.setConnectTimeout(6000);
        httpURLConnection.connect();
        try {
            int responseCode = httpURLConnection.getResponseCode();
            f3306a.d("responseCode: " + responseCode);
            return (responseCode != 200 && responseCode / 3 == 100) ? a(httpURLConnection.getHeaderField("Location"), map, str2, i) : httpURLConnection;
        } catch (IOException e) {
            f3306a.d("openConnection: ", e);
            throw new C0038a(e, httpURLConnection.getResponseCode());
        }
    }

    private static HttpURLConnection a(String str, Map<String, String> map, String str2, int i, Context context) throws IOException {
        if (i >= 3) {
            throw new C0038a(new IOException("redirectCount > 3"), 300);
        }
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getValue() == null) {
                    f3306a.w("skip empty entry " + entry.getKey());
                } else {
                    sb.append(entry.getKey());
                    sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                    sb.append(Base64.encodeToString(entry.getValue().getBytes(), 8));
                    sb.append("&");
                }
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setReadTimeout(6000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setConnectTimeout(6000);
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(sb.toString().getBytes("UTF-8"));
        outputStream.flush();
        outputStream.close();
        try {
            int responseCode = httpURLConnection.getResponseCode();
            f3306a.d("responseCode: " + responseCode);
            return (responseCode != 200 && responseCode / 3 == 100) ? a(httpURLConnection.getHeaderField("Location"), map, str2, i, context) : httpURLConnection;
        } catch (IOException e) {
            f3306a.d("openConnection: ", e);
            throw new C0038a(e, httpURLConnection.getResponseCode());
        }
    }
}
