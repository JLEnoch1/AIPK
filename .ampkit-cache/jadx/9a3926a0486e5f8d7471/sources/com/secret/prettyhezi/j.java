package com.secret.prettyhezi;

import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dns;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static f f8643a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f8644b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static OkHttpClient f8645c = j();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final MediaType f8646d = MediaType.parse("application/json; charset=utf-8");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static OkHttpClient f8647e = k(2000, 3000);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static OkHttpClient[] f8648f = new OkHttpClient[4];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static int f8649g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static OkHttpClient f8650h = null;

    class a implements X509TrustManager {
        a() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    class b implements HostnameVerifier {
        b() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    class c implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f8651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f8652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f8653c;

        c(String str, e eVar, int i6) {
            this.f8651a = str;
            this.f8652b = eVar;
            this.f8653c = i6;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            MainApplication.f6868r.v(0, this.f8651a);
            j.f8644b = false;
            this.f8652b.a(iOException);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            j.f8644b = true;
            if (response.isSuccessful()) {
                try {
                    this.f8652b.c(this.f8653c > 0 ? com.secret.prettyhezi.Server.e.a(response.body().bytes(), this.f8653c) : response.body().string());
                } catch (Exception unused) {
                    this.f8652b.b(0);
                }
            } else {
                int iCode = response.code();
                MainApplication.f6868r.v(iCode, this.f8651a);
                this.f8652b.b(iCode);
            }
        }
    }

    class d implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f8654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f8655b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f8656c;

        d(String str, e eVar, int i6) {
            this.f8654a = str;
            this.f8655b = eVar;
            this.f8656c = i6;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            j.f8644b = false;
            MainApplication.f6868r.v(0, this.f8654a);
            this.f8655b.a(iOException);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            j.f8644b = true;
            if (response.code() == 200) {
                try {
                    this.f8655b.c(this.f8656c > 0 ? com.secret.prettyhezi.Server.e.a(response.body().bytes(), this.f8656c) : response.body().string());
                } catch (Exception unused) {
                    this.f8655b.b(0);
                }
            } else {
                int iCode = response.code();
                MainApplication.f6868r.v(iCode, this.f8654a);
                this.f8655b.b(iCode);
            }
        }
    }

    public static abstract class e {
        public void a(IOException iOException) {
        }

        public void b(int i6) {
        }

        public abstract void c(String str);
    }

    public static class f implements Dns {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Dns f8657a = Dns.SYSTEM;

        @Override // okhttp3.Dns
        public List lookup(String str) {
            List listD = com.secret.prettyhezi.Server.i.d(str);
            return listD != null ? listD : f8657a.lookup(str);
        }
    }

    public static long a(String str) {
        return b(f8647e, str);
    }

    public static long b(OkHttpClient okHttpClient, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Response responseExecute = okHttpClient.newCall(v(new Request.Builder().url(str).cacheControl(CacheControl.FORCE_NETWORK).get()).build()).execute();
            long jCurrentTimeMillis2 = responseExecute.code() == 200 ? System.currentTimeMillis() - jCurrentTimeMillis : -1L;
            responseExecute.close();
            return jCurrentTimeMillis2;
        } catch (Exception e6) {
            e6.printStackTrace();
            return -1L;
        }
    }

    public static f c() {
        if (f8643a == null) {
            f8643a = new f();
        }
        return f8643a;
    }

    public static OkHttpClient d() {
        int i6 = f8649g + 1;
        f8649g = i6;
        int i7 = i6 % 4;
        if (i6 > 9999) {
            f8649g = 0;
        }
        OkHttpClient[] okHttpClientArr = f8648f;
        if (okHttpClientArr[i7] == null) {
            okHttpClientArr[i7] = l(3000, 60000, true);
        }
        return f8648f[i7];
    }

    public static int e(String str, String str2) {
        return f(d(), str, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006c, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int f(OkHttpClient okHttpClient, String str, String str2) {
        Response responseExecute;
        int iCode = -1;
        int i6 = 0;
        while (true) {
            try {
                responseExecute = okHttpClient.newCall(v(new Request.Builder().url(Uri.encode(str, "@#&=*+-_.,:!?()/~'%")).cacheControl(CacheControl.FORCE_NETWORK).get()).build()).execute();
                iCode = responseExecute.code();
                if (iCode == 200) {
                    FileOutputStream fileOutputStream = new FileOutputStream(str2);
                    fileOutputStream.write(responseExecute.body().bytes());
                    fileOutputStream.close();
                    responseExecute.close();
                    return iCode;
                }
                if (iCode / 100 != 3 || i6 >= 3) {
                    break;
                }
                i6++;
                String strHeader = responseExecute.header("Location", HttpUrl.FRAGMENT_ENCODE_SET);
                if (strHeader == null || strHeader.isEmpty()) {
                    break;
                }
                responseExecute.close();
                str = strHeader;
            } catch (Exception e6) {
                if (e6 instanceof SocketTimeoutException) {
                    return 408;
                }
                return iCode;
            }
        }
        responseExecute.close();
        return iCode;
    }

    static OkHttpClient g() {
        if (f8650h == null) {
            f8650h = k(3000, 4000);
        }
        return f8650h;
    }

    public static int h(String str) {
        return i(g(), str);
    }

    public static int i(OkHttpClient okHttpClient, String str) {
        try {
            Response responseExecute = okHttpClient.newCall(v(new Request.Builder().url(Uri.encode(str, "@#&=*+-_.,:!?()/~'%")).cacheControl(CacheControl.FORCE_NETWORK).get()).build()).execute();
            int iCode = responseExecute.code();
            responseExecute.close();
            return iCode;
        } catch (Exception e6) {
            return e6 instanceof SocketTimeoutException ? 408 : 0;
        }
    }

    public static OkHttpClient j() {
        return k(3000, 60000);
    }

    public static OkHttpClient k(int i6, int i7) {
        return l(i6, i7, true);
    }

    public static OkHttpClient l(int i6, int i7, boolean z5) {
        try {
            SSLContext.getInstance("SSL").init(null, new TrustManager[]{new a()}, new SecureRandom());
        } catch (KeyManagementException | NoSuchAlgorithmException e6) {
            e6.printStackTrace();
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        long j6 = i7;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        OkHttpClient okHttpClientBuild = builder.readTimeout(j6, timeUnit).connectTimeout(i6, timeUnit).writeTimeout(j6, timeUnit).cache(null).hostnameVerifier(new b()).build();
        return z5 ? okHttpClientBuild.newBuilder().dns(c()).build() : okHttpClientBuild;
    }

    public static void m(String str, e eVar) {
        q(str, MainApplication.e(), 1, eVar);
    }

    public static void n(String str, String str2, e eVar) {
        q(str, str2, 1, eVar);
    }

    public static void o(String str, boolean z5, e eVar) {
        q(str, z5 ? MainApplication.e() : null, 1, eVar);
    }

    public static void p(String str, e eVar) {
        q(str, null, 0, eVar);
    }

    public static void q(String str, String str2, int i6, e eVar) {
        Request.Builder builderCacheControl = new Request.Builder().url(str).cacheControl(CacheControl.FORCE_NETWORK);
        if (str2 != null && str2.length() > 0) {
            builderCacheControl = builderCacheControl.addHeader("Authorization", "Bearer " + str2);
        }
        f8645c.newCall(v(builderCacheControl).build()).enqueue(new c(str, eVar, i6));
    }

    public static void r(String str, Object obj, boolean z5, e eVar) {
        u(str, com.secret.prettyhezi.f.e(obj), z5, 1, eVar);
    }

    public static void s(String str, String str2, boolean z5, e eVar) {
        u(str, str2, z5, 1, eVar);
    }

    public static void t(String str, String str2, String str3, int i6, e eVar) {
        RequestBody requestBodyCreate;
        if (i6 > 0) {
            try {
                requestBodyCreate = RequestBody.create(f8646d, com.secret.prettyhezi.Server.e.c(str2, i6));
            } catch (Exception e6) {
                e6.printStackTrace();
                requestBodyCreate = null;
            }
        } else {
            requestBodyCreate = RequestBody.create(f8646d, str2);
        }
        Request.Builder builderPost = new Request.Builder().url(str).cacheControl(CacheControl.FORCE_NETWORK).post(requestBodyCreate);
        if (str3 != null && str3.length() > 0) {
            builderPost = builderPost.addHeader("Authorization", "Bearer " + str3);
        }
        f8645c.newCall(v(builderPost).build()).enqueue(new d(str, eVar, i6));
    }

    public static void u(String str, String str2, boolean z5, int i6, e eVar) {
        t(str, str2, z5 ? MainApplication.e() : null, i6, eVar);
    }

    public static Request.Builder v(Request.Builder builder) {
        Request.Builder builderAddHeader = builder.addHeader("Device", Settings.Secure.getString(g4.h.j().getContentResolver(), "android_id")).addHeader("Os", g4.h.m()).addHeader("Com", Build.MANUFACTURER + "(" + Build.MODEL + ")").addHeader("Ver", g4.a.c()).addHeader("Res", g4.h.j().p());
        String property = System.getProperty("http.agent");
        if (property == null) {
            property = "unknown";
        }
        return builderAddHeader.addHeader("User-Agent", property);
    }
}
