package defpackage;

import androidx.core.location.LocationRequestCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.text.b;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l43 implements hq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xp f23805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in3 f23807c;

    public l43(in3 in3Var) {
        pn1.f(in3Var, "source");
        this.f23807c = in3Var;
        this.f23805a = new xp();
    }

    @Override // defpackage.hq
    public String B() {
        return i(LocationRequestCompat.PASSIVE_INTERVAL);
    }

    @Override // defpackage.hq
    public byte[] G(long j) throws EOFException {
        L(j);
        return this.f23805a.G(j);
    }

    @Override // defpackage.hq
    public long G0() throws EOFException {
        byte bH;
        L(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!request(i2)) {
                break;
            }
            bH = this.f23805a.H(i);
            if ((bH < ((byte) 48) || bH > ((byte) 57)) && ((bH < ((byte) 97) || bH > ((byte) 102)) && (bH < ((byte) 65) || bH > ((byte) 70)))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected leading [0-9a-fA-F] character but was 0x");
            String string = Integer.toString(bH, b.a(b.a(16)));
            pn1.e(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            sb.append(string);
            throw new NumberFormatException(sb.toString());
        }
        return this.f23805a.G0();
    }

    @Override // defpackage.hq
    public InputStream H0() {
        return new a();
    }

    @Override // defpackage.hq
    public void L(long j) throws EOFException {
        if (!request(j)) {
            throw new EOFException();
        }
    }

    @Override // defpackage.hq
    public void O(xp xpVar, long j) throws IOException {
        pn1.f(xpVar, "sink");
        try {
            L(j);
            this.f23805a.O(xpVar, j);
        } catch (EOFException e) {
            xpVar.h0(this.f23805a);
            throw e;
        }
    }

    @Override // defpackage.hq
    public ByteString R(long j) throws EOFException {
        L(j);
        return this.f23805a.R(j);
    }

    @Override // defpackage.hq
    public byte[] Z() throws IOException {
        this.f23805a.h0(this.f23807c);
        return this.f23805a.Z();
    }

    public long b(byte b2) {
        return d(b2, 0L, LocationRequestCompat.PASSIVE_INTERVAL);
    }

    @Override // defpackage.hq
    public boolean c0() {
        if (!this.f23806b) {
            return this.f23805a.c0() && this.f23807c.read(this.f23805a, (long) 8192) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // defpackage.in3, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f23806b) {
            return;
        }
        this.f23806b = true;
        this.f23807c.close();
        this.f23805a.h();
    }

    public long d(byte b2, long j, long j2) {
        if (!(!this.f23806b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (!(0 <= j && j2 >= j)) {
            throw new IllegalArgumentException(("fromIndex=" + j + " toIndex=" + j2).toString());
        }
        while (j < j2) {
            long jI = this.f23805a.I(b2, j, j2);
            if (jI != -1) {
                return jI;
            }
            long size = this.f23805a.size();
            if (size >= j2 || this.f23807c.read(this.f23805a, 8192) == -1) {
                return -1L;
            }
            j = Math.max(j, size);
        }
        return -1L;
    }

    @Override // defpackage.hq
    public int d0(oo2 oo2Var) throws EOFException {
        pn1.f(oo2Var, "options");
        if (!(!this.f23806b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            int iC = dq.c(this.f23805a, oo2Var, true);
            if (iC != -2) {
                if (iC != -1) {
                    this.f23805a.skip(oo2Var.f()[iC].size());
                    return iC;
                }
            } else if (this.f23807c.read(this.f23805a, 8192) == -1) {
                break;
            }
        }
        return -1;
    }

    @Override // defpackage.hq
    public xp getBuffer() {
        return this.f23805a;
    }

    public int h() throws EOFException {
        L(4L);
        return this.f23805a.o0();
    }

    @Override // defpackage.hq
    public String i(long j) throws EOFException {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = j == LocationRequestCompat.PASSIVE_INTERVAL ? Long.MAX_VALUE : j + 1;
        byte b2 = (byte) 10;
        long jD = d(b2, 0L, j2);
        if (jD != -1) {
            return dq.b(this.f23805a, jD);
        }
        if (j2 < LocationRequestCompat.PASSIVE_INTERVAL && request(j2) && this.f23805a.H(j2 - 1) == ((byte) 13) && request(1 + j2) && this.f23805a.H(j2) == b2) {
            return dq.b(this.f23805a, j2);
        }
        xp xpVar = new xp();
        xp xpVar2 = this.f23805a;
        xpVar2.D(xpVar, 0L, Math.min(32, xpVar2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f23805a.size(), j) + " content=" + xpVar.l0().hex() + "…");
    }

    @Override // defpackage.hq
    public long i0() throws EOFException {
        byte bH;
        L(1L);
        long j = 0;
        while (true) {
            long j2 = j + 1;
            if (!request(j2)) {
                break;
            }
            bH = this.f23805a.H(j);
            if ((bH < ((byte) 48) || bH > ((byte) 57)) && !(j == 0 && bH == ((byte) 45))) {
                break;
            }
            j = j2;
        }
        if (j == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected leading [0-9] or '-' character but was 0x");
            String string = Integer.toString(bH, b.a(b.a(16)));
            pn1.e(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            sb.append(string);
            throw new NumberFormatException(sb.toString());
        }
        return this.f23805a.i0();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f23806b;
    }

    @Override // defpackage.hq
    public long m0(im3 im3Var) throws IOException {
        pn1.f(im3Var, "sink");
        long j = 0;
        while (this.f23807c.read(this.f23805a, 8192) != -1) {
            long jW = this.f23805a.w();
            if (jW > 0) {
                j += jW;
                im3Var.write(this.f23805a, jW);
            }
        }
        if (this.f23805a.size() <= 0) {
            return j;
        }
        long size = j + this.f23805a.size();
        xp xpVar = this.f23805a;
        im3Var.write(xpVar, xpVar.size());
        return size;
    }

    @Override // defpackage.hq
    public String n0(Charset charset) throws IOException {
        pn1.f(charset, "charset");
        this.f23805a.h0(this.f23807c);
        return this.f23805a.n0(charset);
    }

    @Override // defpackage.hq
    public xp p() {
        return this.f23805a;
    }

    @Override // defpackage.hq
    public hq peek() {
        return am2.d(new nr2(this));
    }

    public short q() throws EOFException {
        L(2L);
        return this.f23805a.p0();
    }

    @Override // defpackage.in3
    public long read(xp xpVar, long j) {
        pn1.f(xpVar, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (!(true ^ this.f23806b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.f23805a.size() == 0 && this.f23807c.read(this.f23805a, 8192) == -1) {
            return -1L;
        }
        return this.f23805a.read(xpVar, Math.min(j, this.f23805a.size()));
    }

    @Override // defpackage.hq
    public byte readByte() throws EOFException {
        L(1L);
        return this.f23805a.readByte();
    }

    @Override // defpackage.hq
    public void readFully(byte[] bArr) throws EOFException {
        pn1.f(bArr, "sink");
        try {
            L(bArr.length);
            this.f23805a.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (this.f23805a.size() > 0) {
                xp xpVar = this.f23805a;
                int i2 = xpVar.read(bArr, i, (int) xpVar.size());
                if (i2 == -1) {
                    throw new AssertionError();
                }
                i += i2;
            }
            throw e;
        }
    }

    @Override // defpackage.hq
    public int readInt() throws EOFException {
        L(4L);
        return this.f23805a.readInt();
    }

    @Override // defpackage.hq
    public long readLong() throws EOFException {
        L(8L);
        return this.f23805a.readLong();
    }

    @Override // defpackage.hq
    public short readShort() throws EOFException {
        L(2L);
        return this.f23805a.readShort();
    }

    @Override // defpackage.hq
    public boolean request(long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (!(!this.f23806b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (this.f23805a.size() < j) {
            if (this.f23807c.read(this.f23805a, 8192) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.hq
    public void skip(long j) throws EOFException {
        if (!(!this.f23806b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j > 0) {
            if (this.f23805a.size() == 0 && this.f23807c.read(this.f23805a, 8192) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.f23805a.size());
            this.f23805a.skip(jMin);
            j -= jMin;
        }
    }

    @Override // defpackage.in3
    public okio.b timeout() {
        return this.f23807c.timeout();
    }

    public String toString() {
        return "buffer(" + this.f23807c + ')';
    }

    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            l43 l43Var = l43.this;
            if (l43Var.f23806b) {
                throw new IOException("closed");
            }
            return (int) Math.min(l43Var.f23805a.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            l43.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            l43 l43Var = l43.this;
            if (l43Var.f23806b) {
                throw new IOException("closed");
            }
            if (l43Var.f23805a.size() == 0) {
                l43 l43Var2 = l43.this;
                if (l43Var2.f23807c.read(l43Var2.f23805a, 8192) == -1) {
                    return -1;
                }
            }
            return l43.this.f23805a.readByte() & 255;
        }

        public String toString() {
            return l43.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            pn1.f(bArr, "data");
            if (!l43.this.f23806b) {
                d.b(bArr.length, i, i2);
                if (l43.this.f23805a.size() == 0) {
                    l43 l43Var = l43.this;
                    if (l43Var.f23807c.read(l43Var.f23805a, 8192) == -1) {
                        return -1;
                    }
                }
                return l43.this.f23805a.read(bArr, i, i2);
            }
            throw new IOException("closed");
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        pn1.f(byteBuffer, "sink");
        if (this.f23805a.size() == 0 && this.f23807c.read(this.f23805a, 8192) == -1) {
            return -1;
        }
        return this.f23805a.read(byteBuffer);
    }
}
