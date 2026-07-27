package com.cntrust.securecore.utils;

import com.bouncycastle.util.a;
import com.cntrust.securecore.bean.HttpCode;
import com.cntrust.securecore.bean.Message;
import com.cntrust.securecore.bean.ServerInfo;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.sb1;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes3.dex */
public class OkHttpUtils {
    public static final MediaType JSON = MediaType.parse("charset=utf-8");
    private static OkHttpUtils instance;
    private OkHttpClient client;
    private HttpURLConnection conn;
    private URL realUrl;

    private OkHttpUtils() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.client = builder.connectTimeout(60L, timeUnit).readTimeout(60L, timeUnit).build();
        this.realUrl = null;
        this.conn = null;
    }

    public static OkHttpUtils getInstance() {
        if (instance == null) {
            instance = new OkHttpUtils();
        }
        return instance;
    }

    public String postJson(ServerInfo serverInfo, Message message) {
        String str = HttpCode.getHttp() + serverInfo.getIP() + Constants.COLON_SEPARATOR + String.valueOf(serverInfo.getPort()) + HttpCode.getHttpURL();
        PHlog.d("ILocalContainerimp", a.a("postJson url: ：", str));
        Request requestBuild = new Request.Builder().url(str).post(new FormBody.Builder().add("JsonString", new sb1().r(message)).build()).build();
        Charset.forName("UTF-8");
        String strString = this.client.newCall(requestBuild).execute().body().string();
        PHlog.d("ILocalContainerimp", a.a("postJson strRet: ：", strString));
        return strString;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0139 A[Catch: IOException -> 0x0135, TRY_LEAVE, TryCatch #2 {IOException -> 0x0135, blocks: (B:45:0x0131, B:49:0x0139), top: B:53:0x0131 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String sendMessageToServerInfo(com.cntrust.securecore.bean.ServerInfo r8, com.cntrust.securecore.bean.Message r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cntrust.securecore.utils.OkHttpUtils.sendMessageToServerInfo(com.cntrust.securecore.bean.ServerInfo, com.cntrust.securecore.bean.Message):java.lang.String");
    }

    public String postJson(String str, String str2) {
        return this.client.newCall(new Request.Builder().url(str).post(RequestBody.create(JSON, str2)).build()).execute().body().string();
    }
}
