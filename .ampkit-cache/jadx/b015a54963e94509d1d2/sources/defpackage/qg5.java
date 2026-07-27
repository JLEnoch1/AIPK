package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class qg5<TResult> implements n95<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Executor f25568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ac5<TResult> f25569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f25570c = new Object();

    public qg5(Executor executor, ac5<TResult> ac5Var) {
        this.f25569b = ac5Var;
        this.f25568a = executor;
    }

    @Override // defpackage.n95
    public final void a(cj5 cj5Var) {
        this.f25568a.execute(new te5(this, cj5Var));
    }
}
