package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.a;

/* JADX INFO: loaded from: classes5.dex */
public final class b50 {
    public static final void a(CoroutineContext coroutineContext, Throwable th) {
        try {
            a50 a50Var = (a50) coroutineContext.get(a50.c0);
            if (a50Var != null) {
                a50Var.handleException(coroutineContext, th);
            } else {
                a.a(coroutineContext, th);
            }
        } catch (Throwable th2) {
            a.a(coroutineContext, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        qq0.a(runtimeException, th);
        return runtimeException;
    }
}
