package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import okio.ByteString;
import okio.b;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes5.dex */
public final class k43 implements gq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xp f23240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final im3 f23242c;

    public k43(im3 im3Var) {
        pn1.f(im3Var, "sink");
        this.f23242c = im3Var;
        this.f23240a = new xp();
    }

    @Override // defpackage.gq
    public gq N(long j) {
        if (!(!this.f23241b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f23240a.N(j);
        return u();
    }

    @Override // defpackage.im3, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f23241b) {
            return;
        }
        try {
            if (this.f23240a.size() > 0) {
                im3 im3Var = this.f23242c;
                xp xpVar = this.f23240a;
                im3Var.write(xpVar, xpVar.size());
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f23242c.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f23241b = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.gq, defpackage.im3, java.io.Flushable
    public void flush() throws IOException {
        if (!(!this.f23241b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.f23240a.size() > 0) {
            im3 im3Var = this.f23242c;
            xp xpVar = this.f23240a;
            im3Var.write(xpVar, xpVar.size());
        }
        this.f23242c.flush();
    }

    @Override // defpackage.gq
    public long h0(in3 in3Var) throws IOException {
        pn1.f(in3Var, "source");
        long j = 0;
        while (true) {
            long j2 = in3Var.read(this.f23240a, 8192);
            if (j2 == -1) {
                return j;
            }
            j += j2;
            u();
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f23241b;
    }

    @Override // defpackage.gq
    public xp p() {
        return this.f23240a;
    }

    @Override // defpackage.gq
    public gq q0(long j) {
        if (!(!this.f23241b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f23240a.q0(j);
        return u();
    }

    @Override // defpackage.gq
    public gq s() throws IOException {
        if (!(!this.f23241b)) {
            throw new IllegalStateException("closed".toString());
        }
        long size = this.f23240a.size();
        if (size > 0) {
            this.f23242c.write(this.f23240a, size);
        }
        return this;
    }

    @Override // defpackage.im3
    public b timeout() {
        return this.f23242c.timeout();
    }

    public String toString() {
        return "buffer(" + this.f23242c + ')';
    }

    @Override // defpackage.gq
    public gq u() throws IOException {
        if (!(!this.f23241b)) {
            throw new IllegalStateException("closed".toString());
        }
        long jW = this.f23240a.w();
        if (jW > 0) {
            this.f23242c.write(this.f23240a, jW);
        }
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        pn1.f(byteBuffer, "source");
        if (!(!this.f23241b)) {
            throw new IllegalStateException("closed".toString());
        }
        int iWrite = this.f23240a.write(byteBuffer);
        u();
        return iWrite;
    }

    @Override // defpackage.gq
    public gq writeByte(int i) {
        if (!(!this.f23241b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f23240a.writeByte(i);
        return u();
    }

    @Override // defpackage.gq
    public gq writeInt(int i) {
        if (!(!this.f23241b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f23240a.writeInt(i);
        return u();
    }

    @Override // defpackage.gq
    public gq writeShort(int i) {
        if (!(!this.f23241b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f23240a.writeShort(i);
        return u();
    }

    @Override // defpackage.gq
    public gq x(String str) {
        pn1.f(str, ResIdentify.RES_TYPE_STRING);
        if (!(!this.f23241b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f23240a.x(str);
        return u();
    }

    @Override // defpackage.gq
    public gq z0(ByteString byteString) {
        pn1.f(byteString, "byteString");
        if (!(!this.f23241b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f23240a.z0(byteString);
        return u();
    }

    @Override // defpackage.im3
    public void write(xp xpVar, long j) throws IOException {
        pn1.f(xpVar, "source");
        if (!this.f23241b) {
            this.f23240a.write(xpVar, j);
            u();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // defpackage.gq
    public gq write(byte[] bArr) {
        pn1.f(bArr, "source");
        if (!this.f23241b) {
            this.f23240a.write(bArr);
            return u();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // defpackage.gq
    public gq write(byte[] bArr, int i, int i2) {
        pn1.f(bArr, "source");
        if (!this.f23241b) {
            this.f23240a.write(bArr, i, i2);
            return u();
        }
        throw new IllegalStateException("closed".toString());
    }
}
