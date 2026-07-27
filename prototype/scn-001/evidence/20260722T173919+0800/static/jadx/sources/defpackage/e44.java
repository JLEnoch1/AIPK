package defpackage;

import defpackage.tr3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class e44 implements tr3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i44 f20382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k04 f20383b;

    private e44(i44 i44Var, k04 k04Var) {
        this.f20382a = i44Var;
        this.f20383b = k04Var;
    }

    public static tr3.a a(i44 i44Var, k04 k04Var) {
        return new e44(i44Var, k04Var);
    }

    @Override // tr3.a
    public Object execute() {
        return this.f20382a.f22099c.f(this.f20383b);
    }
}
