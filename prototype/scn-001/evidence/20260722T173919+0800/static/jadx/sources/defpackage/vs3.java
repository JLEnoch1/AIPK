package defpackage;

import androidx.annotation.NonNull;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class vs3 {
    public static <TResult> TResult a(@NonNull Task1<TResult> task1) throws ExecutionException, InterruptedException {
        mz2.i();
        mz2.g();
        mz2.l(task1, "Task must not be null");
        if (task1.m()) {
            return (TResult) e(task1);
        }
        qq5 qq5Var = new qq5(null);
        f(task1, qq5Var);
        qq5Var.a();
        return (TResult) e(task1);
    }

    @NonNull
    public static <TResult> Task1<TResult> b() {
        hv6 hv6Var = new hv6();
        hv6Var.r();
        return hv6Var;
    }

    @NonNull
    public static <TResult> Task1<TResult> c(@NonNull Exception exc) {
        hv6 hv6Var = new hv6();
        hv6Var.p(exc);
        return hv6Var;
    }

    @NonNull
    @Deprecated
    public static <TResult> Task1<TResult> call(@NonNull Callable<TResult> callable) {
        return call(rs3.f26003a, callable);
    }

    @NonNull
    public static <TResult> Task1<TResult> d(TResult tresult) {
        hv6 hv6Var = new hv6();
        hv6Var.q(tresult);
        return hv6Var;
    }

    private static Object e(@NonNull Task1 task1) throws ExecutionException {
        if (task1.n()) {
            return task1.k();
        }
        if (task1.l()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task1.j());
    }

    private static void f(Task1 task1, vq5 vq5Var) {
        Executor executor = rs3.f26004b;
        task1.g(executor, vq5Var);
        task1.e(executor, vq5Var);
        task1.a(executor, vq5Var);
    }

    @NonNull
    @Deprecated
    public static <TResult> Task1<TResult> call(@NonNull Executor executor, @NonNull Callable<TResult> callable) {
        mz2.l(executor, "Executor must not be null");
        mz2.l(callable, "Callback must not be null");
        hv6 hv6Var = new hv6();
        executor.execute(new zx6(hv6Var, callable));
        return hv6Var;
    }
}
