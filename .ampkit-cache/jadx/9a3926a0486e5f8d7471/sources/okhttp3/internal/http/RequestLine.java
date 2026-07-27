package okhttp3.internal.http;

import java.net.Proxy;
import kotlin.jvm.internal.l;
import okhttp3.HttpUrl;
import okhttp3.Request;

/* JADX INFO: loaded from: classes.dex */
public final class RequestLine {
    public static final RequestLine INSTANCE = new RequestLine();

    private RequestLine() {
    }

    private final boolean includeAuthorityInRequestLine(Request request, Proxy.Type type) {
        return !request.isHttps() && type == Proxy.Type.HTTP;
    }

    public final String get(Request request, Proxy.Type type) {
        l.d(request, "request");
        l.d(type, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(request.method());
        sb.append(' ');
        RequestLine requestLine = INSTANCE;
        boolean zIncludeAuthorityInRequestLine = requestLine.includeAuthorityInRequestLine(request, type);
        HttpUrl httpUrlUrl = request.url();
        if (zIncludeAuthorityInRequestLine) {
            sb.append(httpUrlUrl);
        } else {
            sb.append(requestLine.requestPath(httpUrlUrl));
        }
        sb.append(" HTTP/1.1");
        String string = sb.toString();
        l.c(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final String requestPath(HttpUrl httpUrl) {
        l.d(httpUrl, "url");
        String strEncodedPath = httpUrl.encodedPath();
        String strEncodedQuery = httpUrl.encodedQuery();
        if (strEncodedQuery == null) {
            return strEncodedPath;
        }
        return strEncodedPath + '?' + ((Object) strEncodedQuery);
    }
}
