package androidx.core.util;

import androidx.annotation.RequiresApi;
import defpackage.o40;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(24)
public final class ConsumerKt {
    @RequiresApi(24)
    public static final <T> java.util.function.Consumer<T> asConsumer(o40<? super T> o40Var) {
        pn1.f(o40Var, "<this>");
        return new ContinuationConsumer(o40Var);
    }
}
