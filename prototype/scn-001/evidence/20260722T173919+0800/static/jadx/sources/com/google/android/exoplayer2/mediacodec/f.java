package com.google.android.exoplayer2.mediacodec;

import androidx.annotation.IntRange;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import defpackage.mf;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
final class f extends DecoderInputBuffer {
    private long i;
    private int j;
    private int k;

    public f() {
        super(2);
        this.k = 32;
    }

    private boolean w(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (!A()) {
            return true;
        }
        if (this.j >= this.k || decoderInputBuffer.k() != k()) {
            return false;
        }
        ByteBuffer byteBuffer2 = decoderInputBuffer.f9360c;
        return byteBuffer2 == null || (byteBuffer = this.f9360c) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    public boolean A() {
        return this.j > 0;
    }

    public void B(@IntRange(from = 1) int i) {
        mf.a(i > 0);
        this.k = i;
    }

    @Override // com.google.android.exoplayer2.decoder.DecoderInputBuffer, defpackage.yp
    public void g() {
        super.g();
        this.j = 0;
    }

    public boolean v(DecoderInputBuffer decoderInputBuffer) {
        mf.a(!decoderInputBuffer.s());
        mf.a(!decoderInputBuffer.j());
        mf.a(!decoderInputBuffer.l());
        if (!w(decoderInputBuffer)) {
            return false;
        }
        int i = this.j;
        this.j = i + 1;
        if (i == 0) {
            this.e = decoderInputBuffer.e;
            if (decoderInputBuffer.n()) {
                o(1);
            }
        }
        if (decoderInputBuffer.k()) {
            o(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f9360c;
        if (byteBuffer != null) {
            q(byteBuffer.remaining());
            this.f9360c.put(byteBuffer);
        }
        this.i = decoderInputBuffer.e;
        return true;
    }

    public long x() {
        return this.e;
    }

    public long y() {
        return this.i;
    }

    public int z() {
        return this.j;
    }
}
