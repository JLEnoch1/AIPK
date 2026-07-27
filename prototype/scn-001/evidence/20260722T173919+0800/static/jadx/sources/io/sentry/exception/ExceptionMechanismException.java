package io.sentry.exception;

import defpackage.tl2;
import defpackage.z12;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class ExceptionMechanismException extends RuntimeException {
    private static final long serialVersionUID = 142345454265713915L;
    private final z12 exceptionMechanism;
    private final boolean snapshot;
    private final Thread thread;
    private final Throwable throwable;

    public ExceptionMechanismException(z12 z12Var, Throwable th, Thread thread, boolean z) {
        this.exceptionMechanism = (z12) tl2.c(z12Var, "Mechanism is required.");
        this.throwable = (Throwable) tl2.c(th, "Throwable is required.");
        this.thread = (Thread) tl2.c(thread, "Thread is required.");
        this.snapshot = z;
    }

    public z12 getExceptionMechanism() {
        return this.exceptionMechanism;
    }

    public Thread getThread() {
        return this.thread;
    }

    public Throwable getThrowable() {
        return this.throwable;
    }

    public boolean isSnapshot() {
        return this.snapshot;
    }

    public ExceptionMechanismException(z12 z12Var, Throwable th, Thread thread) {
        this(z12Var, th, thread, false);
    }
}
