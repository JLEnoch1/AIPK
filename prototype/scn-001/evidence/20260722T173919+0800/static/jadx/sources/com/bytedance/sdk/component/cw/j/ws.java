package com.bytedance.sdk.component.cw.j;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.location.LocationRequestCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
final class ws implements up {
    boolean cw;
    public final cw j = new cw();
    public final mi xt;

    ws(mi miVar) {
        if (miVar == null) {
            throw new NullPointerException("source == null");
        }
        this.xt = miVar;
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public byte[] ae(long j) throws IOException {
        j(j);
        return this.j.ae(j);
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public String av() throws IOException {
        return up(LocationRequestCompat.PASSIVE_INTERVAL);
    }

    @Override // com.bytedance.sdk.component.cw.j.mi, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.cw) {
            return;
        }
        this.cw = true;
        this.xt.close();
        this.j.w();
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public cw cw() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public short g() throws IOException {
        j(2L);
        return this.j.g();
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public byte[] i() throws IOException {
        this.j.j(this.xt);
        return this.j.i();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.cw;
    }

    @Override // com.bytedance.sdk.component.cw.j.mi
    public long j(cw cwVar, long j) throws IOException {
        if (cwVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        cw cwVar2 = this.j;
        if (cwVar2.xt == 0 && this.xt.j(cwVar2, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return this.j.j(cwVar, Math.min(j, this.j.xt));
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public long jy() throws IOException {
        byte bXt;
        j(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!xt(i2)) {
                break;
            }
            bXt = this.j.xt(i);
            if ((bXt < 48 || bXt > 57) && ((bXt < 97 || bXt > 102) && (bXt < 65 || bXt > 70))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bXt)));
        }
        return this.j.jy();
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public InputStream m() {
        return new InputStream() { // from class: com.bytedance.sdk.component.cw.j.ws.1
            @Override // java.io.InputStream
            public int available() throws IOException {
                ws wsVar = ws.this;
                if (wsVar.cw) {
                    throw new IOException("closed");
                }
                return (int) Math.min(wsVar.j.xt, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                ws.this.close();
            }

            @Override // java.io.InputStream
            public int read() throws IOException {
                ws wsVar = ws.this;
                if (wsVar.cw) {
                    throw new IOException("closed");
                }
                cw cwVar = wsVar.j;
                if (cwVar.xt == 0 && wsVar.xt.j(cwVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
                return ws.this.j.tl() & 255;
            }

            public String toString() {
                return ws.this + ".inputStream()";
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                if (!ws.this.cw) {
                    tj.j(bArr.length, i, i2);
                    ws wsVar = ws.this;
                    cw cwVar = wsVar.j;
                    if (cwVar.xt == 0 && wsVar.xt.j(cwVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        return -1;
                    }
                    return ws.this.j.j(bArr, i, i2);
                }
                throw new IOException("closed");
            }
        };
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public int oq() throws IOException {
        j(4L);
        return this.j.oq();
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public short qv() throws IOException {
        j(2L);
        return this.j.qv();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        cw cwVar = this.j;
        if (cwVar.xt == 0 && this.xt.j(cwVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.j.read(byteBuffer);
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public byte tl() throws IOException {
        j(1L);
        return this.j.tl();
    }

    public String toString() {
        return "buffer(" + this.xt + ")";
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public boolean up() throws IOException {
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        return this.j.up() && this.xt.j(this.j, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public int vl() throws IOException {
        j(4L);
        return this.j.vl();
    }

    public boolean xt(long j) throws IOException {
        cw cwVar;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        do {
            cwVar = this.j;
            if (cwVar.xt >= j) {
                return true;
            }
        } while (this.xt.j(cwVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return false;
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public m cw(long j) throws IOException {
        j(j);
        return this.j.cw(j);
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public void tl(long j) throws IOException {
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            cw cwVar = this.j;
            if (cwVar.xt == 0 && this.xt.j(cwVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.j.xt());
            this.j.tl(jMin);
            j -= jMin;
        }
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public String up(long j) throws IOException {
        if (j >= 0) {
            long j2 = j == LocationRequestCompat.PASSIVE_INTERVAL ? Long.MAX_VALUE : j + 1;
            long j3 = j((byte) 10, 0L, j2);
            if (j3 != -1) {
                return this.j.m(j3);
            }
            if (j2 < LocationRequestCompat.PASSIVE_INTERVAL && xt(j2) && this.j.xt(j2 - 1) == 13 && xt(1 + j2) && this.j.xt(j2) == 10) {
                return this.j.m(j2);
            }
            cw cwVar = new cw();
            cw cwVar2 = this.j;
            cwVar2.j(cwVar, 0L, Math.min(32L, cwVar2.xt()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.j.xt(), j) + " content=" + cwVar.ws().up() + (char) 8230);
        }
        throw new IllegalArgumentException("limit < 0: ".concat(String.valueOf(j)));
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public void j(long j) throws IOException {
        if (!xt(j)) {
            throw new EOFException();
        }
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public void j(byte[] bArr) throws IOException {
        try {
            j(bArr.length);
            this.j.j(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                cw cwVar = this.j;
                long j = cwVar.xt;
                if (j > 0) {
                    int iJ = cwVar.j(bArr, i, (int) j);
                    if (iJ == -1) {
                        throw new AssertionError();
                    }
                    i += iJ;
                } else {
                    throw e;
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public String j(Charset charset) throws IOException {
        if (charset != null) {
            this.j.j(this.xt);
            return this.j.j(charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public long j(byte b2) throws IOException {
        return j(b2, 0L, LocationRequestCompat.PASSIVE_INTERVAL);
    }

    public long j(byte b2, long j, long j2) throws IOException {
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        }
        while (j < j2) {
            long j3 = this.j.j(b2, j, j2);
            if (j3 != -1) {
                return j3;
            }
            cw cwVar = this.j;
            long j4 = cwVar.xt;
            if (j4 >= j2 || this.xt.j(cwVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            j = Math.max(j, j4);
        }
        return -1L;
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public boolean j(long j, m mVar) throws IOException {
        return j(j, mVar, 0, mVar.ae());
    }

    public boolean j(long j, m mVar, int i, int i2) throws IOException {
        if (!this.cw) {
            if (j < 0 || i < 0 || i2 < 0 || mVar.ae() - i < i2) {
                return false;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                long j2 = ((long) i3) + j;
                if (!xt(1 + j2) || this.j.xt(j2) != mVar.j(i + i3)) {
                    return false;
                }
            }
            return true;
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.bytedance.sdk.component.cw.j.mi
    public kt j() {
        return this.xt.j();
    }
}
