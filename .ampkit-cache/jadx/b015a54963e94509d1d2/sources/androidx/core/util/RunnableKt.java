package androidx.core.util;

import defpackage.k34;
import defpackage.o40;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class RunnableKt {
    public static final Runnable asRunnable(o40<? super k34> o40Var) {
        pn1.f(o40Var, "<this>");
        return new ContinuationRunnable(o40Var);
    }
}
