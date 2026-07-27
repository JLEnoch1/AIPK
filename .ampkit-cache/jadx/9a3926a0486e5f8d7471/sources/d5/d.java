package d5;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class d extends OutputStream implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f9411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f9412b = 0;

    public d(OutputStream outputStream) {
        this.f9411a = outputStream;
    }

    @Override // d5.g
    public int a() {
        if (g()) {
            return ((h) this.f9411a).a();
        }
        return 0;
    }

    @Override // d5.g
    public long b() {
        OutputStream outputStream = this.f9411a;
        return outputStream instanceof h ? ((h) outputStream).b() : this.f9412b;
    }

    public boolean c(int i6) {
        if (g()) {
            return ((h) this.f9411a).c(i6);
        }
        return false;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f9411a.close();
    }

    public long d() {
        OutputStream outputStream = this.f9411a;
        return outputStream instanceof h ? ((h) outputStream).b() : this.f9412b;
    }

    public long e() {
        OutputStream outputStream = this.f9411a;
        return outputStream instanceof h ? ((h) outputStream).b() : this.f9412b;
    }

    public long f() {
        if (g()) {
            return ((h) this.f9411a).d();
        }
        return 0L;
    }

    public boolean g() {
        OutputStream outputStream = this.f9411a;
        return (outputStream instanceof h) && ((h) outputStream).g();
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
        this.f9411a.write(bArr, i6, i7);
        this.f9412b += (long) i7;
    }
}
