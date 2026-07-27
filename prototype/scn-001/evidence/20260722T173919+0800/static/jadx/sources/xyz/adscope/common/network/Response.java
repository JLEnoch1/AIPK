package xyz.adscope.common.network;

import java.io.Closeable;
import xyz.adscope.common.network.util.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class Response implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Headers f28077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ResponseBody f28078c;
    private final String d;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f28079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Headers f28080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ResponseBody f28081c;
        private String d;

        public Builder body(ResponseBody responseBody) {
            this.f28081c = responseBody;
            return this;
        }

        public Response build() {
            return new Response(this);
        }

        public Builder code(int i) {
            this.f28079a = i;
            return this;
        }

        public Builder headers(Headers headers) {
            this.f28080b = headers;
            return this;
        }

        public Builder locationUrl(String str) {
            this.d = str;
            return this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public ResponseBody body() {
        return this.f28078c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        IOUtils.closeQuietly(this.f28078c);
    }

    public int code() {
        return this.f28076a;
    }

    public Headers headers() {
        return this.f28077b;
    }

    public boolean isRedirect() {
        int i = this.f28076a;
        if (i == 307 || i == 308) {
            return true;
        }
        switch (i) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    public String locationUrl() {
        return this.d;
    }

    private Response(Builder builder) {
        this.f28076a = builder.f28079a;
        this.f28077b = builder.f28080b;
        this.f28078c = builder.f28081c;
        this.d = builder.d;
    }
}
