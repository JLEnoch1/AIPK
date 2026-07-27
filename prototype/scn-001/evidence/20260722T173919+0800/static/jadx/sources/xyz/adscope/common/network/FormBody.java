package xyz.adscope.common.network;

import android.text.TextUtils;
import com.baidu.mapapi.http.HttpClient;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.List;
import xyz.adscope.common.network.Params;
import xyz.adscope.common.network.util.IOUtils;
import xyz.adscope.common.network.util.LengthOutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class FormBody extends BaseContent<FormBody> implements RequestBody {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Charset f28052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28053c;
    private final Params d;
    private String e;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Charset f28054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f28055b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Params.Builder f28056c;

        public Builder binaries(String str, List<Binary> list) {
            this.f28056c.binaries(str, list);
            return this;
        }

        public Builder binary(String str, Binary binary) {
            this.f28056c.binary(str, binary);
            return this;
        }

        public FormBody build() {
            return new FormBody(this);
        }

        public Builder charset(Charset charset) {
            this.f28054a = charset;
            return this;
        }

        public Builder clearParams() {
            this.f28056c.clear();
            return this;
        }

        public Builder contentType(String str) {
            this.f28055b = str;
            return this;
        }

        public Builder file(String str, File file) {
            this.f28056c.file(str, file);
            return this;
        }

        public Builder files(String str, List<File> list) {
            this.f28056c.files(str, list);
            return this;
        }

        public Builder param(String str, int i) {
            this.f28056c.add(str, i);
            return this;
        }

        public Builder params(Params params) {
            this.f28056c.add(params);
            return this;
        }

        public Builder removeParam(String str) {
            this.f28056c.remove(str);
            return this;
        }

        private Builder() {
            this.f28056c = Params.newBuilder();
        }

        public Builder param(String str, long j) {
            this.f28056c.add(str, j);
            return this;
        }

        public Builder param(String str, boolean z) {
            this.f28056c.add(str, z);
            return this;
        }

        public Builder param(String str, char c2) {
            this.f28056c.add(str, c2);
            return this;
        }

        public Builder param(String str, double d) {
            this.f28056c.add(str, d);
            return this;
        }

        public Builder param(String str, float f) {
            this.f28056c.add(str, f);
            return this;
        }

        public Builder param(String str, short s) {
            this.f28056c.add(str, s);
            return this;
        }

        public Builder param(String str, CharSequence charSequence) {
            this.f28056c.add(str, charSequence);
            return this;
        }

        public Builder param(String str, String str2) {
            this.f28056c.add(str, str2);
            return this;
        }

        public Builder param(String str, List<String> list) {
            this.f28056c.add(str, list);
            return this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // xyz.adscope.common.network.BaseContent
    protected void a(OutputStream outputStream) throws IOException {
        for (String str : this.d.keySet()) {
            for (Object obj : this.d.get(str)) {
                if (obj instanceof String) {
                    a(outputStream, str, (String) obj);
                } else if (obj instanceof Binary) {
                    a(outputStream, str, (Binary) obj);
                }
            }
        }
        IOUtils.write(outputStream, HttpClient.NEWLINE, this.f28052b);
        IOUtils.write(outputStream, HttpClient.ENDFLAG + this.e + "--\r\n", this.f28052b);
    }

    @Override // xyz.adscope.common.network.Content
    public long contentLength() {
        LengthOutputStream lengthOutputStream = new LengthOutputStream();
        try {
            a(lengthOutputStream);
        } catch (IOException unused) {
        }
        return lengthOutputStream.getLength();
    }

    @Override // xyz.adscope.common.network.Content
    public String contentType() {
        return this.f28053c + "; boundary=" + this.e;
    }

    public Params copyParams() {
        return this.d;
    }

    private FormBody(Builder builder) {
        this.f28052b = builder.f28054a == null ? Kalle.getConfig().getCharset() : builder.f28054a;
        this.f28053c = TextUtils.isEmpty(builder.f28055b) ? Headers.VALUE_APPLICATION_FORM : builder.f28055b;
        this.d = builder.f28056c.build();
        this.e = a();
    }

    private void a(OutputStream outputStream, String str, String str2) throws IOException {
        IOUtils.write(outputStream, HttpClient.ENDFLAG + this.e + HttpClient.NEWLINE, this.f28052b);
        IOUtils.write(outputStream, "Content-Disposition: form-data; name=\"" + str + "\"", this.f28052b);
        IOUtils.write(outputStream, "\r\n\r\n", this.f28052b);
        IOUtils.write(outputStream, str2, this.f28052b);
        IOUtils.write(outputStream, HttpClient.NEWLINE, this.f28052b);
    }

    private void a(OutputStream outputStream, String str, Binary binary) throws IOException {
        IOUtils.write(outputStream, HttpClient.ENDFLAG + this.e + HttpClient.NEWLINE, this.f28052b);
        IOUtils.write(outputStream, "Content-Disposition: form-data; name=\"" + str + "\"", this.f28052b);
        IOUtils.write(outputStream, "; filename=\"" + binary.name() + "\"", this.f28052b);
        IOUtils.write(outputStream, HttpClient.NEWLINE, this.f28052b);
        IOUtils.write(outputStream, "Content-Type: " + binary.contentType() + "\r\n\r\n", this.f28052b);
        if (outputStream instanceof LengthOutputStream) {
            ((LengthOutputStream) outputStream).write(binary.contentLength());
        } else {
            binary.writeTo(outputStream);
        }
        IOUtils.write(outputStream, HttpClient.NEWLINE, this.f28052b);
    }

    private static String a() {
        StringBuilder sb = new StringBuilder("-------FormBoundary");
        for (int i = 1; i < 12; i++) {
            long jCurrentTimeMillis = System.currentTimeMillis() + ((long) i);
            long j = jCurrentTimeMillis % 3;
            if (j == 0) {
                sb.append(((char) jCurrentTimeMillis) % '\t');
            } else if (j == 1) {
                sb.append((char) ((jCurrentTimeMillis % 26) + 65));
            } else {
                sb.append((char) ((jCurrentTimeMillis % 26) + 97));
            }
        }
        return sb.toString();
    }
}
