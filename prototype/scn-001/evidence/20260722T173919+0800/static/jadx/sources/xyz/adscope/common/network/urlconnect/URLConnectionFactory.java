package xyz.adscope.common.network.urlconnect;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import xyz.adscope.common.constants.CommonConstants;
import xyz.adscope.common.network.Headers;
import xyz.adscope.common.network.Request;
import xyz.adscope.common.network.RequestMethod;
import xyz.adscope.common.network.connect.ConnectFactory;
import xyz.adscope.common.network.connect.Connection;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class URLConnectionFactory implements ConnectFactory {

    public static class Builder {
        public URLConnectionFactory build() {
            return new URLConnectionFactory(this);
        }

        private Builder() {
        }
    }

    private boolean a(RequestMethod requestMethod) {
        return requestMethod.allowBody();
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // xyz.adscope.common.network.connect.ConnectFactory
    public Connection connect(Request request) throws IOException {
        URL url = new URL(request.url().toString(true));
        LogUtil.i(CommonConstants.TAG, "URLConnectionFactory connect url : " + url);
        Proxy proxy = request.proxy();
        HttpURLConnection httpURLConnection = proxy == null ? (HttpURLConnection) url.openConnection() : (HttpURLConnection) url.openConnection(proxy);
        httpURLConnection.setConnectTimeout(request.connectTimeout());
        httpURLConnection.setReadTimeout(request.readTimeout());
        httpURLConnection.setInstanceFollowRedirects(false);
        if (httpURLConnection instanceof HttpsURLConnection) {
            SSLSocketFactory sslSocketFactory = request.sslSocketFactory();
            if (sslSocketFactory != null) {
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sslSocketFactory);
            }
            HostnameVerifier hostnameVerifier = request.hostnameVerifier();
            if (hostnameVerifier != null) {
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(hostnameVerifier);
            }
        }
        RequestMethod requestMethodMethod = request.method();
        httpURLConnection.setRequestMethod(requestMethodMethod.toString());
        httpURLConnection.setDoInput(true);
        boolean zA = a(requestMethodMethod);
        httpURLConnection.setDoOutput(zA);
        Headers headers = request.headers();
        if (zA) {
            long contentLength = headers.getContentLength();
            if (contentLength <= 2147483647L) {
                httpURLConnection.setFixedLengthStreamingMode((int) contentLength);
            } else {
                httpURLConnection.setFixedLengthStreamingMode(contentLength);
            }
        }
        headers.set("Connection", headers.get("Connection").get(0));
        for (Map.Entry<String, String> entry : Headers.getRequestHeaders(headers).entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
        httpURLConnection.connect();
        return new URLConnection(httpURLConnection);
    }

    private URLConnectionFactory(Builder builder) {
    }
}
