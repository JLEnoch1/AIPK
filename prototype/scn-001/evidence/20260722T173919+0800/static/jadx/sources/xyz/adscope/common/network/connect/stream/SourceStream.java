package xyz.adscope.common.network.connect.stream;

import java.io.IOException;
import java.io.InputStream;
import xyz.adscope.common.network.connect.Connection;
import xyz.adscope.common.network.util.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public class SourceStream extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Connection f28116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InputStream f28117b;

    public SourceStream(Connection connection, InputStream inputStream) {
        this.f28116a = connection;
        this.f28117b = inputStream;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f28117b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        IOUtils.closeQuietly(this.f28117b);
        IOUtils.closeQuietly(this.f28116a);
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        this.f28117b.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f28117b.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        return this.f28117b.read();
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.f28117b.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        return this.f28117b.skip(j);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return this.f28117b.read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        return this.f28117b.read(bArr, i, i2);
    }
}
