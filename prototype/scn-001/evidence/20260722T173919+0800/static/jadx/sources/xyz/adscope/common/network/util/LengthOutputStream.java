package xyz.adscope.common.network.util;

import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public class LengthOutputStream extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicLong f28199a = new AtomicLong(0);

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }

    public long getLength() {
        return this.f28199a.get();
    }

    public void write(long j) {
        this.f28199a.addAndGet(j);
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.f28199a.addAndGet(1L);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f28199a.addAndGet(bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        this.f28199a.addAndGet(i2);
    }
}
