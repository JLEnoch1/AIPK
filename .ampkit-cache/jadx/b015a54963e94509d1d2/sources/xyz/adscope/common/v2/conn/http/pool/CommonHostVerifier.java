package xyz.adscope.common.v2.conn.http.pool;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes6.dex */
class CommonHostVerifier implements HostnameVerifier {
    CommonHostVerifier() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        return true;
    }
}
