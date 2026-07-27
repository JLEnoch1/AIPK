package androidx.core.os;

import android.os.OutcomeReceiver;
import androidx.annotation.RequiresApi;
import defpackage.o40;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(31)
public final class OutcomeReceiverKt {
    @RequiresApi(31)
    public static final <R, E extends Throwable> OutcomeReceiver<R, E> asOutcomeReceiver(o40<? super R> o40Var) {
        pn1.f(o40Var, "<this>");
        return new ContinuationOutcomeReceiver(o40Var);
    }
}
