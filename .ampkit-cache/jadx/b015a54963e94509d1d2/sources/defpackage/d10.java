package defpackage;

/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class d10 implements g23 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h10 f19992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r00 f19993b;

    private d10(h10 h10Var, r00 r00Var) {
        this.f19992a = h10Var;
        this.f19993b = r00Var;
    }

    public static g23 a(h10 h10Var, r00 r00Var) {
        return new d10(h10Var, r00Var);
    }

    @Override // defpackage.g23
    public Object get() {
        h10 h10Var = this.f19992a;
        r00 r00Var = this.f19993b;
        return r00Var.d().a(new c83(r00Var, h10Var));
    }
}
