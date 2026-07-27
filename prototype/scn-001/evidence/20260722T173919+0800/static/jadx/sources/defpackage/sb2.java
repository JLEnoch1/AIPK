package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class sb2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f26139b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f26140c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    protected final ts3 f26138a = new ts3();

    @NonNull
    public <T> Task1<T> a(@NonNull final Executor executor, @NonNull final Callable<T> callable, @NonNull final qu quVar) {
        mz2.n(this.f26139b.get() > 0);
        if (quVar.a()) {
            return vs3.b();
        }
        final su suVar = new su();
        final ns3 ns3Var = new ns3(suVar.b());
        this.f26138a.a(new Executor() { // from class: kh6
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e) {
                    if (quVar.a()) {
                        suVar.a();
                    } else {
                        ns3Var.b(e);
                    }
                    throw e;
                }
            }
        }, new Runnable() { // from class: mj6
            @Override // java.lang.Runnable
            public final void run() {
                this.f24253a.g(quVar, suVar, callable, ns3Var);
            }
        });
        return ns3Var.a();
    }

    @VisibleForTesting
    @WorkerThread
    public abstract void b() throws MlKitException;

    public void c() {
        this.f26139b.incrementAndGet();
    }

    @WorkerThread
    protected abstract void d();

    public void e(@NonNull Executor executor) {
        f(executor);
    }

    @NonNull
    public Task1<Void> f(@NonNull Executor executor) {
        mz2.n(this.f26139b.get() > 0);
        final ns3 ns3Var = new ns3();
        this.f26138a.a(executor, new Runnable() { // from class: ef6
            @Override // java.lang.Runnable
            public final void run() {
                this.f20472a.h(ns3Var);
            }
        });
        return ns3Var.a();
    }

    final /* synthetic */ void g(qu quVar, su suVar, Callable callable, ns3 ns3Var) {
        try {
            if (quVar.a()) {
                suVar.a();
                return;
            }
            try {
                if (!this.f26140c.get()) {
                    b();
                    this.f26140c.set(true);
                }
                if (quVar.a()) {
                    suVar.a();
                    return;
                }
                Object objCall = callable.call();
                if (quVar.a()) {
                    suVar.a();
                } else {
                    ns3Var.setResult(objCall);
                }
            } catch (RuntimeException e) {
                throw new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e);
            }
        } catch (Exception e2) {
            if (quVar.a()) {
                suVar.a();
            } else {
                ns3Var.b(e2);
            }
        }
    }

    final /* synthetic */ void h(ns3 ns3Var) {
        int iDecrementAndGet = this.f26139b.decrementAndGet();
        mz2.n(iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            d();
            this.f26140c.set(false);
        }
        jp6.a();
        ns3Var.setResult(null);
    }
}
