package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class nf5<TResult> implements n95<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ac5<TResult> f24564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24565b = new Object();

    public nf5(ac5<TResult> ac5Var) {
        this.f24564a = ac5Var;
    }

    @Override // defpackage.n95
    public final void a(cj5 cj5Var) {
        synchronized (this.f24565b) {
            ac5<TResult> ac5Var = this.f24564a;
            if (ac5Var != null) {
                ac5Var.a(cj5Var);
            }
        }
    }
}
