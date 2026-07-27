package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class zc5 extends oe5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28667c;
    public int d;
    public boolean e;
    public boolean f;

    public zc5(InputStream inputStream, int i) throws IOException {
        super(inputStream, i);
        this.e = false;
        this.f = true;
        this.f28667c = inputStream.read();
        int i2 = inputStream.read();
        this.d = i2;
        if (i2 < 0) {
            throw new EOFException();
        }
        b();
    }

    public final boolean b() {
        if (!this.e && this.f && this.f28667c == 0 && this.d == 0) {
            this.e = true;
            m(true);
        }
        return this.e;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (b()) {
            return -1;
        }
        int i = this.f24809a.read();
        if (i < 0) {
            throw new EOFException();
        }
        int i2 = this.f28667c;
        this.f28667c = this.d;
        this.d = i;
        return i2;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f || i2 < 3) {
            return super.read(bArr, i, i2);
        }
        if (this.e) {
            return -1;
        }
        int i3 = this.f24809a.read(bArr, i + 2, i2 - 2);
        if (i3 < 0) {
            throw new EOFException();
        }
        bArr[i] = (byte) this.f28667c;
        bArr[i + 1] = (byte) this.d;
        this.f28667c = this.f24809a.read();
        int i4 = this.f24809a.read();
        this.d = i4;
        if (i4 >= 0) {
            return i3 + 2;
        }
        throw new EOFException();
    }
}
