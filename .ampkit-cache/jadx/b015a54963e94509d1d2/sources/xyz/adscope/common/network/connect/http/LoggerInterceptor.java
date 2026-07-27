package xyz.adscope.common.network.connect.http;

import android.text.TextUtils;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import xyz.adscope.common.network.Request;
import xyz.adscope.common.network.RequestBody;
import xyz.adscope.common.network.Response;
import xyz.adscope.common.network.StringBody;
import xyz.adscope.common.network.UrlBody;
import xyz.adscope.common.network.connect.Interceptor;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class LoggerInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f28113b;

    public LoggerInterceptor(String str, boolean z) {
        this.f28112a = str;
        this.f28113b = z;
    }

    @Override // xyz.adscope.common.network.connect.Interceptor
    public Response intercept(Chain chain) {
        Request request = chain.request();
        if (!this.f28113b) {
            return chain.proceed(request);
        }
        Response responseProceed = chain.proceed(request);
        String string = request.url().toString();
        StringBuilder sb = new StringBuilder(String.format(" \nPrint Request: %1$s.", string));
        sb.append(String.format("\nMethod: %1$s.", request.method().name()));
        for (Map.Entry<String, List<String>> entry : request.headers().entrySet()) {
            sb.append(String.format("\n%1$s: %2$s.", entry.getKey(), TextUtils.join(";", entry.getValue())));
        }
        if (request.method().allowBody()) {
            RequestBody requestBodyBody = request.body();
            if ((requestBodyBody instanceof StringBody) || (requestBodyBody instanceof UrlBody)) {
                sb.append(String.format(" \nRequest Body: %1$s.", requestBodyBody.toString()));
            }
        }
        sb.append(String.format(" \nPrint Response: %1$s.", string));
        sb.append(String.format(Locale.getDefault(), "\nCode: %1$d", Integer.valueOf(responseProceed.code())));
        for (Map.Entry<String, List<String>> entry2 : responseProceed.headers().entrySet()) {
            sb.append(String.format("\n%1$s: %2$s.", entry2.getKey(), TextUtils.join(";", entry2.getValue())));
        }
        LogUtil.i(this.f28112a, sb.toString());
        return responseProceed;
    }
}
