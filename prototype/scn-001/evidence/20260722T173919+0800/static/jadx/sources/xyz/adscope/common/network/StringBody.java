package xyz.adscope.common.network;

import android.text.TextUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import xyz.adscope.common.network.util.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public class StringBody extends BaseContent<StringBody> implements RequestBody {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Charset f28083c;
    private final String d;

    public StringBody(String str) {
        this(str, Kalle.getConfig().getCharset());
    }

    @Override // xyz.adscope.common.network.BaseContent
    protected void a(OutputStream outputStream) throws IOException {
        IOUtils.write(outputStream, this.f28082b, this.f28083c);
    }

    @Override // xyz.adscope.common.network.Content
    public long contentLength() {
        if (TextUtils.isEmpty(this.f28082b)) {
            return 0L;
        }
        return IOUtils.toByteArray(this.f28082b, this.f28083c).length;
    }

    @Override // xyz.adscope.common.network.Content
    public String contentType() {
        return this.d + "; charset=" + this.f28083c.name();
    }

    public String toString() {
        return this.f28082b;
    }

    public StringBody(String str, Charset charset) {
        this(str, charset, "application/octet-stream");
    }

    public StringBody(String str, String str2) {
        this(str, Kalle.getConfig().getCharset(), str2);
    }

    public StringBody(String str, Charset charset, String str2) {
        this.f28082b = str;
        this.f28083c = charset;
        this.d = str2;
    }
}
