package com.netease.nimlib.net.a.c;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;
import com.netease.nimlib.o.w;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static String a(String str, Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return str;
        }
        try {
            StringBuilder sb = new StringBuilder(str);
            sb.append("?");
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb.append(entry.getValue());
                sb.append("&");
            }
            return sb.toString().substring(0, r3.length() - 1);
        } catch (Throwable th) {
            th.printStackTrace();
            return str;
        }
    }

    public static void b(InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        try {
            inputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Nullable
    public static String b(String str) {
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            if (allByName != null && allByName.length != 0) {
                String hostAddress = null;
                for (InetAddress inetAddress : allByName) {
                    if (inetAddress instanceof Inet6Address) {
                        return ((Inet6Address) inetAddress).getHostAddress();
                    }
                    if (w.a((CharSequence) hostAddress)) {
                        hostAddress = inetAddress.getHostAddress();
                    }
                }
                return hostAddress;
            }
            return null;
        } catch (UnknownHostException unused) {
            com.netease.nimlib.log.c.b.a.d("HttpUtils", "failed to resolveDnsToIpv6");
            return null;
        }
    }

    public static boolean a(HttpURLConnection httpURLConnection) {
        return httpURLConnection != null && (httpURLConnection instanceof HttpsURLConnection);
    }

    public static HttpURLConnection a(String str, String str2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(str2);
        return httpURLConnection;
    }

    public static void a(HttpURLConnection httpURLConnection, String str, int i, int i2, String str2) {
        a(httpURLConnection, str, i, i2, str2, "");
    }

    public static void a(HttpURLConnection httpURLConnection, String str, int i, int i2, String str2, String str3) {
        httpURLConnection.setRequestProperty("User-Agent", str);
        if (!TextUtils.isEmpty(str3)) {
            httpURLConnection.setRequestProperty("Host", str3);
        }
        httpURLConnection.setReadTimeout(i2);
        httpURLConnection.setConnectTimeout(i);
        httpURLConnection.setUseCaches(false);
        if ("POST".equals(httpURLConnection.getRequestMethod())) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
        }
    }

    public static void a(HttpURLConnection httpURLConnection, int i) {
        if ("POST".equals(httpURLConnection.getRequestMethod())) {
            if (i <= 0) {
                httpURLConnection.setChunkedStreamingMode(0);
            } else {
                httpURLConnection.setFixedLengthStreamingMode(i);
            }
        }
    }

    public static void a(HttpURLConnection httpURLConnection, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        httpURLConnection.addRequestProperty(str, str2);
    }

    public static void a(HttpURLConnection httpURLConnection, Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (String str : map.keySet()) {
            a(httpURLConnection, str, map.get(str));
        }
    }

    public static void a(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        OutputStream dataOutputStream;
        OutputStream outputStream = httpURLConnection.getOutputStream();
        if ("gzip".equals(httpURLConnection.getRequestProperty("Content-Encoding"))) {
            dataOutputStream = new GZIPOutputStream(new BufferedOutputStream(outputStream));
        } else {
            dataOutputStream = new DataOutputStream(outputStream);
        }
        try {
            dataOutputStream.write(bArr);
            dataOutputStream.flush();
        } finally {
            a(dataOutputStream);
        }
    }

    public static String a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    return new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                }
            }
        } finally {
            b(inputStream);
            a(byteArrayOutputStream);
        }
    }

    public static void a(OutputStream outputStream) {
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static boolean a(String str) {
        InetAddress byName;
        try {
            String host = new URL(str).getHost();
            if (TextUtils.isEmpty(host) || (byName = InetAddress.getByName(host)) == null) {
                return false;
            }
            String hostAddress = byName.getHostAddress();
            if (TextUtils.isEmpty(hostAddress)) {
                return false;
            }
            return host.equals(hostAddress);
        } catch (MalformedURLException | UnknownHostException unused) {
            return false;
        }
    }
}
