package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class oh0<I, O> extends pk<I> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w20<O> f24828b;

    public oh0(w20<O> w20Var) {
        this.f24828b = w20Var;
    }

    @Override // defpackage.pk
    protected void f() {
        this.f24828b.a();
    }

    @Override // defpackage.pk
    protected void g(Throwable th) {
        this.f24828b.onFailure(th);
    }

    @Override // defpackage.pk
    protected void i(float f) {
        this.f24828b.c(f);
    }

    public w20<O> o() {
        return this.f24828b;
    }
}
