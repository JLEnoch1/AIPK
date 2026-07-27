package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class lg4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ng4 f23911a;

    private lg4(ng4 ng4Var) {
        this.f23911a = ng4Var;
    }

    public static Runnable a(ng4 ng4Var) {
        return new lg4(ng4Var);
    }

    @Override // java.lang.Runnable
    public void run() {
        ng4 ng4Var = this.f23911a;
        ng4Var.d.b(mg4.a(ng4Var));
    }
}
