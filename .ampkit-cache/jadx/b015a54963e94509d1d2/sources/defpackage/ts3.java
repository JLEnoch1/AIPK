package defpackage;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class ts3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    private boolean f26574b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f26573a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lock")
    private final Queue f26575c = new ArrayDeque();
    private final AtomicReference d = new AtomicReference();

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        synchronized (this.f26573a) {
            if (this.f26575c.isEmpty()) {
                this.f26574b = false;
            } else {
                eu6 eu6Var = (eu6) this.f26575c.remove();
                e(eu6Var.f20602a, eu6Var.f20603b);
            }
        }
    }

    private final void e(Executor executor, final Runnable runnable) {
        try {
            executor.execute(new Runnable() { // from class: xr6
                @Override // java.lang.Runnable
                public final void run() {
                    pw6 pw6Var = new pw6(this.f27849a, null);
                    try {
                        runnable.run();
                        pw6Var.close();
                    } catch (Throwable th) {
                        try {
                            pw6Var.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
            d();
        }
    }

    public void a(@NonNull Executor executor, @NonNull Runnable runnable) {
        synchronized (this.f26573a) {
            if (this.f26574b) {
                this.f26575c.add(new eu6(executor, runnable, null));
            } else {
                this.f26574b = true;
                e(executor, runnable);
            }
        }
    }
}
