package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
class eq3 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f20561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Charset f20562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f20563c;
    private int d;
    private int e;

    class a extends ByteArrayOutputStream {
        a(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
                i--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i, eq3.this.f20562b.name());
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
    }

    public eq3(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void h() throws IOException {
        InputStream inputStream = this.f20561a;
        byte[] bArr = this.f20563c;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            throw new EOFException();
        }
        this.d = 0;
        this.e = i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f20561a) {
            if (this.f20563c != null) {
                this.f20563c = null;
                this.f20561a.close();
            }
        }
    }

    public boolean q() {
        return this.e == -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String w() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.f20561a) {
            if (this.f20563c == null) {
                throw new IOException("LineReader is closed");
            }
            if (this.d >= this.e) {
                h();
            }
            for (int i3 = this.d; i3 != this.e; i3++) {
                byte[] bArr2 = this.f20563c;
                if (bArr2[i3] == 10) {
                    int i4 = this.d;
                    if (i3 != i4) {
                        i2 = i3 - 1;
                        if (bArr2[i2] != 13) {
                            i2 = i3;
                        }
                    }
                    String str = new String(bArr2, i4, i2 - i4, this.f20562b.name());
                    this.d = i3 + 1;
                    return str;
                }
            }
            a aVar = new a((this.e - this.d) + 80);
            loop1: while (true) {
                byte[] bArr3 = this.f20563c;
                int i5 = this.d;
                aVar.write(bArr3, i5, this.e - i5);
                this.e = -1;
                h();
                i = this.d;
                while (i != this.e) {
                    bArr = this.f20563c;
                    if (bArr[i] == 10) {
                        break loop1;
                    }
                    i++;
                }
            }
            int i6 = this.d;
            if (i != i6) {
                aVar.write(bArr, i6, i - i6);
            }
            this.d = i + 1;
            return aVar.toString();
        }
    }

    public eq3(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(s54.f26092a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f20561a = inputStream;
        this.f20562b = charset;
        this.f20563c = new byte[i];
    }
}
