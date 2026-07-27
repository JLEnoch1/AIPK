package xyz.adscope.common.network.connect;

import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import xyz.adscope.common.network.Headers;
import xyz.adscope.common.network.ResponseBody;
import xyz.adscope.common.network.util.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public class StreamBody implements ResponseBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f28100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InputStream f28101b;

    public StreamBody(String str, InputStream inputStream) {
        this.f28100a = str;
        this.f28101b = inputStream;
    }

    @Override // xyz.adscope.common.network.ResponseBody
    public byte[] byteArray() {
        return IOUtils.toByteArray(this.f28101b);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f28101b.close();
    }

    @Override // xyz.adscope.common.network.ResponseBody
    public InputStream stream() {
        return this.f28101b;
    }

    @Override // xyz.adscope.common.network.ResponseBody
    public String string() {
        String subValue = Headers.parseSubValue(this.f28100a, "charset", null);
        return TextUtils.isEmpty(subValue) ? IOUtils.toString(this.f28101b) : IOUtils.toString(this.f28101b, subValue);
    }
}
