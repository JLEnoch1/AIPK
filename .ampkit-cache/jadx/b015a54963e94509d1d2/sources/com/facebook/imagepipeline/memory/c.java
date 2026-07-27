package com.facebook.imagepipeline.memory;

import android.util.Log;
import defpackage.kz2;
import defpackage.w62;
import java.io.Closeable;
import java.nio.ByteBuffer;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class c implements w62, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteBuffer f9085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f9087c = System.identityHashCode(this);

    public c(int i) {
        this.f9085a = ByteBuffer.allocateDirect(i);
        this.f9086b = i;
    }

    private void b(int i, w62 w62Var, int i2, int i3) {
        if (!(w62Var instanceof c)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        kz2.i(!isClosed());
        kz2.i(!w62Var.isClosed());
        h.b(i, w62Var.getSize(), i2, i3, this.f9086b);
        this.f9085a.position(i);
        w62Var.h().position(i2);
        byte[] bArr = new byte[i3];
        this.f9085a.get(bArr, 0, i3);
        w62Var.h().put(bArr, 0, i3);
    }

    @Override // defpackage.w62
    public synchronized int a(int i, byte[] bArr, int i2, int i3) {
        int iA;
        kz2.g(bArr);
        kz2.i(!isClosed());
        iA = h.a(i, i3, this.f9086b);
        h.b(i, bArr.length, i2, iA, this.f9086b);
        this.f9085a.position(i);
        this.f9085a.get(bArr, i2, iA);
        return iA;
    }

    @Override // defpackage.w62
    public synchronized byte c(int i) {
        boolean z = true;
        kz2.i(!isClosed());
        kz2.b(i >= 0);
        if (i >= this.f9086b) {
            z = false;
        }
        kz2.b(z);
        return this.f9085a.get(i);
    }

    @Override // defpackage.w62, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f9085a = null;
    }

    @Override // defpackage.w62
    public synchronized int d(int i, byte[] bArr, int i2, int i3) {
        int iA;
        kz2.g(bArr);
        kz2.i(!isClosed());
        iA = h.a(i, i3, this.f9086b);
        h.b(i, bArr.length, i2, iA, this.f9086b);
        this.f9085a.position(i);
        this.f9085a.put(bArr, i2, iA);
        return iA;
    }

    @Override // defpackage.w62
    public void g(int i, w62 w62Var, int i2, int i3) {
        kz2.g(w62Var);
        if (w62Var.getUniqueId() == getUniqueId()) {
            Log.w("BufferMemoryChunk", "Copying from BufferMemoryChunk " + Long.toHexString(getUniqueId()) + " to BufferMemoryChunk " + Long.toHexString(w62Var.getUniqueId()) + " which are the same ");
            kz2.b(false);
        }
        if (w62Var.getUniqueId() < getUniqueId()) {
            synchronized (w62Var) {
                synchronized (this) {
                    b(i, w62Var, i2, i3);
                }
            }
        } else {
            synchronized (this) {
                synchronized (w62Var) {
                    b(i, w62Var, i2, i3);
                }
            }
        }
    }

    @Override // defpackage.w62
    public int getSize() {
        return this.f9086b;
    }

    @Override // defpackage.w62
    public long getUniqueId() {
        return this.f9087c;
    }

    @Override // defpackage.w62
    @Nullable
    public synchronized ByteBuffer h() {
        return this.f9085a;
    }

    @Override // defpackage.w62
    public synchronized boolean isClosed() {
        return this.f9085a == null;
    }

    @Override // defpackage.w62
    public long q() {
        throw new UnsupportedOperationException("Cannot get the pointer of a BufferMemoryChunk");
    }
}
