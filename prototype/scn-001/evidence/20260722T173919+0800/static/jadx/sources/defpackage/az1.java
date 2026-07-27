package defpackage;

import com.zcy.gov.log.network.LogAPI;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes5.dex */
public class az1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static az1 f1945b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LogAPI f1946a;

    class a implements HostnameVerifier {
        a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    class b implements X509TrustManager {
        b() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    private az1(String str, String str2, String str3, String str4) {
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().addInterceptor(new lp3(str, str2, str3));
        builderAddInterceptor.hostnameVerifier(new a());
        TrustManager[] trustManagerArr = {new b()};
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            builderAddInterceptor.sslSocketFactory(sSLContext.getSocketFactory());
        } catch (Exception e) {
            e.printStackTrace();
        }
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: zy1
            @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
            public final void log(String str5) {
                az1.d(str5);
            }
        });
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY).setLevel(HttpLoggingInterceptor.Level.BASIC).setLevel(HttpLoggingInterceptor.Level.HEADERS);
        builderAddInterceptor.addInterceptor(httpLoggingInterceptor);
        this.f1946a = (LogAPI) new Retrofit.Builder().client(builderAddInterceptor.build()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).baseUrl(str4).build().create(LogAPI.class);
    }

    private static az1 b(String str, String str2, String str3, String str4) {
        if (f1945b == null) {
            synchronized (az1.class) {
                if (f1945b == null) {
                    f1945b = new az1(str, str2, str3, str4);
                }
            }
        }
        return f1945b;
    }

    public static LogAPI c(String str, String str2, String str3, String str4) {
        return b(str, str2, str3, str4).f1946a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(String str) {
        try {
            str = URLDecoder.decode(str, "utf-8");
            oz1.a("Retrofit message::", str);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            oz1.b("Retrofit error::", str);
        }
    }
}
