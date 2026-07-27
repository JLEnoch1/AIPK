package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class pc5<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cj5 f25212a = new cj5();

    public void a(Exception exc) {
        cj5 cj5Var = this.f25212a;
        synchronized (cj5Var.f2509a) {
            if (!cj5Var.f2510b) {
                cj5Var.f2510b = true;
                cj5Var.d = exc;
                cj5Var.f2509a.notifyAll();
                cj5Var.b();
            }
        }
    }

    public void b(TResult tresult) {
        cj5 cj5Var = this.f25212a;
        synchronized (cj5Var.f2509a) {
            if (!cj5Var.f2510b) {
                cj5Var.f2510b = true;
                cj5Var.f2511c = tresult;
                cj5Var.f2509a.notifyAll();
                cj5Var.b();
            }
        }
    }
}
