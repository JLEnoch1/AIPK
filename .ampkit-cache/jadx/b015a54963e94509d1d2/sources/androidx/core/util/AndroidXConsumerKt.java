package androidx.core.util;

import defpackage.o40;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidXConsumerKt {
    public static final <T> Consumer<T> asAndroidXConsumer(o40<? super T> o40Var) {
        pn1.f(o40Var, "<this>");
        return new AndroidXContinuationConsumer(o40Var);
    }
}
