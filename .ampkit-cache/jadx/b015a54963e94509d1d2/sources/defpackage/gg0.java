package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class gg0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jg0 f21545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k04 f21546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u04 f21547c;
    private final pp0 d;

    private gg0(jg0 jg0Var, k04 k04Var, u04 u04Var, pp0 pp0Var) {
        this.f21545a = jg0Var;
        this.f21546b = k04Var;
        this.f21547c = u04Var;
        this.d = pp0Var;
    }

    public static Runnable a(jg0 jg0Var, k04 k04Var, u04 u04Var, pp0 pp0Var) {
        return new gg0(jg0Var, k04Var, u04Var, pp0Var);
    }

    @Override // java.lang.Runnable
    public void run() {
        jg0.c(this.f21545a, this.f21546b, this.f21547c, this.d);
    }
}
