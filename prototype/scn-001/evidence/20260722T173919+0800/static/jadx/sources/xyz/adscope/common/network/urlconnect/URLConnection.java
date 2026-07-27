package xyz.adscope.common.network.urlconnect;

import android.text.TextUtils;
import anet.channel.request.Request;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import xyz.adscope.common.network.connect.Connection;
import xyz.adscope.common.network.connect.stream.NullStream;
import xyz.adscope.common.network.connect.stream.SourceStream;

/* JADX INFO: loaded from: classes6.dex */
public class URLConnection implements Connection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HttpURLConnection f28197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f28198b = "Location";

    public URLConnection(HttpURLConnection httpURLConnection) {
        this.f28197a = httpURLConnection;
    }

    private static InputStream a(String str, InputStream inputStream) {
        return (TextUtils.isEmpty(str) || !str.contains("gzip")) ? inputStream : new GZIPInputStream(inputStream);
    }

    private static boolean a(int i) {
        return i > 100 && i != 204 && i != 205 && (i < 300 || i >= 400);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        HttpURLConnection httpURLConnection = this.f28197a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // xyz.adscope.common.network.connect.Connection
    public void disconnect() {
        HttpURLConnection httpURLConnection = this.f28197a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // xyz.adscope.common.network.connect.Connection
    public int getCode() {
        return this.f28197a.getResponseCode();
    }

    @Override // xyz.adscope.common.network.connect.Connection
    public Map<String, List<String>> getHeaders() {
        return this.f28197a.getHeaderFields();
    }

    @Override // xyz.adscope.common.network.connect.Connection
    public InputStream getInputStream() throws IOException {
        int responseCode = this.f28197a.getResponseCode();
        return !a(this.f28197a.getRequestMethod(), responseCode) ? new NullStream(this) : responseCode >= 400 ? a(this.f28197a.getContentEncoding(), new SourceStream(this, this.f28197a.getErrorStream())) : a(this.f28197a.getContentEncoding(), new SourceStream(this, this.f28197a.getInputStream()));
    }

    @Override // xyz.adscope.common.network.connect.Connection
    public String getLocationUrl() {
        return this.f28197a.getHeaderField(this.f28198b);
    }

    @Override // xyz.adscope.common.network.connect.Connection
    public OutputStream getOutputStream() {
        return this.f28197a.getOutputStream();
    }

    private static boolean a(String str, int i) {
        return !Request.Method.HEAD.equalsIgnoreCase(str) && a(i);
    }
}
