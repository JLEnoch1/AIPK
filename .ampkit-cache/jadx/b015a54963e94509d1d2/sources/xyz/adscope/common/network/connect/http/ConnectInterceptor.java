package xyz.adscope.common.network.connect.http;

import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import xyz.adscope.common.network.Headers;
import xyz.adscope.common.network.Kalle;
import xyz.adscope.common.network.Request;
import xyz.adscope.common.network.RequestBody;
import xyz.adscope.common.network.Response;
import xyz.adscope.common.network.connect.ConnectFactory;
import xyz.adscope.common.network.connect.Connection;
import xyz.adscope.common.network.connect.Interceptor;
import xyz.adscope.common.network.connect.Network;
import xyz.adscope.common.network.connect.StreamBody;
import xyz.adscope.common.network.cookie.CookieManager;
import xyz.adscope.common.network.exception.ConnectException;
import xyz.adscope.common.network.exception.ConnectTimeoutError;
import xyz.adscope.common.network.exception.HostError;
import xyz.adscope.common.network.exception.ReadException;
import xyz.adscope.common.network.exception.ReadTimeoutError;
import xyz.adscope.common.network.exception.URLError;
import xyz.adscope.common.network.exception.WriteException;
import xyz.adscope.common.network.util.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
class ConnectInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CookieManager f28109a = new CookieManager(Kalle.getConfig().getCookieStore());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConnectFactory f28110b = Kalle.getConfig().getConnectFactory();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Network f28111c = Kalle.getConfig().getNetwork();
    private Connection d;
    private boolean e;

    ConnectInterceptor() {
    }

    private Connection a(Request request) throws ConnectException {
        try {
            Headers headers = request.headers();
            URI uri = new URI(request.url().toString());
            List<String> list = this.f28109a.get(uri);
            if (list != null && !list.isEmpty()) {
                headers.add("Cookie", list);
            }
            headers.set("Host", uri.getHost());
            return this.f28110b.connect(request);
        } catch (MalformedURLException e) {
            throw new URLError(String.format("The url is malformed: %1$s.", request.url()), e);
        } catch (SocketTimeoutException e2) {
            throw new ConnectTimeoutError(String.format("Connect time out: %1$s.", request.url()), e2);
        } catch (URISyntaxException e3) {
            throw new URLError(String.format("The url syntax error: %1$s.", request.url()), e3);
        } catch (UnknownHostException e4) {
            throw new HostError(String.format("Hostname can not be resolved: %1$s.", request.url()), e4);
        } catch (Exception e5) {
            throw new ConnectException(String.format("An unknown exception: %1$s.", request.url()), e5);
        }
    }

    private Response b(Request request) throws ReadException {
        try {
            int code = this.d.getCode();
            Headers headersA = a(this.d.getHeaders());
            List<String> list = headersA.get("Set-Cookie");
            if (list != null && !list.isEmpty()) {
                this.f28109a.add(URI.create(request.url().toString()), list);
            }
            return Response.newBuilder().code(code).headers(headersA).body(new StreamBody(headersA.getContentType(), this.d.getInputStream())).locationUrl(code == 302 ? this.d.getLocationUrl() : "").build();
        } catch (SocketTimeoutException e) {
            throw new ReadTimeoutError(String.format("Read data time out: %1$s.", request.url()), e);
        } catch (Exception e2) {
            throw new ReadException(e2);
        }
    }

    public void cancel() {
        this.e = true;
        Connection connection = this.d;
        if (connection != null) {
            connection.disconnect();
        }
    }

    @Override // xyz.adscope.common.network.connect.Interceptor
    public Response intercept(Chain chain) throws WriteException {
        if (this.e) {
            throw new CancellationException("The request has been cancelled.");
        }
        Request request = chain.request();
        if (request.method().allowBody()) {
            Headers headers = request.headers();
            RequestBody requestBodyBody = request.body();
            headers.set("Content-Length", Long.toString(requestBodyBody.contentLength()));
            headers.set("Content-Type", requestBodyBody.contentType());
            this.d = a(request);
            a(requestBodyBody);
        } else {
            this.d = a(request);
        }
        return b(request);
    }

    private void a(RequestBody requestBody) throws WriteException {
        try {
            OutputStream outputStream = this.d.getOutputStream();
            requestBody.writeTo(IOUtils.toBufferedOutputStream(outputStream));
            IOUtils.closeQuietly(outputStream);
        } catch (Exception e) {
            throw new WriteException(e);
        }
    }

    private Headers a(Map<String, List<String>> map) {
        Headers headers = new Headers();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            headers.add(entry.getKey(), entry.getValue());
        }
        return headers;
    }
}
