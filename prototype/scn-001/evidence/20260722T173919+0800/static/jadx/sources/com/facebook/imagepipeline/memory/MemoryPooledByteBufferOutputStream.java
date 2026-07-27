package com.facebook.imagepipeline.memory;

import defpackage.fy2;
import defpackage.kz2;
import defpackage.w62;
import defpackage.y62;
import defpackage.yx;
import java.io.IOException;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@NotThreadSafe
public class MemoryPooledByteBufferOutputStream extends fy2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f9076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private yx<w62> f9077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9078c;

    public static class InvalidStreamException extends RuntimeException {
        public InvalidStreamException() {
            super("OutputStream no longer valid");
        }
    }

    public MemoryPooledByteBufferOutputStream(g gVar) {
        this(gVar, gVar.x());
    }

    private void q() {
        if (!yx.F(this.f9077b)) {
            throw new InvalidStreamException();
        }
    }

    @Override // defpackage.fy2, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        yx.w(this.f9077b);
        this.f9077b = null;
        this.f9078c = -1;
        super.close();
    }

    void r(int i) throws Throwable {
        q();
        if (i <= this.f9077b.A().getSize()) {
            return;
        }
        w62 w62Var = this.f9076a.get(i);
        this.f9077b.A().g(0, w62Var, 0, this.f9078c);
        this.f9077b.close();
        this.f9077b = yx.I(w62Var, this.f9076a);
    }

    @Override // defpackage.fy2
    public int size() {
        return this.f9078c;
    }

    @Override // defpackage.fy2
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public y62 h() {
        q();
        return new y62(this.f9077b, this.f9078c);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    public MemoryPooledByteBufferOutputStream(g gVar, int i) {
        kz2.b(i > 0);
        g gVar2 = (g) kz2.g(gVar);
        this.f9076a = gVar2;
        this.f9078c = 0;
        this.f9077b = yx.I(gVar2.get(i), gVar2);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws Throwable {
        if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            q();
            r(this.f9078c + i2);
            this.f9077b.A().d(this.f9078c, bArr, i, i2);
            this.f9078c += i2;
            return;
        }
        throw new ArrayIndexOutOfBoundsException("length=" + bArr.length + "; regionStart=" + i + "; regionLength=" + i2);
    }
}
