package xyz.adscope.common.network.connect.http;

import java.util.List;
import xyz.adscope.common.network.Request;
import xyz.adscope.common.network.Response;
import xyz.adscope.common.network.connect.Interceptor;

/* JADX INFO: loaded from: classes6.dex */
class AppChain implements Chain {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Interceptor> f28102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Request f28104c;
    private Call d;

    AppChain(List<Interceptor> list, int i, Request request, Call call) {
        this.f28102a = list;
        this.f28103b = i;
        this.f28104c = request;
        this.d = call;
    }

    @Override // xyz.adscope.common.network.connect.http.Chain
    public Call call() {
        return this.d;
    }

    @Override // xyz.adscope.common.network.connect.http.Chain
    public Call newCall() {
        return this.d;
    }

    @Override // xyz.adscope.common.network.connect.http.Chain
    public Response proceed(Request request) {
        return this.f28102a.get(this.f28103b).intercept(new AppChain(this.f28102a, this.f28103b + 1, request, this.d));
    }

    @Override // xyz.adscope.common.network.connect.http.Chain
    public Request request() {
        return this.f28104c;
    }
}
