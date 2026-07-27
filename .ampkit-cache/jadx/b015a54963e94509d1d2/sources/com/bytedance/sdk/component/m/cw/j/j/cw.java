package com.bytedance.sdk.component.m.cw.j.j;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
class cw implements Closeable {
    private byte[] cw;
    private final InputStream j;
    private int r;
    private int up;
    private final Charset xt;

    public cw(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void cw() throws IOException {
        InputStream inputStream = this.j;
        byte[] bArr = this.cw;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            throw new EOFException();
        }
        this.r = 0;
        this.up = i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.j) {
            if (this.cw != null) {
                this.cw = null;
                this.j.close();
            }
        }
    }

    public boolean xt() {
        return this.up == -1;
    }

    public cw(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(r.j)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.j = inputStream;
        this.xt = charset;
        this.cw = new byte[i];
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String j() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.j) {
            if (this.cw == null) {
                throw new IOException("LineReader is closed");
            }
            if (this.r >= this.up) {
                cw();
            }
            for (int i3 = this.r; i3 != this.up; i3++) {
                byte[] bArr2 = this.cw;
                if (bArr2[i3] == 10) {
                    int i4 = this.r;
                    if (i3 != i4) {
                        i2 = i3 - 1;
                        if (bArr2[i2] != 13) {
                            i2 = i3;
                        }
                    }
                    String str = new String(bArr2, i4, i2 - i4, this.xt.name());
                    this.r = i3 + 1;
                    return str;
                }
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.up - this.r) + 80) { // from class: com.bytedance.sdk.component.m.cw.j.j.cw.1
                @Override // java.io.ByteArrayOutputStream
                public String toString() {
                    int i5 = ((ByteArrayOutputStream) this).count;
                    if (i5 > 0 && ((ByteArrayOutputStream) this).buf[i5 - 1] == 13) {
                        i5--;
                    }
                    try {
                        return new String(((ByteArrayOutputStream) this).buf, 0, i5, cw.this.xt.name());
                    } catch (UnsupportedEncodingException e) {
                        throw new AssertionError(e);
                    }
                }
            };
            loop1: while (true) {
                byte[] bArr3 = this.cw;
                int i5 = this.r;
                byteArrayOutputStream.write(bArr3, i5, this.up - i5);
                this.up = -1;
                cw();
                i = this.r;
                while (i != this.up) {
                    bArr = this.cw;
                    if (bArr[i] == 10) {
                        break loop1;
                    }
                    i++;
                }
            }
            int i6 = this.r;
            if (i != i6) {
                byteArrayOutputStream.write(bArr, i6, i - i6);
            }
            this.r = i + 1;
            return byteArrayOutputStream.toString();
        }
    }
}
