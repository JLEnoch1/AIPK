package xyz.adscope.common.network;

import java.util.List;
import xyz.adscope.common.network.Request;
import xyz.adscope.common.network.Url;

/* JADX INFO: loaded from: classes6.dex */
public class UrlRequest extends Request {
    private final Url i;

    public static class Api<T extends Api<T>> extends Request.Api<T> {
        private Url.Builder i;

        protected Api(Url url, RequestMethod requestMethod) {
            super(requestMethod);
            Url.Builder builder = url.builder();
            this.i = builder;
            builder.addQuery(Kalle.getConfig().getParams());
        }

        public T params(Params params) {
            this.i.addQuery(params);
            return this;
        }

        public T setParams(Params params) {
            this.i.setQuery(params);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T clearParams() {
            this.i.clearQuery();
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T removeParam(String str) {
            this.i.removeQuery(str);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public /* bridge */ /* synthetic */ Request.Api param(String str, List list) {
            return param(str, (List<String>) list);
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T path(int i) {
            this.i.addPath(i);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T path(long j) {
            this.i.addPath(j);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T param(String str, int i) {
            this.i.addQuery(str, i);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T path(boolean z) {
            this.i.addPath(z);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T param(String str, long j) {
            this.i.addQuery(str, j);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T path(char c2) {
            this.i.addPath(c2);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T param(String str, boolean z) {
            this.i.addQuery(str, z);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T path(double d) {
            this.i.addPath(d);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T param(String str, char c2) {
            this.i.addQuery(str, c2);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T path(float f) {
            this.i.addPath(f);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T param(String str, double d) {
            this.i.addQuery(str, d);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T path(String str) {
            this.i.addPath(str);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T param(String str, float f) {
            this.i.addQuery(str, f);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T param(String str, short s) {
            this.i.addQuery(str, s);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T param(String str, String str2) {
            this.i.addQuery(str, str2);
            return this;
        }

        @Override // xyz.adscope.common.network.Request.Api
        public T param(String str, List<String> list) {
            this.i.addQuery(str, list);
            return this;
        }
    }

    public static class Builder extends Api<Builder> {
        public UrlRequest build() {
            return new UrlRequest(this);
        }

        private Builder(Url url, RequestMethod requestMethod) {
            super(url, requestMethod);
        }
    }

    protected UrlRequest(Api api) {
        super(api);
        this.i = api.i.build();
    }

    public static Builder newBuilder(String str, RequestMethod requestMethod) {
        return newBuilder(Url.newBuilder(str).build(), requestMethod);
    }

    @Override // xyz.adscope.common.network.Request
    public RequestBody body() {
        throw new AssertionError("It should not be called.");
    }

    @Override // xyz.adscope.common.network.Request
    public Params copyParams() {
        return this.i.getParams();
    }

    @Override // xyz.adscope.common.network.Request
    public Url url() {
        return this.i;
    }

    public static Builder newBuilder(Url url, RequestMethod requestMethod) {
        return new Builder(url, requestMethod);
    }

    @Deprecated
    public static Builder newBuilder(Url.Builder builder, RequestMethod requestMethod) {
        return newBuilder(builder.build(), requestMethod);
    }
}
