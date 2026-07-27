package kotlinx.coroutines.flow.internal;

import defpackage.my0;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes5.dex */
public final class AbortFlowException extends CancellationException {
    public final transient my0<?> owner;

    public AbortFlowException(my0<?> my0Var) {
        super("Flow was aborted, no more elements needed");
        this.owner = my0Var;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
