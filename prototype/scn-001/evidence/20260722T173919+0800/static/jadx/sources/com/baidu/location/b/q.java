package com.baidu.location.b;

import com.huawei.hms.framework.common.ContainerUtils;
import com.icinfo.fastjson.support.spring.FastJsonJsonView;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OkHttpClient f4131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4132b = null;

    public interface a {
        void a(int i, String str);

        void b(int i, String str);
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final q f4133a = new q();
    }

    q() {
        b();
    }

    public static q a() {
        return b.f4133a;
    }

    private synchronized RequestBody a(Map<String, Object> map) {
        StringBuilder sb;
        sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(entry.getValue());
            sb.append("&");
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return RequestBody.create(MediaType.parse(FastJsonJsonView.DEFAULT_CONTENT_TYPE), sb.toString());
    }

    private synchronized void b() {
        if (this.f4131a == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            try {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                this.f4131a = builder.connectTimeout(12000L, timeUnit).readTimeout(12000L, timeUnit).writeTimeout(12000L, timeUnit).build();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private Request.Builder c() {
        Request.Builder builder = new Request.Builder();
        builder.addHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
        String str = com.baidu.location.h.i.aw;
        if (str != null) {
            builder.addHeader("bd-loc-android", str);
        }
        return builder;
    }

    public void a(String str) {
        this.f4132b = str;
    }

    public void a(Map<String, Object> map, String str, a aVar) {
        try {
            RequestBody requestBodyA = a(map);
            Request.Builder builderC = c();
            String str2 = this.f4132b;
            if (str2 != null) {
                builderC.addHeader("alwd", str2);
            }
            Response responseExecute = this.f4131a.newCall(builderC.url(str).post(requestBodyA).build()).execute();
            if (!responseExecute.isSuccessful()) {
                aVar.b(responseExecute.code(), responseExecute.message());
            } else if (responseExecute.body() != null) {
                aVar.a(200, responseExecute.body().string());
            } else {
                aVar.b(400, responseExecute.message());
            }
        } catch (IOException e) {
            e.printStackTrace();
            if (aVar != null) {
                aVar.b(-100, "e=" + e.getMessage());
            }
        }
    }
}
