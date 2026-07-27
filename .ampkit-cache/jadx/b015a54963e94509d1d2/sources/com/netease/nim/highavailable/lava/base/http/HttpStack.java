package com.netease.nim.highavailable.lava.base.http;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import anet.channel.util.HttpConstant;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.platform.comapi.map.MapController;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.netease.nim.highavailable.LogUtils;
import com.netease.nim.highavailable.lava.base.annotation.CalledByNative;
import com.netease.nim.highavailable.lava.base.annotation.Keep;
import com.netease.nim.highavailable.lava.base.http.HttpStack;
import com.netease.nim.highavailable.lava.base.util.ArrayUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class HttpStack {
    private static final int CURLE_COULDNT_CONNECT = 7;
    private static final int CURLE_COULDNT_RESOLVE_HOST = 6;
    private static final int CURLE_SSL_CONNECT_ERROR = 35;
    private static final int CURLE_UNSUPPORTED_PROTOCOL = 1;
    private static final int CURLE_URL_MALFORMAT = 3;
    private static final String TAG = "HttpStack";

    private static void closeQuietly(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    private static void configHttps(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null || !(httpURLConnection instanceof HttpsURLConnection)) {
            return;
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, null, null);
            httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
            httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: he1
                @Override // javax.net.ssl.HostnameVerifier
                public final boolean verify(String str, SSLSession sSLSession) {
                    return HttpStack.lambda$configHttps$0(str, sSLSession);
                }
            });
        } catch (Exception e) {
            LogUtils.e(TAG, "configHttps exception," + e);
        }
    }

    private static HttpURLConnection createConnection(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        return httpURLConnection;
    }

    @Keep
    @CalledByNative
    public static HttpStackResponse doGet(String str, Map<String, String> map, int i, String str2, String str3) {
        return doHttpMethod(str, map, null, i, str2, str3, "GET");
    }

    private static HttpStackResponse doHttpMethod(String str, Map<String, String> map, byte[] bArr, int i, String str2, String str3, String str4) {
        HttpStackResponse httpStackResponse;
        URL url;
        int responseCode;
        String str5;
        HttpsURLConnection httpsURLConnection = null;
        if (str == null || str.isEmpty() || str3 == null || str3.isEmpty()) {
            LogUtils.e(TAG, "illegal argument, path:" + str + ", ip:" + str2 + ", host:" + str3);
            return null;
        }
        try {
            url = new URL(str);
        } catch (Throwable th) {
            th = th;
        }
        if (!"https".equals(url.getProtocol())) {
            LogUtils.e(TAG, "doPost failed, " + url.getProtocol() + " is not https");
            return null;
        }
        if (str2 != null && !str2.isEmpty()) {
            URI uri = url.toURI();
            URL url2 = new URI(uri.getScheme(), uri.getUserInfo(), str2, url.getPort(), uri.getPath(), uri.getQuery(), uri.getFragment()).toURL();
            LogUtils.d(TAG, "oldURL = " + url + ", newURL = " + url2);
        }
        final HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
        try {
            httpsURLConnection2.setRequestProperty("Host", str3);
            httpsURLConnection2.setRequestMethod(str4);
            httpsURLConnection2.setConnectTimeout(i);
            httpsURLConnection2.setReadTimeout(i);
            httpsURLConnection2.setUseCaches(false);
            httpsURLConnection2.setDoInput(true);
            httpsURLConnection2.setInstanceFollowRedirects(false);
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    httpsURLConnection2.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            httpsURLConnection2.setSSLSocketFactory(new TlsSniSocketFactory(httpsURLConnection2));
            httpsURLConnection2.setHostnameVerifier(new HostnameVerifier() { // from class: com.netease.nim.highavailable.lava.base.http.HttpStack.1
                @Override // javax.net.ssl.HostnameVerifier
                @SuppressLint({"BadHostnameVerifier"})
                public boolean verify(String str6, SSLSession sSLSession) {
                    String requestProperty = httpsURLConnection2.getRequestProperty("Host");
                    if (requestProperty == null) {
                        requestProperty = httpsURLConnection2.getURL().getHost();
                    }
                    boolean zVerify = HttpsURLConnection.getDefaultHostnameVerifier().verify(requestProperty, sSLSession);
                    if (!zVerify) {
                        LogUtils.w(HttpStack.TAG, "host name verify failed");
                    }
                    return zVerify;
                }
            });
            if (!ArrayUtils.isEmpty(bArr)) {
                httpsURLConnection2.setDoOutput(true);
                OutputStream outputStream = httpsURLConnection2.getOutputStream();
                if (map != null && "gzip".equals(map.get("Content-Encoding"))) {
                    outputStream = new GZIPOutputStream(new BufferedOutputStream(outputStream));
                }
                outputStream.write(bArr);
                outputStream.flush();
                closeQuietly(outputStream);
            }
            responseCode = httpsURLConnection2.getResponseCode();
        } catch (Throwable th2) {
            th = th2;
            httpsURLConnection = httpsURLConnection2;
            try {
                LogUtils.e(TAG, "doHttpMethod exception," + th);
                httpStackResponse = getHttpStackResponse(headersToString(map), th);
            } finally {
                if (httpsURLConnection != null) {
                    httpsURLConnection.disconnect();
                }
            }
        }
        if (!needRedirect(responseCode)) {
            long lastModified = httpsURLConnection2.getLastModified();
            String fully = readFully(httpsURLConnection2.getInputStream());
            httpStackResponse = new HttpStackResponse();
            httpStackResponse.code = responseCode;
            httpStackResponse.result = fully;
            httpStackResponse.lastModified = lastModified;
            httpStackResponse.headers = headersToString(httpsURLConnection2);
            httpsURLConnection2.disconnect();
            LogUtils.d(TAG, "doHttpMethod: response:" + httpStackResponse);
            return httpStackResponse;
        }
        String headerField = httpsURLConnection2.getHeaderField("Location");
        if (headerField == null) {
            headerField = httpsURLConnection2.getHeaderField(MapController.LOCATION_LAYER_TAG);
        }
        if (headerField.startsWith("http://") || headerField.startsWith("https://")) {
            str5 = headerField;
        } else {
            URL url3 = new URL(str);
            str5 = url3.getProtocol() + HttpConstant.SCHEME_SPLIT + url3.getHost() + headerField;
        }
        HttpStackResponse httpStackResponseDoPost = doPost(str5, map, bArr, i, null, str3);
        httpsURLConnection2.disconnect();
        return httpStackResponseDoPost;
    }

    @Keep
    @CalledByNative
    public static HttpStackResponse doPost(String str) {
        return doPost(str, null, null, 3000);
    }

    @Keep
    @CalledByNative
    public static HttpStackResponse doPostHeaders(String str, HttpHeaderPair[] httpHeaderPairArr, byte[] bArr, int i) {
        HashMap map = new HashMap();
        for (HttpHeaderPair httpHeaderPair : httpHeaderPairArr) {
            map.put(httpHeaderPair.getKey(), httpHeaderPair.getValue());
        }
        return doPost(str, map, bArr, i);
    }

    @NonNull
    private static HttpStackResponse getHttpStackResponse(String str, Throwable th) {
        String message = th.getMessage();
        int i = th instanceof SocketTimeoutException ? TTAdConstant.INTERACTION_TYPE_CODE : th instanceof FileNotFoundException ? 404 : th instanceof ConnectException ? 7 : th instanceof MalformedURLException ? 3 : th instanceof UnknownHostException ? 6 : th instanceof SSLException ? 35 : (message == null || !message.contains("Cleartext HTTP traffic")) ? -1 : 1;
        HttpStackResponse httpStackResponse = new HttpStackResponse();
        httpStackResponse.code = i;
        String string = th.toString();
        httpStackResponse.result = string;
        httpStackResponse.headers = str;
        if (string.isEmpty()) {
            httpStackResponse.result = message;
        }
        return httpStackResponse;
    }

    private static String headersToString(Map<String, String> map) {
        if (map == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key == null) {
                    key = "httpversion";
                }
                jSONObject.put(key, value);
            }
        } catch (Throwable th) {
            LogUtils.e(TAG, "headersToString1 exception," + th);
        }
        return jSONObject.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$configHttps$0(String str, SSLSession sSLSession) {
        return !TextUtils.isEmpty(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037 A[Catch: all -> 0x0096, TryCatch #2 {all -> 0x0096, blocks: (B:7:0x001e, B:9:0x002c, B:11:0x003c, B:10:0x0037), top: B:52:0x001e }] */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HttpStackResponse multipartPost(String str, String str2, String str3, Map<String, String> map, MultipartWriter multipartWriter) {
        PrintWriter printWriter;
        HttpURLConnection httpURLConnection;
        HttpStackResponse httpStackResponse;
        OutputStream outputStream = null;
        PrintWriter printWriter2 = null;
        outputStream = null;
        try {
            HttpURLConnection httpURLConnectionOpenConnection = openConnection(new URL(str), "POST", map, 3000);
            try {
                httpURLConnectionOpenConnection.setDoOutput(true);
                OutputStream outputStream2 = httpURLConnectionOpenConnection.getOutputStream();
                if (map != null) {
                    try {
                        PrintWriter printWriter3 = "gzip".equals(map.get("Content-Encoding")) ? new PrintWriter(new GZIPOutputStream(outputStream2)) : new PrintWriter(outputStream2);
                        printWriter2 = printWriter3;
                        multipartWriter.addPart(printWriter2, outputStream2);
                        printWriter2.append((CharSequence) str3);
                        printWriter2.append(HttpClient.ENDFLAG).append((CharSequence) str2).append(HttpClient.ENDFLAG).append((CharSequence) str3);
                        printWriter2.flush();
                        int responseCode = httpURLConnectionOpenConnection.getResponseCode();
                        long lastModified = httpURLConnectionOpenConnection.getLastModified();
                        String fully = readFully(httpURLConnectionOpenConnection.getInputStream());
                        httpStackResponse = new HttpStackResponse();
                        httpStackResponse.code = responseCode;
                        httpStackResponse.result = fully;
                        httpStackResponse.lastModified = lastModified;
                        httpStackResponse.headers = headersToString(httpURLConnectionOpenConnection);
                        printWriter2.close();
                        if (outputStream2 != null) {
                            try {
                                outputStream2.close();
                            } catch (Throwable th) {
                                LogUtils.e(TAG, "multipartPost outputStream.close exception," + th);
                            }
                        }
                        httpURLConnectionOpenConnection.disconnect();
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnection = httpURLConnectionOpenConnection;
                        printWriter = printWriter2;
                        outputStream = outputStream2;
                        try {
                            LogUtils.e(TAG, "multipartPost exception," + th);
                            httpStackResponse = getHttpStackResponse(headersToString(map), th);
                            if (printWriter != null) {
                                printWriter.close();
                            }
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (Throwable th3) {
                                    LogUtils.e(TAG, "multipartPost outputStream.close exception," + th3);
                                }
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = httpURLConnectionOpenConnection;
                printWriter = null;
            }
        } catch (Throwable th5) {
            th = th5;
            printWriter = null;
            httpURLConnection = null;
        }
        LogUtils.d(TAG, "multipartPost: response:" + httpStackResponse);
        return httpStackResponse;
    }

    private static boolean needRedirect(int i) {
        return i >= 300 && i < 400;
    }

    private static HttpURLConnection openConnection(URL url, String str, Map<String, String> map, byte[] bArr, int i) throws IOException {
        HttpURLConnection httpURLConnectionCreateConnection = createConnection(url);
        httpURLConnectionCreateConnection.setRequestMethod(str);
        httpURLConnectionCreateConnection.setConnectTimeout(i);
        httpURLConnectionCreateConnection.setReadTimeout(i);
        httpURLConnectionCreateConnection.setUseCaches(false);
        httpURLConnectionCreateConnection.setDoInput(true);
        configHttps(httpURLConnectionCreateConnection);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionCreateConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        if (!ArrayUtils.isEmpty(bArr)) {
            httpURLConnectionCreateConnection.setDoOutput(true);
            OutputStream outputStream = httpURLConnectionCreateConnection.getOutputStream();
            if (map != null && "gzip".equals(map.get("Content-Encoding"))) {
                outputStream = new GZIPOutputStream(new BufferedOutputStream(outputStream));
            }
            outputStream.write(bArr);
            outputStream.flush();
            closeQuietly(outputStream);
        }
        return httpURLConnectionCreateConnection;
    }

    private static String readFully(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            return "";
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = bufferedInputStream2.read(bArr);
                    if (i < 0) {
                        String string = byteArrayOutputStream.toString();
                        closeQuietly(bufferedInputStream2);
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                th = th;
                bufferedInputStream = bufferedInputStream2;
                closeQuietly(bufferedInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Keep
    @CalledByNative
    public static HttpStackResponse doPost(String str, int i) {
        return doPost(str, null, null, i);
    }

    @Keep
    @CalledByNative
    public static HttpStackResponse doPost(String str, Map<String, String> map, byte[] bArr, int i, String str2, String str3) {
        return doHttpMethod(str, map, bArr, i, str2, str3, "POST");
    }

    @Keep
    @CalledByNative
    public static HttpStackResponse doPost(String str, Map<String, String> map, byte[] bArr, int i) {
        HttpStackResponse httpStackResponse;
        HttpURLConnection httpURLConnectionOpenConnection = null;
        try {
            httpURLConnectionOpenConnection = openConnection(new URL(str), "POST", map, bArr, i);
            int responseCode = httpURLConnectionOpenConnection.getResponseCode();
            long lastModified = httpURLConnectionOpenConnection.getLastModified();
            String fully = readFully(httpURLConnectionOpenConnection.getInputStream());
            httpStackResponse = new HttpStackResponse();
            httpStackResponse.code = responseCode;
            httpStackResponse.result = fully;
            httpStackResponse.lastModified = lastModified;
            httpStackResponse.headers = headersToString(httpURLConnectionOpenConnection);
        } catch (Throwable th) {
            try {
                httpStackResponse = getHttpStackResponse(headersToString(map), th);
                if (httpURLConnectionOpenConnection != null) {
                }
                LogUtils.d(TAG, "doPost: response:" + httpStackResponse);
                return httpStackResponse;
            } catch (Throwable th2) {
                if (httpURLConnectionOpenConnection != null) {
                    httpURLConnectionOpenConnection.disconnect();
                }
                throw th2;
            }
        }
        httpURLConnectionOpenConnection.disconnect();
        LogUtils.d(TAG, "doPost: response:" + httpStackResponse);
        return httpStackResponse;
    }

    private static String headersToString(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : httpURLConnection.getHeaderFields().keySet()) {
                String headerField = httpURLConnection.getHeaderField(str);
                if (str == null) {
                    str = "httpversion";
                }
                jSONObject.put(str, headerField);
            }
        } catch (Throwable th) {
            LogUtils.e(TAG, "headersToString2 exception," + th);
        }
        return jSONObject.toString();
    }

    private static HttpURLConnection openConnection(URL url, String str, Map<String, String> map, int i) throws IOException {
        HttpURLConnection httpURLConnectionCreateConnection = createConnection(url);
        httpURLConnectionCreateConnection.setRequestMethod(str);
        httpURLConnectionCreateConnection.setConnectTimeout(i);
        httpURLConnectionCreateConnection.setReadTimeout(i);
        httpURLConnectionCreateConnection.setUseCaches(false);
        httpURLConnectionCreateConnection.setDoInput(true);
        configHttps(httpURLConnectionCreateConnection);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionCreateConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        return httpURLConnectionCreateConnection;
    }
}
