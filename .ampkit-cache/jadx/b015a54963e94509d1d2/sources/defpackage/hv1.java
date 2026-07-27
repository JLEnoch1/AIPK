package defpackage;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public class hv1<V> extends FutureTask<V> implements gv1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final uq0 f22004a;

    hv1(Callable<V> callable) {
        super(callable);
        this.f22004a = new uq0();
    }

    public static <V> hv1<V> a(Callable<V> callable) {
        return new hv1<>(callable);
    }

    @Override // defpackage.gv1
    public void addListener(Runnable runnable, Executor executor) {
        this.f22004a.a(runnable, executor);
    }

    @Override // java.util.concurrent.FutureTask
    protected void done() {
        this.f22004a.b();
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    @CanIgnoreReturnValue
    public V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        return nanos <= 2147483647999999999L ? (V) super.get(j, timeUnit) : (V) super.get(Math.min(nanos, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }
}
