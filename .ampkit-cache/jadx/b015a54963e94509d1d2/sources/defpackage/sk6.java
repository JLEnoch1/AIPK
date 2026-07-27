package defpackage;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class sk6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Task1 f26253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bm6 f26254b;

    sk6(bm6 bm6Var, Task1 task1) {
        this.f26254b = bm6Var;
        this.f26253a = task1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task1 task1Then = this.f26254b.f2190b.then(this.f26253a.k());
            if (task1Then == null) {
                this.f26254b.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            bm6 bm6Var = this.f26254b;
            Executor executor = rs3.f26004b;
            task1Then.g(executor, bm6Var);
            task1Then.e(executor, this.f26254b);
            task1Then.a(executor, this.f26254b);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                this.f26254b.onFailure((Exception) e.getCause());
            } else {
                this.f26254b.onFailure(e);
            }
        } catch (CancellationException unused) {
            this.f26254b.onCanceled();
        } catch (Exception e2) {
            this.f26254b.onFailure(e2);
        }
    }
}
