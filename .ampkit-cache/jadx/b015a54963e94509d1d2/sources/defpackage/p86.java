package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class p86 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Task1 f25166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ua6 f25167b;

    p86(ua6 ua6Var, Task1 task1) {
        this.f25167b = ua6Var;
        this.f25166a = task1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f25167b.f26746b) {
            ua6 ua6Var = this.f25167b;
            if (ua6Var.f26747c != null) {
                ua6Var.f26747c.onComplete(this.f25166a);
            }
        }
    }
}
