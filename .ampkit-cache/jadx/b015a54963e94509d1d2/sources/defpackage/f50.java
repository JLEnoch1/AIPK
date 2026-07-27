package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.b;

/* JADX INFO: loaded from: classes5.dex */
public final class f50 {
    public static final e50 a(CoroutineContext coroutineContext) {
        if (coroutineContext.get(wp1.e0) == null) {
            coroutineContext = coroutineContext.plus(gq1.b(null, 1, null));
        }
        return new f40(coroutineContext);
    }

    public static final void b(e50 e50Var, CancellationException cancellationException) {
        wp1 wp1Var = (wp1) e50Var.getCoroutineContext().get(wp1.e0);
        if (wp1Var != null) {
            wp1Var.b(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + e50Var).toString());
    }

    public static /* synthetic */ void c(e50 e50Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        b(e50Var, cancellationException);
    }

    public static final <R> Object d(s31<? super e50, ? super o40<? super R>, ? extends Object> s31Var, o40<? super R> o40Var) {
        yc3 yc3Var = new yc3(o40Var.getContext(), o40Var);
        Object objE = h34.e(yc3Var, yc3Var, s31Var);
        if (objE == b.d()) {
            m90.c(o40Var);
        }
        return objE;
    }
}
