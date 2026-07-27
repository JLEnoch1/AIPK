package com.baidu.liantian.g;

import android.accounts.NetworkErrorException;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public final class o {
    private static SSLSocketFactory h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f3965a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3967c;
    private String d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    byte[] f3966b = new byte[8192];
    private int e = 120000;
    private int f = 120000;
    private boolean g = false;

    class a implements X509TrustManager {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private X509TrustManager f3969b;

        a(X509TrustManager x509TrustManager) {
            this.f3969b = x509TrustManager;
        }

        @Override // javax.net.ssl.X509TrustManager
        public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            com.baidu.liantian.b.a();
            this.f3969b.checkClientTrusted(x509CertificateArr, str);
        }

        @Override // javax.net.ssl.X509TrustManager
        public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            com.baidu.liantian.b.a();
            try {
                this.f3969b.checkServerTrusted(x509CertificateArr, str);
                com.baidu.liantian.b.a();
            } catch (Throwable th) {
                e.a();
                for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                    if ((cause instanceof CertificateExpiredException) || (cause instanceof CertificateNotYetValidException)) {
                        HashMap map = new HashMap();
                        map.put("0", Long.valueOf(System.currentTimeMillis()));
                        e.a(o.this.f3965a.getApplicationContext(), "1003121", map);
                        return;
                    }
                }
                if (!(th instanceof CertificateException)) {
                    throw new CertificateException();
                }
                throw th;
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public final X509Certificate[] getAcceptedIssuers() {
            com.baidu.liantian.b.a();
            return this.f3969b.getAcceptedIssuers();
        }
    }

    public o(Context context) {
        this.f3965a = context;
    }

    private void a(String str, String str2) {
        this.f3967c = str;
        this.d = str2;
    }

    private static byte[] b(InputStream inputStream) throws InterruptedException, IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    private HttpURLConnection a() throws IOException {
        String property;
        int i;
        HttpURLConnection httpURLConnection;
        if (!TextUtils.isEmpty(this.f3967c) && !TextUtils.isEmpty(this.d)) {
            if (!this.f3967c.equals("POST") && !this.f3967c.equals("GET")) {
                this.f3967c = "POST";
            }
            URL url = new URL(this.d);
            if (e.e(this.f3965a)) {
                property = null;
                i = 0;
            } else {
                property = System.getProperties().getProperty("http.proxyHost");
                String property2 = System.getProperties().getProperty("http.proxyPort");
                i = -1;
                if (!TextUtils.isEmpty(property2)) {
                    try {
                        i = Integer.parseInt(property2);
                    } catch (Throwable unused) {
                    }
                }
            }
            if (property != null && i > 0) {
                httpURLConnection = (HttpURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(property, i)));
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
            if ("https".equals(url.getProtocol())) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
                try {
                    if (h != null) {
                        httpsURLConnection.setHostnameVerifier(org.apache.http.conn.ssl.SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                        httpsURLConnection.setSSLSocketFactory(h);
                    } else {
                        SSLContext sSLContext = SSLContext.getInstance("TLS");
                        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                        trustManagerFactory.init((KeyStore) null);
                        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                        if (trustManagers.length > 0) {
                            TrustManager trustManager = trustManagers[0];
                            if (trustManager instanceof X509TrustManager) {
                                sSLContext.init(null, new TrustManager[]{new a((X509TrustManager) trustManager)}, new SecureRandom());
                                h = sSLContext.getSocketFactory();
                                httpsURLConnection.setHostnameVerifier(org.apache.http.conn.ssl.SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                                httpsURLConnection.setSSLSocketFactory(h);
                            }
                        }
                        throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
                    }
                } catch (Throwable unused2) {
                    e.a();
                }
            }
            httpURLConnection.setRequestMethod(this.f3967c);
            httpURLConnection.setDoInput(true);
            if ("POST".equals(this.f3967c)) {
                httpURLConnection.setDoOutput(true);
            }
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setConnectTimeout(this.e);
            httpURLConnection.setReadTimeout(this.f);
            httpURLConnection.setRequestProperty("User-Agent", "liantian" + HXBridgeUtil.SPLIT_MARK + e.g(this.f3965a)[0] + HXBridgeUtil.SPLIT_MARK + y.a(this.f3965a) + "/3.4.0.0");
            httpURLConnection.setRequestProperty("Pragma", "no-cache");
            httpURLConnection.setRequestProperty("Accept", "*/*");
            httpURLConnection.setRequestProperty("Content-Type", Headers.VALUE_APPLICATION_URLENCODED);
            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip,deflate");
            httpURLConnection.setRequestProperty(Headers.KEY_ACCEPT_LANGUAGE, Locale.getDefault().getLanguage() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Locale.getDefault().getCountry());
            httpURLConnection.setRequestProperty("x-device-id", q.a(h.b(this.f3965a)));
            return httpURLConnection;
        }
        throw new IllegalArgumentException();
    }

    private InputStream a(byte[] bArr, HttpURLConnection httpURLConnection) throws NetworkErrorException, IOException {
        OutputStream outputStream = null;
        if (httpURLConnection == null) {
            return null;
        }
        try {
            try {
                if (bArr == null) {
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        String contentEncoding = httpURLConnection.getContentEncoding();
                        if (!TextUtils.isEmpty(contentEncoding) && "gzip".equalsIgnoreCase(contentEncoding)) {
                            this.g = true;
                        } else {
                            this.g = false;
                        }
                        return httpURLConnection.getInputStream();
                    }
                    throw new NetworkErrorException(String.valueOf(responseCode));
                }
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                try {
                    bufferedOutputStream.write(bArr);
                    bufferedOutputStream.flush();
                    int responseCode2 = httpURLConnection.getResponseCode();
                    if (responseCode2 == 200) {
                        if ("gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding())) {
                            this.g = true;
                        } else {
                            this.g = false;
                        }
                        InputStream inputStream = httpURLConnection.getInputStream();
                        try {
                            bufferedOutputStream.close();
                        } catch (Throwable unused) {
                        }
                        return inputStream;
                    }
                    throw new NetworkErrorException(String.valueOf(responseCode2));
                } catch (NetworkErrorException e) {
                    throw e;
                } catch (IOException e2) {
                    throw e2;
                } catch (Throwable unused2) {
                    e.a();
                    throw new IOException();
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        outputStream.close();
                    } catch (Throwable unused3) {
                    }
                }
                throw th;
            }
        } catch (NetworkErrorException e3) {
            throw e3;
        } catch (IOException e4) {
            throw e4;
        } catch (Throwable unused4) {
        }
    }

    private InputStream a(HttpURLConnection httpURLConnection) {
        if (!e.f(this.f3965a) || httpURLConnection == null) {
            return null;
        }
        try {
            if ("gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding())) {
                this.g = true;
            } else {
                this.g = false;
            }
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            e.a();
            return null;
        }
    }

    private String a(InputStream inputStream) throws InterruptedException, IOException {
        if (inputStream != null) {
            byte[] bArrB = b(inputStream);
            if (bArrB != null) {
                if (this.g) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrB);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    l.b(byteArrayInputStream, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                    byteArrayInputStream.close();
                    bArrB = byteArray;
                }
                if (bArrB != null) {
                    return new String(bArrB);
                }
                throw new IOException();
            }
            throw new IOException("responseBytes");
        }
        throw new IOException("InputStream");
    }

    public final String a(String str, byte[] bArr) throws NetworkErrorException, InterruptedException, IOException {
        HttpURLConnection httpURLConnectionA;
        x.a();
        try {
            a("POST", str);
            InputStream inputStreamA = null;
            try {
                httpURLConnectionA = a();
                try {
                    inputStreamA = a(bArr, httpURLConnectionA);
                    String strA = a(inputStreamA);
                    if (inputStreamA != null) {
                        inputStreamA.close();
                    }
                    if (httpURLConnectionA != null) {
                        httpURLConnectionA.disconnect();
                    }
                    return strA;
                } catch (Throwable th) {
                    th = th;
                    if (inputStreamA != null) {
                        inputStreamA.close();
                    }
                    if (httpURLConnectionA != null) {
                        httpURLConnectionA.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                httpURLConnectionA = null;
            }
        } finally {
            x.b();
        }
    }

    public final boolean a(String str, File file) {
        HttpURLConnection httpURLConnectionA;
        x.a();
        try {
            com.baidu.liantian.b.a();
            if (!e.f(this.f3965a)) {
                return false;
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Objects.toString(file);
            com.baidu.liantian.b.a();
            InputStream inputStreamA = null;
            try {
                a("GET", str);
                httpURLConnectionA = a();
            } catch (Throwable unused) {
                httpURLConnectionA = null;
            }
            try {
                inputStreamA = a(httpURLConnectionA);
                return a(inputStreamA, file);
            } catch (Throwable unused2) {
                try {
                    e.a();
                    if (inputStreamA != null) {
                        try {
                            inputStreamA.close();
                        } catch (Throwable unused3) {
                            e.a();
                            return false;
                        }
                    }
                    if (httpURLConnectionA != null) {
                        httpURLConnectionA.disconnect();
                    }
                    return false;
                } finally {
                    if (inputStreamA != null) {
                        try {
                            inputStreamA.close();
                        } catch (Throwable unused4) {
                            e.a();
                        }
                    }
                    if (httpURLConnectionA != null) {
                        httpURLConnectionA.disconnect();
                    }
                }
            }
        } finally {
            x.b();
        }
    }

    private boolean a(InputStream inputStream, File file) {
        BufferedOutputStream bufferedOutputStream;
        if (this.g) {
            try {
                inputStream = new GZIPInputStream(inputStream);
            } catch (IOException unused) {
                e.a();
            }
        }
        if (inputStream == null) {
            return false;
        }
        try {
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
        } catch (Throwable unused2) {
            bufferedOutputStream = null;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    bufferedOutputStream.write(bArr, 0, i);
                    bufferedOutputStream.flush();
                } else {
                    try {
                        bufferedOutputStream.close();
                        return true;
                    } catch (IOException unused3) {
                        e.a();
                        return true;
                    }
                }
            }
        } catch (Throwable unused4) {
            try {
                e.a();
                return false;
            } finally {
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException unused5) {
                        e.a();
                    }
                }
            }
        }
    }
}
