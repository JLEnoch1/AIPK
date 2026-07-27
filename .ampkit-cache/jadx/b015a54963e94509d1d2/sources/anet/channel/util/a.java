package anet.channel.util;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class a extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f1747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1748b = 0;

    public a(InputStream inputStream) {
        this.f1747a = null;
        if (inputStream == null) {
            throw new NullPointerException("input stream cannot be null");
        }
        this.f1747a = inputStream;
    }

    public long a() {
        return this.f1748b;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        this.f1748b++;
        return this.f1747a.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f1747a.read(bArr, i, i2);
        if (i3 != -1) {
            this.f1748b += (long) i3;
        }
        return i3;
    }
}
