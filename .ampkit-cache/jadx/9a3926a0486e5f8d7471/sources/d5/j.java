package d5;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
class j extends OutputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OutputStream f9422b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f9421a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9423c = false;

    public j(OutputStream outputStream) {
        this.f9422b = outputStream;
    }

    public void a() {
        this.f9423c = true;
    }

    public long b() {
        return this.f9421a;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream
    public void write(int i6) throws IOException {
        write(new byte[]{(byte) i6});
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i6, int i7) throws IOException {
        if (this.f9423c) {
            throw new IllegalStateException("ZipEntryOutputStream is closed");
        }
        this.f9422b.write(bArr, i6, i7);
        this.f9421a += (long) i7;
    }
}
