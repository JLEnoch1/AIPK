package xyz.adscope.common.network;

import android.text.TextUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.List;
import xyz.adscope.common.network.Params;
import xyz.adscope.common.network.util.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public class UrlBody extends BaseContent<StringBody> implements RequestBody {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Params f28090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Charset f28091c;
    private final String d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Charset f28092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f28093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Params.Builder f28094c;

        public UrlBody build() {
            return new UrlBody(this);
        }

        public Builder charset(Charset charset) {
            this.f28092a = charset;
            return this;
        }

        public Builder clearParams() {
            this.f28094c.clear();
            return this;
        }

        public Builder contentType(String str) {
            this.f28093b = str;
            return this;
        }

        public Builder param(String str, int i) {
            this.f28094c.add(str, i);
            return this;
        }

        public Builder params(Params params) {
            this.f28094c.add(params);
            return this;
        }

        public Builder removeParam(String str) {
            this.f28094c.remove(str);
            return this;
        }

        private Builder() {
            this.f28094c = Params.newBuilder();
        }

        public Builder param(String str, long j) {
            this.f28094c.add(str, j);
            return this;
        }

        public Builder param(String str, boolean z) {
            this.f28094c.add(str, z);
            return this;
        }

        public Builder param(String str, char c2) {
            this.f28094c.add(str, c2);
            return this;
        }

        public Builder param(String str, double d) {
            this.f28094c.add(str, d);
            return this;
        }

        public Builder param(String str, float f) {
            this.f28094c.add(str, f);
            return this;
        }

        public Builder param(String str, short s) {
            this.f28094c.add(str, s);
            return this;
        }

        public Builder param(String str, CharSequence charSequence) {
            this.f28094c.add(str, charSequence);
            return this;
        }

        public Builder param(String str, String str2) {
            this.f28094c.add(str, str2);
            return this;
        }

        public Builder param(String str, List<String> list) {
            this.f28094c.add(str, list);
            return this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // xyz.adscope.common.network.BaseContent
    protected void a(OutputStream outputStream) throws IOException {
        IOUtils.write(outputStream, this.f28090b.toString(true), this.f28091c);
    }

    @Override // xyz.adscope.common.network.Content
    public long contentLength() {
        return IOUtils.toByteArray(this.f28090b.toString(true), this.f28091c).length;
    }

    @Override // xyz.adscope.common.network.Content
    public String contentType() {
        return this.d + "; charset=" + this.f28091c.name();
    }

    public Params copyParams() {
        return this.f28090b;
    }

    public String toString() {
        return toString(false);
    }

    private UrlBody(Builder builder) {
        this.f28090b = builder.f28094c.build();
        this.f28091c = builder.f28092a == null ? Kalle.getConfig().getCharset() : builder.f28092a;
        this.d = TextUtils.isEmpty(builder.f28093b) ? Headers.VALUE_APPLICATION_URLENCODED : builder.f28093b;
    }

    public String toString(boolean z) {
        return this.f28090b.toString(z);
    }
}
