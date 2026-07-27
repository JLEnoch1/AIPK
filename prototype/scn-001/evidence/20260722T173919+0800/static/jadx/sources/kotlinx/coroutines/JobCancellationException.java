package kotlinx.coroutines;

import defpackage.pn1;
import defpackage.wp1;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes5.dex */
public final class JobCancellationException extends CancellationException {
    public final transient wp1 job;

    public JobCancellationException(String str, Throwable th, wp1 wp1Var) {
        super(str);
        this.job = wp1Var;
        if (th != null) {
            initCause(th);
        }
    }

    public JobCancellationException createCopy() {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof JobCancellationException) {
                JobCancellationException jobCancellationException = (JobCancellationException) obj;
                if (!pn1.a(jobCancellationException.getMessage(), getMessage()) || !pn1.a(jobCancellationException.job, this.job) || !pn1.a(jobCancellationException.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        pn1.c(message);
        int iHashCode = ((message.hashCode() * 31) + this.job.hashCode()) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.job;
    }
}
