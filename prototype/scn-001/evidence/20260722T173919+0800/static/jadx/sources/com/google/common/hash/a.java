package com.google.common.hash;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.nz2;
import defpackage.zc1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
@CanIgnoreReturnValue
abstract class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f11459a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    a() {
    }

    @Override // com.google.common.hash.c, defpackage.zc1
    public zc1 f(byte[] bArr, int i, int i2) {
        nz2.u(i, i + i2, bArr.length);
        update(bArr, i, i2);
        return this;
    }

    @Override // defpackage.zc1
    public zc1 g(ByteBuffer byteBuffer) {
        update(byteBuffer);
        return this;
    }

    @Override // com.google.common.hash.c, defpackage.k03
    /* JADX INFO: renamed from: h */
    public zc1 c(byte[] bArr) {
        nz2.p(bArr);
        update(bArr);
        return this;
    }

    @Override // com.google.common.hash.c
    public zc1 i(char c2) {
        this.f11459a.putChar(c2);
        return update(2);
    }

    protected abstract void update(byte b2);

    protected void update(byte[] bArr) {
        update(bArr, 0, bArr.length);
    }

    @Override // defpackage.k03
    public zc1 putInt(int i) {
        this.f11459a.putInt(i);
        return update(4);
    }

    @Override // defpackage.k03
    public zc1 putLong(long j) {
        this.f11459a.putLong(j);
        return update(8);
    }

    protected void update(byte[] bArr, int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            update(bArr[i3]);
        }
    }

    protected void update(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            update(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            f.c(byteBuffer, byteBuffer.limit());
        } else {
            for (int iRemaining = byteBuffer.remaining(); iRemaining > 0; iRemaining--) {
                update(byteBuffer.get());
            }
        }
    }

    private zc1 update(int i) {
        try {
            update(this.f11459a.array(), 0, i);
            return this;
        } finally {
            f.a(this.f11459a);
        }
    }
}
