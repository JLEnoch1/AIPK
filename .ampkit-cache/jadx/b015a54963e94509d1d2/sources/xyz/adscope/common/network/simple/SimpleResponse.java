package xyz.adscope.common.network.simple;

import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes6.dex */
public final class SimpleResponse<Succeed, Failed> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Headers f28179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f28180c;
    private final Succeed d;
    private final Failed e;

    public static final class Builder<Succeed, Failed> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f28181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Headers f28182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f28183c;
        private Failed d;
        private Succeed e;

        public SimpleResponse<Succeed, Failed> build() {
            return new SimpleResponse<>(this);
        }

        public Builder<Succeed, Failed> code(int i) {
            this.f28181a = i;
            return this;
        }

        public Builder<Succeed, Failed> failed(Failed failed) {
            this.d = failed;
            return this;
        }

        public Builder<Succeed, Failed> fromCache(boolean z) {
            this.f28183c = z;
            return this;
        }

        public Builder<Succeed, Failed> headers(Headers headers) {
            this.f28182b = headers;
            return this;
        }

        public Builder<Succeed, Failed> succeed(Succeed succeed) {
            this.e = succeed;
            return this;
        }

        private Builder() {
        }
    }

    public static <Succeed, Failed> Builder<Succeed, Failed> newBuilder() {
        return new Builder<>();
    }

    public int code() {
        return this.f28178a;
    }

    public Failed failed() {
        return this.e;
    }

    public boolean fromCache() {
        return this.f28180c;
    }

    public Headers headers() {
        return this.f28179b;
    }

    public boolean isSucceed() {
        return this.e == null || this.d != null;
    }

    public Succeed succeed() {
        return this.d;
    }

    private SimpleResponse(Builder<Succeed, Failed> builder) {
        this.f28178a = ((Builder) builder).f28181a;
        this.f28179b = ((Builder) builder).f28182b;
        this.f28180c = ((Builder) builder).f28183c;
        this.d = (Succeed) ((Builder) builder).e;
        this.e = (Failed) ((Builder) builder).d;
    }
}
