package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class vj5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wd1 f27136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f27137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27138c;

    public vj5(gk5 gk5Var, wd1 wd1Var, int i, String str) {
        this.f27136a = wd1Var;
        this.f27137b = i;
        this.f27138c = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        wd1 wd1Var = this.f27136a;
        if (wd1Var != null) {
            wd1Var.onFailure(this.f27137b, this.f27138c);
        }
    }
}
