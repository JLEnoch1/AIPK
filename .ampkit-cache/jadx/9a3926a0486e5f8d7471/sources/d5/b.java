package d5;

import e5.q;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
abstract class b extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j f9408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x4.c f9409b;

    public b(j jVar, q qVar, char[] cArr) {
        this.f9408a = jVar;
        this.f9409b = d(jVar, qVar, cArr);
    }

    public void a() {
        this.f9408a.a();
    }

    protected x4.c b() {
        return this.f9409b;
    }

    public long c() {
        return this.f9408a.b();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f9408a.close();
    }

    protected abstract x4.c d(OutputStream outputStream, q qVar, char[] cArr);

    public void e(byte[] bArr) throws IOException {
        this.f9408a.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(int i6) throws IOException {
        this.f9408a.write(i6);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f9408a.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i6, int i7) throws IOException {
        this.f9409b.a(bArr, i6, i7);
        this.f9408a.write(bArr, i6, i7);
    }
}
