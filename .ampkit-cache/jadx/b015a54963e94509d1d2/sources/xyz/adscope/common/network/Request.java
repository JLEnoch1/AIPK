package xyz.adscope.common.network;

import java.net.Proxy;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RequestMethod f28067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Headers f28068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Proxy f28069c;
    private final SSLSocketFactory d;
    private final HostnameVerifier e;
    private final int f;
    private final int g;
    private final Object h;

    public static abstract class Api<T extends Api<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RequestMethod f28070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Headers f28071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Proxy f28072c;
        private SSLSocketFactory d;
        private HostnameVerifier e;
        private int f;
        private int g;
        private Object h;

        protected Api(RequestMethod requestMethod) {
            Headers headers = new Headers();
            this.f28071b = headers;
            this.f28072c = Kalle.getConfig().getProxy();
            this.d = Kalle.getConfig().getSSLSocketFactory();
            this.e = Kalle.getConfig().getHostnameVerifier();
            this.f = Kalle.getConfig().getConnectTimeout();
            this.g = Kalle.getConfig().getReadTimeout();
            this.f28070a = requestMethod;
            headers.add(Kalle.getConfig().getHeaders());
        }

        public T addHeader(String str, String str2) {
            this.f28071b.add(str, str2);
            return this;
        }

        public T clearHeaders() {
            this.f28071b.clear();
            return this;
        }

        public abstract T clearParams();

        public T connectTimeout(int i, TimeUnit timeUnit) {
            this.f = (int) Math.min(timeUnit.toMillis(i), 2147483647L);
            return this;
        }

        public T hostnameVerifier(HostnameVerifier hostnameVerifier) {
            this.e = hostnameVerifier;
            return this;
        }

        public abstract T param(String str, char c2);

        public abstract T param(String str, double d);

        public abstract T param(String str, float f);

        public abstract T param(String str, int i);

        public abstract T param(String str, long j);

        public abstract T param(String str, String str2);

        public abstract T param(String str, List<String> list);

        public abstract T param(String str, short s);

        public abstract T param(String str, boolean z);

        public abstract T path(char c2);

        public abstract T path(double d);

        public abstract T path(float f);

        public abstract T path(int i);

        public abstract T path(long j);

        public abstract T path(String str);

        public abstract T path(boolean z);

        public T proxy(Proxy proxy) {
            this.f28072c = proxy;
            return this;
        }

        public T readTimeout(int i, TimeUnit timeUnit) {
            this.g = (int) Math.min(timeUnit.toMillis(i), 2147483647L);
            return this;
        }

        public T removeHeader(String str) {
            this.f28071b.remove(str);
            return this;
        }

        public abstract T removeParam(String str);

        public T setHeader(String str, String str2) {
            this.f28071b.set(str, str2);
            return this;
        }

        public T setHeaders(Headers headers) {
            this.f28071b.set(headers);
            return this;
        }

        public T sslSocketFactory(SSLSocketFactory sSLSocketFactory) {
            this.d = sSLSocketFactory;
            return this;
        }

        public T tag(Object obj) {
            this.h = obj;
            return this;
        }
    }

    protected <T extends Api<T>> Request(Api<T> api) {
        this.f28067a = ((Api) api).f28070a;
        this.f28068b = ((Api) api).f28071b;
        this.f28069c = ((Api) api).f28072c;
        this.d = ((Api) api).d;
        this.e = ((Api) api).e;
        this.f = ((Api) api).f;
        this.g = ((Api) api).g;
        this.h = ((Api) api).h;
    }

    public abstract RequestBody body();

    public int connectTimeout() {
        return this.f;
    }

    public abstract Params copyParams();

    public Headers headers() {
        return this.f28068b;
    }

    public HostnameVerifier hostnameVerifier() {
        return this.e;
    }

    public RequestMethod method() {
        return this.f28067a;
    }

    public Proxy proxy() {
        return this.f28069c;
    }

    public int readTimeout() {
        return this.g;
    }

    public SSLSocketFactory sslSocketFactory() {
        return this.d;
    }

    public Object tag() {
        return this.h;
    }

    public abstract Url url();
}
