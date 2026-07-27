package okhttp3.internal.http;

import h4.b;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.l;
import kotlin.text.w;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.http2.ConnectionShutdownException;
import okio.BufferedSink;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class CallServerInterceptor implements Interceptor {
    private final boolean forWebSocket;

    public CallServerInterceptor(boolean z5) {
        this.forWebSocket = z5;
    }

    private final boolean shouldIgnoreAndWaitForRealResponse(int i6) {
        if (i6 == 100) {
            return true;
        }
        return 102 <= i6 && i6 < 200;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a5  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22, types: [okhttp3.Response$Builder] */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object, okhttp3.Response$Builder] */
    /* JADX WARN: Type inference failed for: r9v5, types: [okhttp3.Response$Builder] */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Response intercept(Interceptor.Chain chain) throws IOException {
        ?? PermitsRequestBody;
        boolean z5;
        ?? responseHeaders;
        ?? r9;
        l.d(chain, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Exchange exchange$okhttp = realInterceptorChain.getExchange$okhttp();
        l.b(exchange$okhttp);
        Request request$okhttp = realInterceptorChain.getRequest$okhttp();
        RequestBody requestBodyBody = request$okhttp.body();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lValueOf = null;
        try {
            exchange$okhttp.writeRequestHeaders(request$okhttp);
            PermitsRequestBody = HttpMethod.permitsRequestBody(request$okhttp.method());
        } catch (IOException e6) {
            e = e6;
            PermitsRequestBody = 0;
        }
        try {
            if (PermitsRequestBody == 0 || requestBodyBody == null) {
                exchange$okhttp.noRequestBody();
                PermitsRequestBody = 0;
                z5 = true;
            } else {
                if (w.l("100-continue", request$okhttp.header("Expect"), true)) {
                    exchange$okhttp.flushRequest();
                    PermitsRequestBody = exchange$okhttp.readResponseHeaders(true);
                    try {
                        exchange$okhttp.responseHeadersStart();
                        z5 = false;
                        r9 = PermitsRequestBody;
                    } catch (IOException e7) {
                        e = e7;
                        z5 = true;
                        if (!(e instanceof ConnectionShutdownException)) {
                            throw e;
                        }
                        responseHeaders = PermitsRequestBody;
                        if (!exchange$okhttp.getHasFailure$okhttp()) {
                            throw e;
                        }
                    }
                } else {
                    r9 = 0;
                    z5 = true;
                }
                if (r9 != 0) {
                    exchange$okhttp.noRequestBody();
                    PermitsRequestBody = r9;
                    if (!exchange$okhttp.getConnection$okhttp().isMultiplexed$okhttp()) {
                        exchange$okhttp.noNewExchangesOnConnection();
                        PermitsRequestBody = r9;
                    }
                } else if (requestBodyBody.isDuplex()) {
                    exchange$okhttp.flushRequest();
                    requestBodyBody.writeTo(Okio.buffer(exchange$okhttp.createRequestBody(request$okhttp, true)));
                    PermitsRequestBody = r9;
                } else {
                    BufferedSink bufferedSinkBuffer = Okio.buffer(exchange$okhttp.createRequestBody(request$okhttp, false));
                    requestBodyBody.writeTo(bufferedSinkBuffer);
                    bufferedSinkBuffer.close();
                    PermitsRequestBody = r9;
                }
            }
            if (requestBodyBody == null || !requestBodyBody.isDuplex()) {
                exchange$okhttp.finishRequest();
            }
            e = null;
            responseHeaders = PermitsRequestBody;
        } catch (IOException e8) {
            e = e8;
            if (!(e instanceof ConnectionShutdownException)) {
            }
        }
        if (responseHeaders == 0) {
            try {
                responseHeaders = exchange$okhttp.readResponseHeaders(false);
                l.b(responseHeaders);
                if (z5) {
                    exchange$okhttp.responseHeadersStart();
                    z5 = false;
                }
            } catch (IOException e9) {
                if (e == null) {
                    throw e9;
                }
                b.a(e, e9);
                throw e;
            }
        }
        Response responseBuild = responseHeaders.request(request$okhttp).handshake(exchange$okhttp.getConnection$okhttp().handshake()).sentRequestAtMillis(jCurrentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
        int iCode = responseBuild.code();
        if (shouldIgnoreAndWaitForRealResponse(iCode)) {
            Response.Builder responseHeaders2 = exchange$okhttp.readResponseHeaders(false);
            l.b(responseHeaders2);
            if (z5) {
                exchange$okhttp.responseHeadersStart();
            }
            responseBuild = responseHeaders2.request(request$okhttp).handshake(exchange$okhttp.getConnection$okhttp().handshake()).sentRequestAtMillis(jCurrentTimeMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
            iCode = responseBuild.code();
        }
        exchange$okhttp.responseHeadersEnd(responseBuild);
        Response responseBuild2 = ((this.forWebSocket && iCode == 101) ? responseBuild.newBuilder().body(Util.EMPTY_RESPONSE) : responseBuild.newBuilder().body(exchange$okhttp.openResponseBody(responseBuild))).build();
        if (w.l("close", responseBuild2.request().header("Connection"), true) || w.l("close", Response.header$default(responseBuild2, "Connection", null, 2, null), true)) {
            exchange$okhttp.noNewExchangesOnConnection();
        }
        if (iCode == 204 || iCode == 205) {
            ResponseBody responseBodyBody = responseBuild2.body();
            if ((responseBodyBody == null ? -1L : responseBodyBody.contentLength()) > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("HTTP ");
                sb.append(iCode);
                sb.append(" had non-zero Content-Length: ");
                ResponseBody responseBodyBody2 = responseBuild2.body();
                if (responseBodyBody2 != null) {
                    lValueOf = Long.valueOf(responseBodyBody2.contentLength());
                }
                sb.append(lValueOf);
                throw new ProtocolException(sb.toString());
            }
        }
        return responseBuild2;
    }
}
