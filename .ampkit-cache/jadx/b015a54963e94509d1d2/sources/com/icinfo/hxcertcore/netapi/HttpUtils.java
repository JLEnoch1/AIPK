package com.icinfo.hxcertcore.netapi;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.baidu.mapapi.http.HttpClient;
import com.icinfo.hxcertcore.utils.LogUtil;
import com.umeng.analytics.pro.bt;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.cert.X509Certificate;
import java.util.UUID;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes4.dex */
public class HttpUtils {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TrustManager[] f12948b = {new X509TrustManager() { // from class: com.icinfo.hxcertcore.netapi.HttpUtils.5
        @Override // javax.net.ssl.X509TrustManager
        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HostnameVerifier f12949c = new HostnameVerifier() { // from class: com.icinfo.hxcertcore.netapi.HttpUtils.6
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f12950a = new Handler(Looper.getMainLooper()) { // from class: com.icinfo.hxcertcore.netapi.HttpUtils.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            try {
                String str = (String) message.obj;
                LogUtil.a(4, "result :" + str);
                HttpResponseBase.a(str);
                HttpUtils httpUtils = HttpUtils.this;
                TrustManager[] trustManagerArr = HttpUtils.f12948b;
                httpUtils.getClass();
                throw null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    /* JADX INFO: renamed from: com.icinfo.hxcertcore.netapi.HttpUtils$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
        @Override // java.lang.Runnable
        @RequiresApi(api = 19)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            HttpURLConnection httpURLConnection;
            Throwable th;
            try {
                httpURLConnection = (HttpURLConnection) new URL(null).openConnection();
                try {
                    try {
                        throw null;
                    } catch (Exception e) {
                        e = e;
                        System.out.println(e.getMessage());
                        Message.obtain().obj = null;
                        throw null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                httpURLConnection = null;
            } catch (Throwable th3) {
                httpURLConnection = null;
                th = th3;
                if (httpURLConnection != null) {
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.icinfo.hxcertcore.netapi.HttpUtils$3, reason: invalid class name */
    class AnonymousClass3 implements Runnable {
        /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
        @Override // java.lang.Runnable
        @RequiresApi(api = 19)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            HttpURLConnection httpURLConnection;
            Throwable th;
            try {
                httpURLConnection = (HttpURLConnection) new URL(null).openConnection();
                try {
                    try {
                        throw null;
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        LogUtil.a(4, "url :" + ((String) null) + " error:" + e.getLocalizedMessage());
                        System.out.println(e.getMessage());
                        Message.obtain().obj = null;
                        throw null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                httpURLConnection = null;
            } catch (Throwable th3) {
                httpURLConnection = null;
                th = th3;
                if (httpURLConnection != null) {
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.icinfo.hxcertcore.netapi.HttpUtils$4, reason: invalid class name */
    class AnonymousClass4 implements Runnable {
        @Override // java.lang.Runnable
        @RequiresApi(api = 19)
        public void run() {
            String string = UUID.randomUUID().toString();
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(null).openConnection();
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setRequestProperty("Content-Type", Headers.VALUE_APPLICATION_FORM + ";boundary=" + string);
                httpURLConnection.setRequestProperty("connection", "keep-alive");
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.connect();
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                File file = new File((String) null);
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(HttpClient.ENDFLAG);
                stringBuffer.append(string);
                stringBuffer.append(HttpClient.NEWLINE);
                stringBuffer.append("Content-Disposition: form-data; name=\"file\"; filename=\"" + file.getName() + "\"" + HttpClient.NEWLINE);
                StringBuilder sb = new StringBuilder();
                sb.append("Content-Type: application/octet-stream; charset=UTF-8");
                sb.append(HttpClient.NEWLINE);
                stringBuffer.append(sb.toString());
                stringBuffer.append(HttpClient.NEWLINE);
                dataOutputStream.write(stringBuffer.toString().getBytes());
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        dataOutputStream.write(bArr, 0, i);
                    }
                }
                dataOutputStream.write(HttpClient.NEWLINE.getBytes());
                dataOutputStream.write((HttpClient.ENDFLAG + string + HttpClient.ENDFLAG + HttpClient.NEWLINE).getBytes());
                fileInputStream.close();
                dataOutputStream.flush();
                int responseCode = httpURLConnection.getResponseCode();
                Log.i(bt.aA, httpURLConnection.getResponseMessage());
                if (responseCode != 200) {
                    Message.obtain().obj = null;
                    throw null;
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), StandardCharsets.UTF_8));
                String str = "";
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        LogUtil.a(3, "respXML=" + str);
                        Message.obtain().obj = str;
                        throw null;
                    }
                    str = str + line;
                }
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println(e.getMessage());
                Message.obtain().obj = null;
                throw null;
            }
        }
    }

    public interface HttpData<T> {
    }
}
