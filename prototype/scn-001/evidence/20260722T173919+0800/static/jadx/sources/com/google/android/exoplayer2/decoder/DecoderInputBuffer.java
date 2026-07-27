package com.google.android.exoplayer2.decoder;

import androidx.annotation.Nullable;
import defpackage.t50;
import defpackage.yp;
import defpackage.zr0;
import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public class DecoderInputBuffer extends yp {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t50 f9359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public ByteBuffer f9360c;
    public boolean d;
    public long e;

    @Nullable
    public ByteBuffer f;
    private final int g;
    private final int h;

    public static final class InsufficientCapacityException extends IllegalStateException {
        public final int currentCapacity;
        public final int requiredCapacity;

        public InsufficientCapacityException(int i, int i2) {
            super("Buffer too small (" + i + " < " + i2 + ")");
            this.currentCapacity = i;
            this.requiredCapacity = i2;
        }
    }

    static {
        zr0.a("goog.exo.decoder");
    }

    public DecoderInputBuffer(int i) {
        this(i, 0);
    }

    private ByteBuffer p(int i) {
        int i2 = this.g;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.f9360c;
        throw new InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i);
    }

    public static DecoderInputBuffer t() {
        return new DecoderInputBuffer(0);
    }

    @Override // defpackage.yp
    public void g() {
        super.g();
        ByteBuffer byteBuffer = this.f9360c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.d = false;
    }

    @EnsuresNonNull({"data"})
    public void q(int i) {
        int i2 = i + this.h;
        ByteBuffer byteBuffer = this.f9360c;
        if (byteBuffer == null) {
            this.f9360c = p(i2);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i3 = i2 + iPosition;
        if (iCapacity >= i3) {
            this.f9360c = byteBuffer;
            return;
        }
        ByteBuffer byteBufferP = p(i3);
        byteBufferP.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferP.put(byteBuffer);
        }
        this.f9360c = byteBufferP;
    }

    public final void r() {
        ByteBuffer byteBuffer = this.f9360c;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean s() {
        return i(1073741824);
    }

    @EnsuresNonNull({"supplementalData"})
    public void u(int i) {
        ByteBuffer byteBuffer = this.f;
        if (byteBuffer == null || byteBuffer.capacity() < i) {
            this.f = ByteBuffer.allocate(i);
        } else {
            this.f.clear();
        }
    }

    public DecoderInputBuffer(int i, int i2) {
        this.f9359b = new t50();
        this.g = i;
        this.h = i2;
    }
}
