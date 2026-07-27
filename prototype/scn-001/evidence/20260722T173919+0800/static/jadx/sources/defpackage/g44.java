package defpackage;

import defpackage.tr3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class g44 implements tr3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zp0 f21447a;

    private g44(zp0 zp0Var) {
        this.f21447a = zp0Var;
    }

    public static tr3.a a(zp0 zp0Var) {
        return new g44(zp0Var);
    }

    @Override // tr3.a
    public Object execute() {
        return Integer.valueOf(this.f21447a.cleanUp());
    }
}
