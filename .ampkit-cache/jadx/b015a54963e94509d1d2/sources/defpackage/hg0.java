package defpackage;

import defpackage.tr3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class hg0 implements tr3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jg0 f21860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k04 f21861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pp0 f21862c;

    private hg0(jg0 jg0Var, k04 k04Var, pp0 pp0Var) {
        this.f21860a = jg0Var;
        this.f21861b = k04Var;
        this.f21862c = pp0Var;
    }

    public static tr3.a a(jg0 jg0Var, k04 k04Var, pp0 pp0Var) {
        return new hg0(jg0Var, k04Var, pp0Var);
    }

    @Override // tr3.a
    public Object execute() {
        return jg0.b(this.f21860a, this.f21861b, this.f21862c);
    }
}
