package d5;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
abstract class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f9410a;

    public c(b bVar) {
        this.f9410a = bVar;
    }

    protected void a() {
        this.f9410a.a();
    }

    public long b() {
        return this.f9410a.c();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f9410a.close();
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
        this.f9410a.write(bArr, i6, i7);
    }
}
