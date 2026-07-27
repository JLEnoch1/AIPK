package defpackage;

import com.zcy.gov.log.network.LogAPI;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes5.dex */
public class lz1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static lz1 f24053b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LogAPI f24054a;

    private lz1(String str, String str2, String str3, String str4) {
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().addInterceptor(new lp3(str, str2, str3));
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: kz1
            @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
            public final void log(String str5) {
                lz1.d(str5);
            }
        });
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY).setLevel(HttpLoggingInterceptor.Level.BASIC).setLevel(HttpLoggingInterceptor.Level.HEADERS);
        builderAddInterceptor.addInterceptor(httpLoggingInterceptor);
        this.f24054a = (LogAPI) new Retrofit.Builder().client(builderAddInterceptor.build()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).baseUrl(str4).build().create(LogAPI.class);
    }

    private static lz1 b(String str, String str2, String str3, String str4) {
        if (f24053b == null) {
            synchronized (lz1.class) {
                if (f24053b == null) {
                    f24053b = new lz1(str, str2, str3, str4);
                }
            }
        }
        return f24053b;
    }

    public static LogAPI c(String str, String str2, String str3, String str4) {
        return b(str, str2, str3, str4).f24054a;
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
