package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class os3<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ls3<TResult> f25035a = new ls3<>();

    public ls3<TResult> a() {
        return this.f25035a;
    }

    public void b() {
        if (!d()) {
            throw new IllegalStateException("Cannot cancel a completed task.");
        }
    }

    public void c(Exception exc) {
        if (!e(exc)) {
            throw new IllegalStateException("Cannot set the error on a completed task.");
        }
    }

    public boolean d() {
        return this.f25035a.n();
    }

    public boolean e(Exception exc) {
        return this.f25035a.o(exc);
    }

    public boolean f(TResult tresult) {
        return this.f25035a.p(tresult);
    }

    public void setResult(TResult tresult) {
        if (!f(tresult)) {
            throw new IllegalStateException("Cannot set the result of a completed task.");
        }
    }
}
