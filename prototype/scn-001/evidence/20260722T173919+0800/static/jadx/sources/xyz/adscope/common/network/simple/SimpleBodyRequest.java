package xyz.adscope.common.network.simple;

import android.text.TextUtils;
import java.lang.reflect.Type;
import xyz.adscope.common.network.BodyRequest;
import xyz.adscope.common.network.Canceller;
import xyz.adscope.common.network.RequestMethod;
import xyz.adscope.common.network.Url;
import xyz.adscope.common.network.simple.cache.CacheMode;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleBodyRequest extends BodyRequest implements SimpleRequest {
    private final CacheMode l;
    private final String m;
    private final Converter n;

    public static class Api extends BodyRequest.Api<Api> {
        private CacheMode l;
        private String m;
        private Converter n;

        public Api cacheKey(String str) {
            this.m = str;
            return this;
        }

        public Api cacheMode(CacheMode cacheMode) {
            this.l = cacheMode;
            return this;
        }

        public Api converter(Converter converter) {
            this.n = converter;
            return this;
        }

        public <S, F> SimpleResponse<S, F> perform(Type type, Type type2) {
            return RequestManager.getInstance().perform(new SimpleBodyRequest(this), type, type2);
        }

        private Api(Url url, RequestMethod requestMethod) {
            super(url, requestMethod);
        }

        public <S, F> Canceller perform(Callback<S, F> callback) {
            return RequestManager.getInstance().perform(new SimpleBodyRequest(this), callback);
        }
    }

    public static Api newApi(Url url, RequestMethod requestMethod) {
        return new Api(url, requestMethod);
    }

    @Override // xyz.adscope.common.network.simple.SimpleRequest
    public String cacheKey() {
        return this.m;
    }

    @Override // xyz.adscope.common.network.simple.SimpleRequest
    public CacheMode cacheMode() {
        return this.l;
    }

    @Override // xyz.adscope.common.network.simple.SimpleRequest
    public Converter converter() {
        return this.n;
    }

    private SimpleBodyRequest(Api api) {
        super(api);
        this.l = api.l == null ? CacheMode.HTTP : api.l;
        this.m = TextUtils.isEmpty(api.m) ? url().toString() : api.m;
        this.n = api.n;
    }
}
