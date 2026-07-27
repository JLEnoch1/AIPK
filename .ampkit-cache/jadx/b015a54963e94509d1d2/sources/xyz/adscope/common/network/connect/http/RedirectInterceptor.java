package xyz.adscope.common.network.connect.http;

import xyz.adscope.common.network.BodyRequest;
import xyz.adscope.common.network.Headers;
import xyz.adscope.common.network.Request;
import xyz.adscope.common.network.RequestMethod;
import xyz.adscope.common.network.Response;
import xyz.adscope.common.network.Url;
import xyz.adscope.common.network.UrlRequest;
import xyz.adscope.common.network.connect.Interceptor;
import xyz.adscope.common.network.util.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public class RedirectInterceptor implements Interceptor {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // xyz.adscope.common.network.connect.Interceptor
    public Response intercept(Chain chain) {
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        if (!responseProceed.isRedirect()) {
            return responseProceed;
        }
        Url urlLocation = request.url().location(responseProceed.headers().getLocation());
        Headers headers = request.headers();
        headers.remove("Cookie");
        RequestMethod requestMethodMethod = request.method();
        Request requestBuild = requestMethodMethod.allowBody() ? ((BodyRequest.Builder) BodyRequest.newBuilder(urlLocation, requestMethodMethod).setHeaders(headers)).setParams(request.copyParams()).body(request.body()).build() : ((UrlRequest.Builder) UrlRequest.newBuilder(urlLocation, requestMethodMethod).setHeaders(headers)).build();
        IOUtils.closeQuietly(responseProceed);
        return chain.proceed(requestBuild);
    }
}
