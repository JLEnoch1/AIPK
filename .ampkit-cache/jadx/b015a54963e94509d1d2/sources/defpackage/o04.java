package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class o04<T> implements i04<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k04 f24694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f24695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final qo0 f24696c;
    private final d04<T, byte[]> d;
    private final p04 e;

    o04(k04 k04Var, String str, qo0 qo0Var, d04<T, byte[]> d04Var, p04 p04Var) {
        this.f24694a = k04Var;
        this.f24695b = str;
        this.f24696c = qo0Var;
        this.d = d04Var;
        this.e = p04Var;
    }

    static /* synthetic */ void b(Exception exc) {
    }

    @Override // defpackage.i04
    public void a(kp0<T> kp0Var) {
        c(kp0Var, n04.b());
    }

    public void c(kp0<T> kp0Var, u04 u04Var) {
        this.e.a(te3.a().e(this.f24694a).c(kp0Var).f(this.f24695b).d(this.d).b(this.f24696c).a(), u04Var);
    }
}
