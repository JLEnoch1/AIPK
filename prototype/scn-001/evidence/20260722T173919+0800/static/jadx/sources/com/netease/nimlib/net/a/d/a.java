package com.netease.nimlib.net.a.d;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.c;
import com.netease.nimlib.n.b.g;
import com.netease.nimlib.n.b.j;
import com.netease.nimlib.n.e;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.misc.model.LogDesensitizationConfig;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: com.netease.nimlib.net.a.d.a$a, reason: collision with other inner class name */
    public static class C0564a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15751a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Throwable f15752b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f15753c = null;
        public String d = "";
    }

    public static C0564a<String> a(String str, Map<String, String> map, Object obj) {
        return a(str, map, (Integer) null, obj);
    }

    @NonNull
    public static <T> C0564a<String> b(String str, Map<String, String> map, T t) {
        return a(str, map, t, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> HttpURLConnection c(String str, Map<String, String> map, T t) throws IOException {
        HttpURLConnection httpURLConnectionA = com.netease.nimlib.net.a.c.b.a(str, "POST");
        byte[] bytes = null;
        a(httpURLConnectionA, (Integer) null);
        a(httpURLConnectionA, map);
        a(httpURLConnectionA, t);
        if (t instanceof String) {
            bytes = ((String) t).getBytes("UTF-8");
        } else if (t instanceof byte[]) {
            bytes = (byte[]) t;
        } else if ((t instanceof JSONObject) || (t instanceof JSONArray)) {
            bytes = t.toString().getBytes("UTF-8");
        }
        com.netease.nimlib.net.a.c.b.a(httpURLConnectionA, bytes);
        return httpURLConnectionA;
    }

    /* JADX WARN: Type inference failed for: r14v12, types: [T, java.lang.String] */
    public static C0564a<String> a(String str, Map<String, String> map, Integer num, Object obj) {
        String str2;
        HttpURLConnection httpURLConnectionA;
        LogDesensitizationConfig logDesensitizationConfig = c.f().logDesensitizationConfig;
        com.netease.nimlib.log.c.b.a.c("nim_http", "http get url=" + com.netease.nimlib.log.b.a.a(str, logDesensitizationConfig));
        C0564a<String> c0564a = new C0564a<>();
        String strA = a(str);
        e.a(strA, a(obj));
        HttpURLConnection httpURLConnection = null;
        string = null;
        string = null;
        String string = null;
        try {
            httpURLConnectionA = a(str, map, num);
        } catch (Throwable th) {
            th = th;
            str2 = null;
        }
        try {
            try {
                Map<String, List<String>> requestProperties = httpURLConnectionA.getRequestProperties();
                if (requestProperties != null) {
                    Set<String> setKeySet = requestProperties.keySet();
                    JSONObject jSONObject = new JSONObject();
                    for (String str3 : setKeySet) {
                        String requestProperty = httpURLConnectionA.getRequestProperty(str3);
                        if (str3 == null) {
                            str3 = "";
                        }
                        jSONObject.put(str3, requestProperty);
                    }
                    string = jSONObject.toString();
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            int responseCode = httpURLConnectionA.getResponseCode();
            c0564a.f15751a = responseCode;
            if (responseCode == 200) {
                c0564a.f15753c = com.netease.nimlib.net.a.c.b.a(TextUtils.equals("gzip", httpURLConnectionA.getContentEncoding()) ? new GZIPInputStream(httpURLConnectionA.getInputStream()) : httpURLConnectionA.getInputStream());
                e.a(strA);
                com.netease.nimlib.log.c.b.a.c("nim_http", "http get success, url=" + str);
            } else {
                e.a(strA, j.kGet, str, responseCode, string, null, "HttpClientWrapper#get failed");
                com.netease.nimlib.log.c.b.a.f("nim_http", "http get failed, code=" + responseCode + ", url=" + com.netease.nimlib.log.b.a.a(str, logDesensitizationConfig));
            }
            httpURLConnectionA.disconnect();
        } catch (Throwable th3) {
            th = th3;
            str2 = string;
            httpURLConnection = httpURLConnectionA;
            try {
                c0564a.f15752b = th;
                com.netease.nimlib.log.c.b.a.f("nim_http", "http get error, e=" + th.getMessage() + ", url=" + com.netease.nimlib.log.b.a.a(str, logDesensitizationConfig));
                j jVar = j.kGet;
                StringBuilder sb = new StringBuilder();
                sb.append("HttpClientWrapper#get exception = ");
                sb.append(th);
                e.a(strA, jVar, str, 0, str2, null, sb.toString());
            } finally {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            }
        }
        return c0564a;
    }

    @NonNull
    private static String a(String str) {
        return (str == null || !str.startsWith("https://statistic.live.126.net/")) ? w.b() : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static <T> C0564a<String> a(String str, Map<String, String> map, T t, Object obj) {
        String str2;
        InputStream inputStream;
        LogDesensitizationConfig logDesensitizationConfig = c.f().logDesensitizationConfig;
        com.netease.nimlib.log.c.b.a.c("nim_http", "http post url=" + com.netease.nimlib.log.b.a.a(str, logDesensitizationConfig));
        C0564a<String> c0564a = new C0564a<>();
        String strA = a(str);
        e.a(strA, a(obj));
        HttpURLConnection httpURLConnection = null;
        string = null;
        string = null;
        string = null;
        String string = null;
        try {
            HttpURLConnection httpURLConnectionC = c(str, map, t);
            try {
                if (map != null) {
                    try {
                        string = new JSONObject(map).toString();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                int responseCode = httpURLConnectionC.getResponseCode();
                c0564a.f15751a = responseCode;
                c0564a.d = httpURLConnectionC.getHeaderField(Headers.KEY_DATE);
                if (responseCode == 200) {
                    if (TextUtils.equals("gzip", httpURLConnectionC.getContentEncoding())) {
                        inputStream = new GZIPInputStream(httpURLConnectionC.getInputStream());
                    } else {
                        inputStream = httpURLConnectionC.getInputStream();
                    }
                    c0564a.f15753c = (T) com.netease.nimlib.net.a.c.b.a(inputStream);
                    com.netease.nimlib.log.c.b.a.c("nim_http", "http post success, url=" + com.netease.nimlib.log.b.a.a(str, logDesensitizationConfig));
                    e.a(strA);
                } else {
                    com.netease.nimlib.log.c.b.a.f("nim_http", "http post failed, code=" + responseCode + ", url=" + com.netease.nimlib.log.b.a.a(str, logDesensitizationConfig));
                    e.a(strA, j.kPost, str, responseCode, string, null, "HttpClientWrapper#post failed");
                }
                httpURLConnectionC.disconnect();
            } catch (Throwable th2) {
                th = th2;
                str2 = string;
                httpURLConnection = httpURLConnectionC;
                try {
                    c0564a.f15752b = th;
                    com.netease.nimlib.log.c.b.a.f("nim_http", "http post error, e=" + th.getMessage() + ", url=" + com.netease.nimlib.log.b.a.a(str, logDesensitizationConfig));
                    j jVar = j.kPost;
                    StringBuilder sb = new StringBuilder();
                    sb.append("HttpClientWrapper#post exception = ");
                    sb.append(th);
                    e.a(strA, jVar, str, 0, str2, null, sb.toString());
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            str2 = null;
        }
        return c0564a;
    }

    @NonNull
    private static g a(Object obj) {
        return obj instanceof g ? (g) obj : g.UNKNOWN;
    }

    private static HttpURLConnection a(String str, Map<String, String> map, Integer num) throws IOException {
        HttpURLConnection httpURLConnectionA = com.netease.nimlib.net.a.c.b.a(str, "GET");
        a(httpURLConnectionA, num);
        a(httpURLConnectionA, map);
        return httpURLConnectionA;
    }

    private static void a(HttpURLConnection httpURLConnection, Integer num) {
        int iIntValue = num == null ? 30000 : num.intValue();
        com.netease.nimlib.net.a.c.b.a(httpURLConnection, "NIM-Android-SDK-V10.2.6-beta", iIntValue, iIntValue, null);
    }

    private static void a(HttpURLConnection httpURLConnection, Map<String, String> map) {
        httpURLConnection.setRequestProperty("charset", "UTF-8");
        com.netease.nimlib.net.a.c.b.a(httpURLConnection, map);
    }

    private static <T> void a(HttpURLConnection httpURLConnection, T t) {
        if ((t instanceof JSONObject) || (t instanceof JSONArray)) {
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
        }
    }
}
