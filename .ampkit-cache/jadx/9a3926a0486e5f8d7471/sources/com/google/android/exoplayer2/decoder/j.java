package com.google.android.exoplayer2.decoder;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class j extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f3728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ByteBuffer f3731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f3732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f3733g;

    public j(int i6) {
        this(i6, 0);
    }

    private ByteBuffer e(int i6) {
        int i7 = this.f3732f;
        if (i7 == 1) {
            return ByteBuffer.allocate(i6);
        }
        if (i7 == 2) {
            return ByteBuffer.allocateDirect(i6);
        }
        ByteBuffer byteBuffer = this.f3728b;
        int iCapacity = byteBuffer == null ? 0 : byteBuffer.capacity();
        StringBuilder sb = new StringBuilder(44);
        sb.append("Buffer too small (");
        sb.append(iCapacity);
        sb.append(" < ");
        sb.append(i6);
        sb.append(")");
        throw new IllegalStateException(sb.toString());
    }

    public static j j() {
        return new j(0);
    }

    @Override // com.google.android.exoplayer2.decoder.a
    public void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.f3728b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f3731e;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f3729c = false;
    }

    public void f(int i6) {
        int i7 = i6 + this.f3733g;
        ByteBuffer byteBuffer = this.f3728b;
        if (byteBuffer == null) {
            this.f3728b = e(i7);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i8 = i7 + iPosition;
        if (iCapacity >= i8) {
            this.f3728b = byteBuffer;
            return;
        }
        ByteBuffer byteBufferE = e(i8);
        byteBufferE.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferE.put(byteBuffer);
        }
        this.f3728b = byteBufferE;
    }

    public final void g() {
        ByteBuffer byteBuffer = this.f3728b;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f3731e;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean h() {
        return getFlag(1073741824);
    }

    public final boolean i() {
        return this.f3728b == null && this.f3732f == 0;
    }

    public void k(int i6) {
        ByteBuffer byteBuffer = this.f3731e;
        if (byteBuffer == null || byteBuffer.capacity() < i6) {
            this.f3731e = ByteBuffer.allocate(i6);
        } else {
            this.f3731e.clear();
        }
    }

    public j(int i6, int i7) {
        this.f3727a = new b();
        this.f3732f = i6;
        this.f3733g = i7;
    }
}
