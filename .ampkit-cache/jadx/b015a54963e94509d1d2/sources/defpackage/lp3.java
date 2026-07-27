package defpackage;

import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
public class lp3 implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f23976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f23977c;

    public lp3(String str, String str2, String str3) {
        this.f23975a = str;
        this.f23976b = str2;
        this.f23977c = str3;
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        if (this.f23975a != null) {
            builderNewBuilder.addHeader("Cookie", "log_user_userid=" + this.f23975a);
            builderNewBuilder.addHeader("Cookie", "uid=" + this.f23975a);
        }
        builderNewBuilder.addHeader("Cookie", "log_user_uuid=" + this.f23976b);
        builderNewBuilder.addHeader("Cookie", "_zcy_log_client_uuid=" + this.f23976b);
        builderNewBuilder.addHeader("Cookie", "districtCode=" + this.f23977c);
        return chain.proceed(builderNewBuilder.build());
    }
}
