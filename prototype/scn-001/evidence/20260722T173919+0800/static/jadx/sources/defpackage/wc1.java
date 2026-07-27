package defpackage;

import com.google.common.hash.Funnel;
import com.google.common.hash.HashCode;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
public interface wc1 {
    <T> HashCode hashObject(T t, Funnel<? super T> funnel);

    zc1 newHasher();
}
