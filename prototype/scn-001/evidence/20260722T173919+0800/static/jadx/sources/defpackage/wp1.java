package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public interface wp1 extends CoroutineContext.a {
    public static final b e0 = b.f27525a;

    public static final class a {
        public static /* synthetic */ void a(wp1 wp1Var, CancellationException cancellationException, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            wp1Var.b(cancellationException);
        }

        public static <R> R b(wp1 wp1Var, R r, s31<? super R, ? super CoroutineContext.a, ? extends R> s31Var) {
            return (R) CoroutineContext.a.C0699a.a(wp1Var, r, s31Var);
        }

        public static <E extends CoroutineContext.a> E c(wp1 wp1Var, CoroutineContext.b<E> bVar) {
            return (E) CoroutineContext.a.C0699a.b(wp1Var, bVar);
        }

        public static /* synthetic */ zj0 d(wp1 wp1Var, boolean z, boolean z2, e31 e31Var, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            return wp1Var.E(z, z2, e31Var);
        }

        public static CoroutineContext e(wp1 wp1Var, CoroutineContext.b<?> bVar) {
            return CoroutineContext.a.C0699a.c(wp1Var, bVar);
        }

        public static CoroutineContext f(wp1 wp1Var, CoroutineContext coroutineContext) {
            return CoroutineContext.a.C0699a.d(wp1Var, coroutineContext);
        }
    }

    public static final class b implements CoroutineContext.b<wp1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f27525a = new b();

        private b() {
        }
    }

    zj0 D(e31<? super Throwable, k34> e31Var);

    zj0 E(boolean z, boolean z2, e31<? super Throwable, k34> e31Var);

    nw H(pw pwVar);

    void b(CancellationException cancellationException);

    Object g(o40<? super k34> o40Var);

    boolean isActive();

    boolean isCancelled();

    boolean isCompleted();

    CancellationException q();

    boolean start();
}
