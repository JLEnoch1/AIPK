package defpackage;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class l30 extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f23796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23797b;

    private l30(@NonNull InputStream inputStream, long j) {
        super(inputStream);
        this.f23796a = j;
    }

    private int b(int i) throws IOException {
        if (i >= 0) {
            this.f23797b += i;
        } else if (this.f23796a - ((long) this.f23797b) > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f23796a + ", but read: " + this.f23797b);
        }
        return i;
    }

    @NonNull
    public static InputStream d(@NonNull InputStream inputStream, long j) {
        return new l30(inputStream, j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f23796a - ((long) this.f23797b), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int i;
        i = super.read();
        b(i >= 0 ? 1 : -1);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        return b(super.read(bArr, i, i2));
    }
}
