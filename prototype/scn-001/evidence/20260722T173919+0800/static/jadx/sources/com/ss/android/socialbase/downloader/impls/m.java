package com.ss.android.socialbase.downloader.impls;

import java.io.IOException;
import java.util.List;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
public class m implements com.ss.android.socialbase.downloader.g.tl {
    @Override // com.ss.android.socialbase.downloader.g.tl
    public com.ss.android.socialbase.downloader.g.ae j(String str, List<com.ss.android.socialbase.downloader.ae.up> list) throws IOException {
        OkHttpClient okHttpClientW = com.ss.android.socialbase.downloader.downloader.cw.w();
        if (okHttpClientW == null) {
            throw new IOException("can't get httpClient");
        }
        Request.Builder builderHead = new Request.Builder().url(str).head();
        if (list != null && list.size() > 0) {
            for (com.ss.android.socialbase.downloader.ae.up upVar : list) {
                builderHead.addHeader(upVar.j(), com.ss.android.socialbase.downloader.az.m.ae(upVar.xt()));
            }
        }
        final Call callNewCall = okHttpClientW.newCall(builderHead.build());
        final Response responseExecute = callNewCall.execute();
        if (responseExecute == null) {
            throw new IOException("can't get response");
        }
        if (com.ss.android.socialbase.downloader.az.j.j(2097152)) {
            responseExecute.close();
        }
        return new com.ss.android.socialbase.downloader.g.ae() { // from class: com.ss.android.socialbase.downloader.impls.m.1
            @Override // com.ss.android.socialbase.downloader.g.ae
            public void cw() {
                Call call = callNewCall;
                if (call == null || call.isCanceled()) {
                    return;
                }
                callNewCall.cancel();
            }

            @Override // com.ss.android.socialbase.downloader.g.ae
            public String j(String str2) {
                return responseExecute.header(str2);
            }

            @Override // com.ss.android.socialbase.downloader.g.ae
            public int xt() throws IOException {
                return responseExecute.code();
            }
        };
    }
}
