package androidx.core.os;

import android.os.OutcomeReceiver;
import androidx.annotation.RequiresApi;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import java.lang.Throwable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(31)
final class ContinuationOutcomeReceiver<R, E extends Throwable> extends AtomicBoolean implements OutcomeReceiver<R, E> {
    private final o40<R> continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContinuationOutcomeReceiver(o40<? super R> o40Var) {
        super(false);
        pn1.f(o40Var, "continuation");
        this.continuation = o40Var;
    }

    @Override // android.os.OutcomeReceiver
    public void onError(E e) {
        pn1.f(e, "error");
        if (compareAndSet(false, true)) {
            o40<R> o40Var = this.continuation;
            Result.a aVar = Result.Companion;
            o40Var.resumeWith(Result.m788constructorimpl(p83.a(e)));
        }
    }

    @Override // android.os.OutcomeReceiver
    public void onResult(R r) {
        pn1.f(r, "result");
        if (compareAndSet(false, true)) {
            this.continuation.resumeWith(Result.m788constructorimpl(r));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
