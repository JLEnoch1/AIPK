package com.mob.tools.network;

import com.mob.tools.proguard.PublicMemberKeeper;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class ByteCounterInputStream extends InputStream implements PublicMemberKeeper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f13901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f13902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private OnReadListener f13903c;

    public ByteCounterInputStream(InputStream inputStream) {
        this.f13901a = inputStream;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f13901a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f13901a.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f13901a.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f13901a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i = this.f13901a.read();
        if (i >= 0) {
            long j = this.f13902b + 1;
            this.f13902b = j;
            OnReadListener onReadListener = this.f13903c;
            if (onReadListener != null) {
                onReadListener.onRead(j);
            }
        }
        return i;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f13901a.reset();
        this.f13902b = 0L;
    }

    public void setOnInputStreamReadListener(OnReadListener onReadListener) {
        this.f13903c = onReadListener;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        return this.f13901a.skip(j);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f13901a.read(bArr, i, i2);
        if (i3 > 0) {
            long j = this.f13902b + ((long) i3);
            this.f13902b = j;
            OnReadListener onReadListener = this.f13903c;
            if (onReadListener != null) {
                onReadListener.onRead(j);
            }
        }
        return i3;
    }
}
