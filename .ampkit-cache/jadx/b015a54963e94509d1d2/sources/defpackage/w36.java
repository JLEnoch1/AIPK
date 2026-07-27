package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class w36 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i66 f27289a;

    w36(i66 i66Var) {
        this.f27289a = i66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f27289a.f22118b) {
            i66 i66Var = this.f27289a;
            if (i66Var.f22119c != null) {
                i66Var.f22119c.onCanceled();
            }
        }
    }
}
