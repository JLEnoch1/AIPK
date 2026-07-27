package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;
import defpackage.nz2;
import defpackage.wc1;
import defpackage.zc1;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
abstract class b implements wc1 {
    b() {
    }

    public HashCode hashBytes(byte[] bArr) {
        return hashBytes(bArr, 0, bArr.length);
    }

    public HashCode hashInt(int i) {
        return newHasher(4).putInt(i).e();
    }

    public HashCode hashLong(long j) {
        return newHasher(8).putLong(j).e();
    }

    @Override // defpackage.wc1
    public <T> HashCode hashObject(T t, Funnel<? super T> funnel) {
        return newHasher().d(t, funnel).e();
    }

    public HashCode hashString(CharSequence charSequence, Charset charset) {
        return newHasher().b(charSequence, charset).e();
    }

    public HashCode hashUnencodedChars(CharSequence charSequence) {
        return newHasher(charSequence.length() * 2).a(charSequence).e();
    }

    public zc1 newHasher(int i) {
        nz2.f(i >= 0, "expectedInputSize must be >= 0 but was %s", i);
        return newHasher();
    }

    public HashCode hashBytes(byte[] bArr, int i, int i2) {
        nz2.u(i, i + i2, bArr.length);
        return newHasher(i2).f(bArr, i, i2).e();
    }

    public HashCode hashBytes(ByteBuffer byteBuffer) {
        return newHasher(byteBuffer.remaining()).g(byteBuffer).e();
    }
}
