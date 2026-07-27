package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class ih6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Task1 f22235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ kj6 f22236b;

    ih6(kj6 kj6Var, Task1 task1) {
        this.f22236b = kj6Var;
        this.f22235a = task1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f22236b.f23387b) {
            kj6 kj6Var = this.f22236b;
            if (kj6Var.f23388c != null) {
                kj6Var.f23388c.onSuccess(this.f22235a.k());
            }
        }
    }
}
