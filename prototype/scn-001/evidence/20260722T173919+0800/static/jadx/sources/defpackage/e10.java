package defpackage;

/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class e10 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final no2 f20340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g23 f20341b;

    private e10(no2 no2Var, g23 g23Var) {
        this.f20340a = no2Var;
        this.f20341b = g23Var;
    }

    public static Runnable a(no2 no2Var, g23 g23Var) {
        return new e10(no2Var, g23Var);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f20340a.d(this.f20341b);
    }
}
