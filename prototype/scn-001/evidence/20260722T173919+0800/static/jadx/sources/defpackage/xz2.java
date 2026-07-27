package defpackage;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public interface xz2<T> {
    @CanIgnoreReturnValue
    boolean apply(T t);

    boolean equals(@CheckForNull Object obj);
}
