package com.ss.android.socialbase.downloader.impls;

import android.net.Uri;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.zip.GZIPInputStream;
import okhttp3.Call;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes5.dex */
public class ae implements com.ss.android.socialbase.downloader.g.oq {
    private final com.ss.android.socialbase.downloader.az.tl<String, OkHttpClient> j = new com.ss.android.socialbase.downloader.az.tl<>(4, 8);

    @Override // com.ss.android.socialbase.downloader.g.oq
    public com.ss.android.socialbase.downloader.g.g j(int i, String str, List<com.ss.android.socialbase.downloader.ae.up> list) throws IOException {
        String strXt;
        Request.Builder builderUrl = new Request.Builder().url(str);
        if (list == null || list.size() <= 0) {
            strXt = null;
        } else {
            strXt = null;
            for (com.ss.android.socialbase.downloader.ae.up upVar : list) {
                String strJ = upVar.j();
                if (strXt == null && "ss_d_request_host_ip_114".equals(strJ)) {
                    strXt = upVar.xt();
                } else {
                    builderUrl.addHeader(strJ, com.ss.android.socialbase.downloader.az.m.ae(upVar.xt()));
                }
            }
        }
        OkHttpClient okHttpClientJ = !TextUtils.isEmpty(strXt) ? j(str, strXt) : com.ss.android.socialbase.downloader.downloader.cw.w();
        if (okHttpClientJ == null) {
            throw new IOException("can't get httpClient");
        }
        final Call callNewCall = okHttpClientJ.newCall(builderUrl.build());
        final Response responseExecute = callNewCall.execute();
        if (responseExecute == null) {
            throw new IOException("can't get response");
        }
        final ResponseBody responseBodyBody = responseExecute.body();
        if (responseBodyBody == null) {
            return null;
        }
        InputStream inputStreamByteStream = responseBodyBody.byteStream();
        String strHeader = responseExecute.header("Content-Encoding");
        final InputStream gZIPInputStream = (strHeader == null || !"gzip".equalsIgnoreCase(strHeader) || (inputStreamByteStream instanceof GZIPInputStream)) ? inputStreamByteStream : new GZIPInputStream(inputStreamByteStream);
        return new com.ss.android.socialbase.downloader.g.up() { // from class: com.ss.android.socialbase.downloader.impls.ae.1
            @Override // com.ss.android.socialbase.downloader.g.ae
            public void cw() {
                Call call = callNewCall;
                if (call == null || call.isCanceled()) {
                    return;
                }
                callNewCall.cancel();
            }

            @Override // com.ss.android.socialbase.downloader.g.g
            public InputStream j() throws IOException {
                return gZIPInputStream;
            }

            @Override // com.ss.android.socialbase.downloader.g.g
            public void r() {
                try {
                    ResponseBody responseBody = responseBodyBody;
                    if (responseBody != null) {
                        responseBody.close();
                    }
                    Call call = callNewCall;
                    if (call == null || call.isCanceled()) {
                        return;
                    }
                    callNewCall.cancel();
                } catch (Throwable unused) {
                }
            }

            @Override // com.ss.android.socialbase.downloader.g.j
            public String up() {
                return "";
            }

            @Override // com.ss.android.socialbase.downloader.g.ae
            public int xt() throws IOException {
                return responseExecute.code();
            }

            @Override // com.ss.android.socialbase.downloader.g.ae
            public String j(String str2) {
                return responseExecute.header(str2);
            }
        };
    }

    private OkHttpClient j(String str, final String str2) {
        try {
            final String host = Uri.parse(str).getHost();
            if (!TextUtils.isEmpty(host) && !TextUtils.isEmpty(str2)) {
                String str3 = host + HXBridgeUtil.UNDERLINE_STR + str2;
                synchronized (this.j) {
                    OkHttpClient okHttpClient = this.j.get(str3);
                    if (okHttpClient != null) {
                        return okHttpClient;
                    }
                    OkHttpClient.Builder builderKt = com.ss.android.socialbase.downloader.downloader.cw.kt();
                    builderKt.dns(new Dns() { // from class: com.ss.android.socialbase.downloader.impls.ae.2
                    });
                    OkHttpClient okHttpClientBuild = builderKt.build();
                    synchronized (this.j) {
                        this.j.put(str3, okHttpClientBuild);
                    }
                    return okHttpClientBuild;
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
        return com.ss.android.socialbase.downloader.downloader.cw.w();
    }
}
