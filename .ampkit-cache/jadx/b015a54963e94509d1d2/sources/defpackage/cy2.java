package defpackage;

import java.io.IOException;
import java.io.InputStream;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@NotThreadSafe
public class cy2 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f19972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f19973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p73<byte[]> f19974c;
    private int d = 0;
    private int e = 0;
    private boolean f = false;

    public cy2(InputStream inputStream, byte[] bArr, p73<byte[]> p73Var) {
        this.f19972a = (InputStream) kz2.g(inputStream);
        this.f19973b = (byte[]) kz2.g(bArr);
        this.f19974c = (p73) kz2.g(p73Var);
    }

    private boolean h() throws IOException {
        if (this.e < this.d) {
            return true;
        }
        int i = this.f19972a.read(this.f19973b);
        if (i <= 0) {
            return false;
        }
        this.d = i;
        this.e = 0;
        return true;
    }

    private void q() throws IOException {
        if (this.f) {
            throw new IOException("stream already closed");
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        kz2.i(this.e <= this.d);
        q();
        return (this.d - this.e) + this.f19972a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f) {
            return;
        }
        this.f = true;
        this.f19974c.release(this.f19973b);
        super.close();
    }

    protected void finalize() throws Throwable {
        if (!this.f) {
            su0.g("PooledByteInputStream", "Finalized without closing");
            close();
        }
        super.finalize();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        kz2.i(this.e <= this.d);
        q();
        if (!h()) {
            return -1;
        }
        byte[] bArr = this.f19973b;
        int i = this.e;
        this.e = i + 1;
        return bArr[i] & 255;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        kz2.i(this.e <= this.d);
        q();
        int i = this.d;
        int i2 = this.e;
        long j2 = i - i2;
        if (j2 >= j) {
            this.e = (int) (((long) i2) + j);
            return j;
        }
        this.e = i;
        return j2 + this.f19972a.skip(j - j2);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        kz2.i(this.e <= this.d);
        q();
        if (!h()) {
            return -1;
        }
        int iMin = Math.min(this.d - this.e, i2);
        System.arraycopy(this.f19973b, this.e, bArr, i, iMin);
        this.e += iMin;
        return iMin;
    }
}
