package xyz.adscope.common.network.simple;

import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import xyz.adscope.common.network.Headers;
import xyz.adscope.common.network.ResponseBody;
import xyz.adscope.common.network.util.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public class ByteArrayBody implements ResponseBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f28162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f28163b;

    public ByteArrayBody(String str, byte[] bArr) {
        this.f28162a = str;
        this.f28163b = bArr;
    }

    @Override // xyz.adscope.common.network.ResponseBody
    public byte[] byteArray() {
        return this.f28163b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f28163b = null;
    }

    @Override // xyz.adscope.common.network.ResponseBody
    public InputStream stream() {
        return new ByteArrayInputStream(this.f28163b);
    }

    @Override // xyz.adscope.common.network.ResponseBody
    public String string() {
        String subValue = Headers.parseSubValue(this.f28162a, "charset", null);
        return TextUtils.isEmpty(subValue) ? IOUtils.toString(this.f28163b) : IOUtils.toString(this.f28163b, subValue);
    }
}
