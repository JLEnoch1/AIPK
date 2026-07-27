package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class gq1 {
    public static final j00 a(wp1 wp1Var) {
        return new yp1(wp1Var);
    }

    public static /* synthetic */ j00 b(wp1 wp1Var, int i, Object obj) {
        if ((i & 1) != 0) {
            wp1Var = null;
        }
        return eq1.a(wp1Var);
    }

    public static final void c(CoroutineContext coroutineContext, CancellationException cancellationException) {
        wp1 wp1Var = (wp1) coroutineContext.get(wp1.e0);
        if (wp1Var != null) {
            wp1Var.b(cancellationException);
        }
    }

    public static /* synthetic */ void d(CoroutineContext coroutineContext, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        eq1.c(coroutineContext, cancellationException);
    }

    public static final zj0 e(wp1 wp1Var, zj0 zj0Var) {
        return wp1Var.D(new bk0(zj0Var));
    }

    public static final void f(wp1 wp1Var) {
        if (!wp1Var.isActive()) {
            throw wp1Var.q();
        }
    }

    public static final void g(CoroutineContext coroutineContext) {
        wp1 wp1Var = (wp1) coroutineContext.get(wp1.e0);
        if (wp1Var != null) {
            eq1.g(wp1Var);
        }
    }

    public static final wp1 h(CoroutineContext coroutineContext) {
        wp1 wp1Var = (wp1) coroutineContext.get(wp1.e0);
        if (wp1Var != null) {
            return wp1Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + coroutineContext).toString());
    }
}
