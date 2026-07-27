package com.google.common.hash;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.nz2;
import defpackage.zc1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
@CanIgnoreReturnValue
abstract class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f11460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11462c;

    protected d(int i) {
        this(i, i);
    }

    private void k() {
        f.b(this.f11460a);
        while (this.f11460a.remaining() >= this.f11462c) {
            m(this.f11460a);
        }
        this.f11460a.compact();
    }

    private void l() {
        if (this.f11460a.remaining() < 8) {
            k();
        }
    }

    private zc1 o(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= this.f11460a.remaining()) {
            this.f11460a.put(byteBuffer);
            l();
            return this;
        }
        int iPosition = this.f11461b - this.f11460a.position();
        for (int i = 0; i < iPosition; i++) {
            this.f11460a.put(byteBuffer.get());
        }
        k();
        while (byteBuffer.remaining() >= this.f11462c) {
            m(byteBuffer);
        }
        this.f11460a.put(byteBuffer);
        return this;
    }

    @Override // defpackage.zc1
    public final HashCode e() {
        k();
        f.b(this.f11460a);
        if (this.f11460a.remaining() > 0) {
            n(this.f11460a);
            ByteBuffer byteBuffer = this.f11460a;
            f.c(byteBuffer, byteBuffer.limit());
        }
        return j();
    }

    @Override // com.google.common.hash.c, defpackage.zc1
    public final zc1 f(byte[] bArr, int i, int i2) {
        return o(ByteBuffer.wrap(bArr, i, i2).order(ByteOrder.LITTLE_ENDIAN));
    }

    @Override // defpackage.zc1
    public final zc1 g(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder = byteBuffer.order();
        try {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            return o(byteBuffer);
        } finally {
            byteBuffer.order(byteOrderOrder);
        }
    }

    @Override // com.google.common.hash.c
    public final zc1 i(char c2) {
        this.f11460a.putChar(c2);
        l();
        return this;
    }

    protected abstract HashCode j();

    protected abstract void m(ByteBuffer byteBuffer);

    protected abstract void n(ByteBuffer byteBuffer);

    protected d(int i, int i2) {
        nz2.d(i2 % i == 0);
        this.f11460a = ByteBuffer.allocate(i2 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.f11461b = i2;
        this.f11462c = i;
    }

    @Override // defpackage.k03
    public final zc1 putInt(int i) {
        this.f11460a.putInt(i);
        l();
        return this;
    }

    @Override // defpackage.k03
    public final zc1 putLong(long j) {
        this.f11460a.putLong(j);
        l();
        return this;
    }
}
