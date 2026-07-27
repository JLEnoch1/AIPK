package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class vc6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Task1 f27061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cf6 f27062b;

    vc6(cf6 cf6Var, Task1 task1) {
        this.f27062b = cf6Var;
        this.f27061a = task1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f27062b.f2477b) {
            cf6 cf6Var = this.f27062b;
            if (cf6Var.f2478c != null) {
                cf6Var.f2478c.onFailure((Exception) mz2.k(this.f27061a.j()));
            }
        }
    }
}
