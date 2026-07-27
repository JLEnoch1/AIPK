package xyz.adscope.common.network.util;

import java.io.IOException;
import java.io.OutputStream;
import xyz.adscope.common.network.Content;
import xyz.adscope.common.network.ProgressBar;

/* JADX INFO: loaded from: classes6.dex */
public class ProgressOutputStream<T extends Content> extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f28202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f28203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ProgressBar<T> f28204c;
    private long d;
    private long e;
    private int f;

    public ProgressOutputStream(OutputStream outputStream, T t, ProgressBar<T> progressBar) {
        this.f28202a = outputStream;
        this.f28203b = t;
        this.f28204c = progressBar;
        this.d = t.contentLength();
    }

    private void a() {
        int i;
        long j = this.d;
        if (j <= 0 || (i = (int) ((this.e * 100) / j)) <= this.f || i % 2 != 0) {
            return;
        }
        this.f = i;
        this.f28204c.progress(this.f28203b, i);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f28202a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f28202a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.f28202a.write(i);
        this.e++;
        a();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f28202a.write(bArr);
        this.e += (long) bArr.length;
        a();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.f28202a.write(bArr, i, i2);
        this.e += (long) i2;
        a();
    }
}
