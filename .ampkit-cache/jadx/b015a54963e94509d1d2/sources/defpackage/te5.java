package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class te5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cj5 f26478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qg5 f26479b;

    public te5(qg5 qg5Var, cj5 cj5Var) {
        this.f26479b = qg5Var;
        this.f26478a = cj5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f26479b.f25570c) {
            ac5<TResult> ac5Var = this.f26479b.f25569b;
            if (ac5Var != 0) {
                ac5Var.a(this.f26478a);
            }
        }
    }
}
