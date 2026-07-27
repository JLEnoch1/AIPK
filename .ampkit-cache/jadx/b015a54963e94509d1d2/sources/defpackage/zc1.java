package defpackage;

import com.google.common.hash.Funnel;
import com.google.common.hash.HashCode;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
@CanIgnoreReturnValue
public interface zc1 extends k03 {
    @Override // defpackage.k03
    zc1 a(CharSequence charSequence);

    @Override // defpackage.k03
    zc1 b(CharSequence charSequence, Charset charset);

    <T> zc1 d(T t, Funnel<? super T> funnel);

    HashCode e();

    zc1 f(byte[] bArr, int i, int i2);

    zc1 g(ByteBuffer byteBuffer);

    @Override // defpackage.k03
    zc1 putInt(int i);

    @Override // defpackage.k03
    zc1 putLong(long j);
}
