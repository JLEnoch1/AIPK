package kotlinx.coroutines;

import defpackage.wp1;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes5.dex */
public final class TimeoutCancellationException extends CancellationException {
    public final transient wp1 coroutine;

    public TimeoutCancellationException(String str, wp1 wp1Var) {
        super(str);
        this.coroutine = wp1Var;
    }

    public TimeoutCancellationException createCopy() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        TimeoutCancellationException timeoutCancellationException = new TimeoutCancellationException(message, this.coroutine);
        timeoutCancellationException.initCause(this);
        return timeoutCancellationException;
    }

    public TimeoutCancellationException(String str) {
        this(str, null);
    }
}
