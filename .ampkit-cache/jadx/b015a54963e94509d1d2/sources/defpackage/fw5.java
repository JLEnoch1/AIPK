package defpackage;

import com.google.android.gms.tasks.RuntimeExecutionException;

/* JADX INFO: loaded from: classes3.dex */
final class fw5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Task1 f21389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ xx5 f21390b;

    fw5(xx5 xx5Var, Task1 task1) {
        this.f21390b = xx5Var;
        this.f21389a = task1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f21389a.l()) {
            this.f21390b.f27903c.r();
            return;
        }
        try {
            this.f21390b.f27903c.q(this.f21390b.f27902b.a(this.f21389a));
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                this.f21390b.f27903c.p((Exception) e.getCause());
            } else {
                this.f21390b.f27903c.p(e);
            }
        } catch (Exception e2) {
            this.f21390b.f27903c.p(e2);
        }
    }
}
