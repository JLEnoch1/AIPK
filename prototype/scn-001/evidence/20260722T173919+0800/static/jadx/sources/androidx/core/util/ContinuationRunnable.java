package androidx.core.util;

import defpackage.k34;
import defpackage.o40;
import defpackage.pn1;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;

/* JADX INFO: loaded from: classes.dex */
final class ContinuationRunnable extends AtomicBoolean implements Runnable {
    private final o40<k34> continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContinuationRunnable(o40<? super k34> o40Var) {
        super(false);
        pn1.f(o40Var, "continuation");
        this.continuation = o40Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (compareAndSet(false, true)) {
            o40<k34> o40Var = this.continuation;
            Result.a aVar = Result.Companion;
            o40Var.resumeWith(Result.m788constructorimpl(k34.f23233a));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "ContinuationRunnable(ran = " + get() + ')';
    }
}
