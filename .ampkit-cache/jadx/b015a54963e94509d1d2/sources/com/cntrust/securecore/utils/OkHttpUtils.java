package com.cntrust.securecore.utils;

import com.bouncycastle.util.a;
import com.cntrust.securecore.bean.HttpCode;
import com.cntrust.securecore.bean.Message;
import com.cntrust.securecore.bean.ServerInfo;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.ko4;
import defpackage.sb1;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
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
    */
    public String sendMessageToServerInfo(ServerInfo serverInfo, Message message) throws Throwable {
        BufferedReader bufferedReader;
        PrintWriter printWriter;
        Throwable th;
        String str = HttpCode.getHttp() + serverInfo.getIP() + Constants.COLON_SEPARATOR + String.valueOf(serverInfo.getPort()) + HttpCode.getHttpURL();
        PHlog.d("ILocalContainerimp", a.a("sendMessageToServerInfo: ：", str));
        sb1 sb1Var = new sb1();
        StringBuilder sbA = ko4.a("JsonString=");
        sbA.append(sb1Var.r(message));
        String string = sbA.toString();
        PHlog.d("ILocalContainerimp", a.a("message: ：", string));
        String str2 = "";
        PrintWriter printWriter2 = null;
        BufferedReader bufferedReader2 = null;
        printWriter2 = null;
        try {
            URL url = new URL(str);
            this.realUrl = url;
            if ("https".equalsIgnoreCase(url.getProtocol())) {
                SslUtils.ignoreSsl();
            }
            if (this.conn != null) {
                this.conn = (HttpURLConnection) this.realUrl.openConnection();
            }
            this.conn.setRequestProperty("accept", "*/*");
            this.conn.setRequestProperty("connection", "close");
            this.conn.setDoOutput(true);
            this.conn.setDoInput(true);
            this.conn.setConnectTimeout(60000);
            this.conn.setReadTimeout(60000);
            this.conn.setChunkedStreamingMode(0);
            printWriter = new PrintWriter(this.conn.getOutputStream());
        } catch (Exception e) {
            e = e;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
            th = th;
            printWriter = printWriter2;
            bufferedReader2 = bufferedReader;
            if (printWriter != null) {
            }
            if (bufferedReader2 != null) {
            }
            throw th;
        }
        try {
            printWriter.print(string);
            printWriter.flush();
            bufferedReader = new BufferedReader(new InputStreamReader(this.conn.getInputStream(), "utf-8"));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        str2 = str2 + line;
                    } else {
                        try {
                            break;
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                } catch (Exception e3) {
                    printWriter2 = printWriter;
                    e = e3;
                    try {
                        e.printStackTrace();
                        if (printWriter2 != null) {
                            try {
                                printWriter2.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        printWriter = printWriter2;
                        bufferedReader2 = bufferedReader;
                        if (printWriter != null) {
                            try {
                                printWriter.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                                throw th;
                            }
                        }
                        if (bufferedReader2 != null) {
                            bufferedReader2.close();
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader2 = bufferedReader;
                    if (printWriter != null) {
                    }
                    if (bufferedReader2 != null) {
                    }
                    throw th;
                }
            }
            printWriter.close();
            bufferedReader.close();
        } catch (Exception e6) {
            printWriter2 = printWriter;
            e = e6;
            bufferedReader = null;
        } catch (Throwable th5) {
            th = th5;
            if (printWriter != null) {
            }
            if (bufferedReader2 != null) {
            }
            throw th;
        }
        return str2;
    }

    public String postJson(String str, String str2) {
        return this.client.newCall(new Request.Builder().url(str).post(RequestBody.create(JSON, str2)).build()).execute().body().string();
    }
}
