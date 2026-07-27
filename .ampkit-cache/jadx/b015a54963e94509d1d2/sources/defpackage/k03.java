package defpackage;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
@CanIgnoreReturnValue
public interface k03 {
    k03 a(CharSequence charSequence);

    k03 b(CharSequence charSequence, Charset charset);

    k03 c(byte[] bArr);

    k03 putInt(int i);

    k03 putLong(long j);
}
