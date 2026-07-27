package defpackage;

/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class f10 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bu1 f20665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g23 f20666b;

    private f10(bu1 bu1Var, g23 g23Var) {
        this.f20665a = bu1Var;
        this.f20666b = g23Var;
    }

    public static Runnable a(bu1 bu1Var, g23 g23Var) {
        return new f10(bu1Var, g23Var);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f20665a.a(this.f20666b);
    }
}
