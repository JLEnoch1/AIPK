package defpackage;

import defpackage.tr3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class mg4 implements tr3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ng4 f24226a;

    private mg4(ng4 ng4Var) {
        this.f24226a = ng4Var;
    }

    public static tr3.a a(ng4 ng4Var) {
        return new mg4(ng4Var);
    }

    @Override // tr3.a
    public Object execute() {
        return ng4.b(this.f24226a);
    }
}
