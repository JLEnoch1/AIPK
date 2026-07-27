package com.netease.nimflutter.net;

import android.content.Context;
import android.content.SharedPreferences;
import android.webkit.WebSettings;
import androidx.annotation.NonNull;
import com.example.config.ConfigUtils;
import java.io.IOException;
import java.util.Locale;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
public class HeaderInterceptor implements Interceptor {
    private static final String AUTHORIZATION = "Authorization";
    private static final String CONTENT_TYPE = "Content-Type";
    private static final String IM_TOKEN = "Token";
    private static final boolean JELLY_BEAN_VERSION = true;
    private static final String SUPPORT_CONTENT_TYPE = "application/json; charset=UTF-8";
    private static final String USER_AGENT = "User-Agent";

    private static String getAuthorization(@NonNull Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("cai_share_preference", 0);
        return String.format(Locale.getDefault(), "%s %s", sharedPreferences.getString("TOKEN_TYPE", null), sharedPreferences.getString("ACCESS_TOKEN", null));
    }

    private static String getImToken(@NonNull Context context) {
        return context.getSharedPreferences("FlutterSharedPreferences", 0).getString("flutter.sp_native_im_token", "");
    }

    public static String getUserAgent(@NonNull Context context) {
        String defaultUserAgent;
        if (JELLY_BEAN_VERSION) {
            try {
                defaultUserAgent = WebSettings.getDefaultUserAgent(context);
            } catch (Exception unused) {
                defaultUserAgent = null;
            }
        } else {
            defaultUserAgent = null;
        }
        if (defaultUserAgent == null) {
            defaultUserAgent = System.getProperty("http.agent");
        }
        StringBuilder sb = new StringBuilder();
        int length = defaultUserAgent != null ? defaultUserAgent.length() : 0;
        for (int i = 0; i < length; i++) {
            char cCharAt = defaultUserAgent.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Context application = ConfigUtils.INSTANCE.getApplication();
        return chain.proceed(chain.request().newBuilder().removeHeader("User-Agent").addHeader("User-Agent", getUserAgent(application)).addHeader("Content-Type", SUPPORT_CONTENT_TYPE).addHeader("Authorization", getAuthorization(application)).addHeader(IM_TOKEN, getImToken(application)).build());
    }
}
