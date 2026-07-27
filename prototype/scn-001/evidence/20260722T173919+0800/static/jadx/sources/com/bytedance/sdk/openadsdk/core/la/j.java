package com.bytedance.sdk.openadsdk.core.la;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j extends SSLSocketFactory {
    protected SSLSocketFactory j = HttpsURLConnection.getDefaultSSLSocketFactory();
}
