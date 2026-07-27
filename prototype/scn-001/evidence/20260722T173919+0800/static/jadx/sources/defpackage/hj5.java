package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class hj5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wd1 f21913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21914b;

    public hj5(gk5 gk5Var, wd1 wd1Var, Object obj) {
        this.f21913a = wd1Var;
        this.f21914b = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        wd1 wd1Var = this.f21913a;
        if (wd1Var != null) {
            wd1Var.onSuccess(this.f21914b);
        }
    }
}
