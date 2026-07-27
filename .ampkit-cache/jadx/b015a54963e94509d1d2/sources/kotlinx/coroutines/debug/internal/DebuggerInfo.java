package kotlinx.coroutines.debug.internal;

import defpackage.c50;
import defpackage.d50;
import defpackage.q40;
import java.io.Serializable;
import java.lang.Thread;
import java.util.List;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public final class DebuggerInfo implements Serializable {
    private final Long coroutineId;
    private final String dispatcher;
    private final List<StackTraceElement> lastObservedStackTrace;
    private final String lastObservedThreadName;
    private final String lastObservedThreadState;
    private final String name;
    private final long sequenceNumber;
    private final String state;

    public DebuggerInfo(DebugCoroutineInfoImpl debugCoroutineInfoImpl, CoroutineContext coroutineContext) {
        Thread.State state;
        c50 c50Var = (c50) coroutineContext.get(c50.f2408b);
        this.coroutineId = c50Var != null ? Long.valueOf(c50Var.J()) : null;
        q40 q40Var = (q40) coroutineContext.get(q40.b0);
        this.dispatcher = q40Var != null ? q40Var.toString() : null;
        d50 d50Var = (d50) coroutineContext.get(d50.f20025b);
        this.name = d50Var != null ? d50Var.J() : null;
        this.state = debugCoroutineInfoImpl.f();
        Thread thread = debugCoroutineInfoImpl.d;
        this.lastObservedThreadState = (thread == null || (state = thread.getState()) == null) ? null : state.toString();
        Thread thread2 = debugCoroutineInfoImpl.d;
        this.lastObservedThreadName = thread2 != null ? thread2.getName() : null;
        this.lastObservedStackTrace = debugCoroutineInfoImpl.g();
        this.sequenceNumber = debugCoroutineInfoImpl.f23542a;
    }

    public final Long getCoroutineId() {
        return this.coroutineId;
    }

    public final String getDispatcher() {
        return this.dispatcher;
    }

    public final List<StackTraceElement> getLastObservedStackTrace() {
        return this.lastObservedStackTrace;
    }

    public final String getLastObservedThreadName() {
        return this.lastObservedThreadName;
    }

    public final String getLastObservedThreadState() {
        return this.lastObservedThreadState;
    }

    public final String getName() {
        return this.name;
    }

    public final long getSequenceNumber() {
        return this.sequenceNumber;
    }

    public final String getState() {
        return this.state;
    }
}
