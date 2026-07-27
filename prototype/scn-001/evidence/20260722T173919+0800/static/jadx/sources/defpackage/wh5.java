package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class wh5 extends ck5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27421c;
    public int d;
    public boolean e;
    public boolean f;

    public wh5(InputStream inputStream, int i) throws IOException {
        super(inputStream, i);
        this.e = false;
        this.f = true;
        this.f27421c = inputStream.read();
        int i2 = inputStream.read();
        this.d = i2;
        if (i2 < 0) {
            throw new EOFException();
        }
        b();
    }

    public final boolean b() {
        if (!this.e && this.f && this.f27421c == 0 && this.d == 0) {
            this.e = true;
            m(true);
        }
        return this.e;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f || i2 < 3) {
            return super.read(bArr, i, i2);
        }
        if (this.e) {
            return -1;
        }
        int i3 = this.f2515a.read(bArr, i + 2, i2 - 2);
        if (i3 < 0) {
            throw new EOFException();
        }
        bArr[i] = (byte) this.f27421c;
        bArr[i + 1] = (byte) this.d;
        this.f27421c = this.f2515a.read();
        int i4 = this.f2515a.read();
        this.d = i4;
        if (i4 >= 0) {
            return i3 + 2;
        }
        throw new EOFException();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (b()) {
            return -1;
        }
        int i = this.f2515a.read();
        if (i >= 0) {
            int i2 = this.f27421c;
            this.f27421c = this.d;
            this.d = i;
            return i2;
        }
        throw new EOFException();
    }
}
