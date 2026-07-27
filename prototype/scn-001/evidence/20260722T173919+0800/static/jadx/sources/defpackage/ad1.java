package defpackage;

import android.content.Context;
import android.webkit.WebSettings;
import androidx.annotation.NonNull;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes.dex */
public class ad1 implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f1237a = true;

    public static String a(@NonNull Context context) {
        String defaultUserAgent;
        if (f1237a) {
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
        String strA = xc4.f27723a.a(context, defaultUserAgent);
        StringBuilder sb = new StringBuilder();
        int length = strA.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strA.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }
}
