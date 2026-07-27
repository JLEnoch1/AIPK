package com.facebook.imagepipeline.memory;

import android.util.Log;
import defpackage.fk0;
import defpackage.kz2;
import defpackage.w62;
import defpackage.xj1;
import java.io.Closeable;
import java.nio.ByteBuffer;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@fk0
public class NativeMemoryChunk implements w62, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9081c;

    static {
        xj1.a();
    }

    public NativeMemoryChunk(int i) {
        kz2.b(i > 0);
        this.f9080b = i;
        this.f9079a = nativeAllocate(i);
        this.f9081c = false;
    }

    private void b(int i, w62 w62Var, int i2, int i3) {
        if (!(w62Var instanceof NativeMemoryChunk)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        kz2.i(!isClosed());
        kz2.i(!w62Var.isClosed());
        h.b(i, w62Var.getSize(), i2, i3, this.f9080b);
        nativeMemcpy(w62Var.q() + ((long) i2), this.f9079a + ((long) i), i3);
    }

    @fk0
    private static native long nativeAllocate(int i);

    @fk0
    private static native void nativeCopyFromByteArray(long j, byte[] bArr, int i, int i2);

    @fk0
    private static native void nativeCopyToByteArray(long j, byte[] bArr, int i, int i2);

    @fk0
    private static native void nativeFree(long j);

    @fk0
    private static native void nativeMemcpy(long j, long j2, int i);

    @fk0
    private static native byte nativeReadByte(long j);

    @Override // defpackage.w62
    public synchronized int a(int i, byte[] bArr, int i2, int i3) {
        int iA;
        kz2.g(bArr);
        kz2.i(!isClosed());
        iA = h.a(i, i3, this.f9080b);
        h.b(i, bArr.length, i2, iA, this.f9080b);
        nativeCopyToByteArray(this.f9079a + ((long) i), bArr, i2, iA);
        return iA;
    }

    @Override // defpackage.w62
    public synchronized byte c(int i) {
        boolean z = true;
        kz2.i(!isClosed());
        kz2.b(i >= 0);
        if (i >= this.f9080b) {
            z = false;
        }
        kz2.b(z);
        return nativeReadByte(this.f9079a + ((long) i));
    }

    @Override // defpackage.w62, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (!this.f9081c) {
            this.f9081c = true;
            nativeFree(this.f9079a);
        }
    }

    @Override // defpackage.w62
    public synchronized int d(int i, byte[] bArr, int i2, int i3) {
        int iA;
        kz2.g(bArr);
        kz2.i(!isClosed());
        iA = h.a(i, i3, this.f9080b);
        h.b(i, bArr.length, i2, iA, this.f9080b);
        nativeCopyFromByteArray(this.f9079a + ((long) i), bArr, i2, iA);
        return iA;
    }

    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        Log.w("NativeMemoryChunk", "finalize: Chunk " + Integer.toHexString(System.identityHashCode(this)) + " still active. ");
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // defpackage.w62
    public void g(int i, w62 w62Var, int i2, int i3) {
        kz2.g(w62Var);
        if (w62Var.getUniqueId() == getUniqueId()) {
            Log.w("NativeMemoryChunk", "Copying from NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(this)) + " to NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(w62Var)) + " which share the same address " + Long.toHexString(this.f9079a));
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
        return this.f9080b;
    }

    @Override // defpackage.w62
    public long getUniqueId() {
        return this.f9079a;
    }

    @Override // defpackage.w62
    @Nullable
    public ByteBuffer h() {
        return null;
    }

    @Override // defpackage.w62
    public synchronized boolean isClosed() {
        return this.f9081c;
    }

    @Override // defpackage.w62
    public long q() {
        return this.f9079a;
    }

    public NativeMemoryChunk() {
        this.f9080b = 0;
        this.f9079a = 0L;
        this.f9081c = true;
    }
}
