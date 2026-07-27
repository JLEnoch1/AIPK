package com.google.common.hash;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.zc1;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
@CanIgnoreReturnValue
abstract class c implements zc1 {
    c() {
    }

    @Override // defpackage.zc1
    public <T> zc1 d(T t, Funnel<? super T> funnel) {
        funnel.funnel(t, this);
        return this;
    }

    @Override // defpackage.zc1
    public abstract zc1 f(byte[] bArr, int i, int i2);

    @Override // defpackage.k03
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public zc1 c(byte[] bArr) {
        return f(bArr, 0, bArr.length);
    }

    public abstract zc1 i(char c2);

    @Override // defpackage.k03
    public zc1 a(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            i(charSequence.charAt(i));
        }
        return this;
    }

    @Override // defpackage.k03
    public zc1 b(CharSequence charSequence, Charset charset) {
        return c(charSequence.toString().getBytes(charset));
    }
}
