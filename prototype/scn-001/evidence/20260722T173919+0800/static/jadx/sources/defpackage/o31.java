package defpackage;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public interface o31<F, T> {
    @CanIgnoreReturnValue
    T apply(F f);

    boolean equals(@CheckForNull Object obj);
}
