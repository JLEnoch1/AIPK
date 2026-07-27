package com.bytedance.sdk.component.cw.j;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class jy implements r {
    boolean cw;
    public final cw j = new cw();
    public final w xt;

    jy(w wVar) {
        if (wVar == null) {
            throw new NullPointerException("sink == null");
        }
        this.xt = wVar;
    }

    @Override // com.bytedance.sdk.component.cw.j.w
    public void a_(cw cwVar, long j) throws IOException {
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        this.j.a_(cwVar, j);
        tj();
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    public r ae(int i) throws IOException {
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        this.j.ae(i);
        return tj();
    }

    @Override // com.bytedance.sdk.component.cw.j.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.cw) {
            return;
        }
        try {
            cw cwVar = this.j;
            long j = cwVar.xt;
            if (j > 0) {
                this.xt.a_(cwVar, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.xt.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.cw = true;
        if (th != null) {
            tj.j(th);
        }
    }

    @Override // com.bytedance.sdk.component.cw.j.r, com.bytedance.sdk.component.cw.j.up
    public cw cw() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.cw.j.r, com.bytedance.sdk.component.cw.j.w, java.io.Flushable
    public void flush() throws IOException {
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        cw cwVar = this.j;
        long j = cwVar.xt;
        if (j > 0) {
            this.xt.a_(cwVar, j);
        }
        this.xt.flush();
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    public r g(int i) throws IOException {
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        this.j.g(i);
        return tj();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.cw;
    }

    @Override // com.bytedance.sdk.component.cw.j.w
    public kt j() {
        return this.xt.j();
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    public r qv(long j) throws IOException {
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        this.j.qv(j);
        return tj();
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    public r tj() throws IOException {
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        long jAe = this.j.ae();
        if (jAe > 0) {
            this.xt.a_(this.j, jAe);
        }
        return this;
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    public r tl(int i) throws IOException {
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        this.j.tl(i);
        return tj();
    }

    public String toString() {
        return "buffer(" + this.xt + ")";
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    public r vl(long j) throws IOException {
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        this.j.vl(j);
        return tj();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.j.write(byteBuffer);
        tj();
        return iWrite;
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    public r xt(m mVar) throws IOException {
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        this.j.xt(mVar);
        return tj();
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    public r cw(byte[] bArr) throws IOException {
        if (this.cw) {
            throw new IllegalStateException("closed");
        }
        this.j.cw(bArr);
        return tj();
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    public r xt(String str) throws IOException {
        if (!this.cw) {
            this.j.xt(str);
            return tj();
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    public r cw(byte[] bArr, int i, int i2) throws IOException {
        if (!this.cw) {
            this.j.cw(bArr, i, i2);
            return tj();
        }
        throw new IllegalStateException("closed");
    }
}
