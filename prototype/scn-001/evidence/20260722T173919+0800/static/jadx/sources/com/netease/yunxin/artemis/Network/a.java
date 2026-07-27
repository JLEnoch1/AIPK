package com.netease.yunxin.artemis.Network;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface a {
    void a(HttpURLConnection httpURLConnection);

    byte[] a(InputStream inputStream, long j);

    void onException(Throwable th);

    void onFailure(int i, Map<String, List<String>> map, byte[] bArr);

    void onFinish();

    void onProgressChanged(long j, long j2);

    void onStart(HttpURLConnection httpURLConnection);

    void onSuccess(int i, URL url, Map<String, List<String>> map, byte[] bArr);
}
