package defpackage;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
final class vt5 extends qu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hv6 f27212a = new hv6();

    vt5() {
    }

    @Override // defpackage.qu
    public final boolean a() {
        return this.f27212a.m();
    }

    @Override // defpackage.qu
    public final qu b(@NonNull cn2 cn2Var) {
        this.f27212a.g(rs3.f26003a, new xp5(this, cn2Var));
        return this;
    }

    public final void c() {
        this.f27212a.t(null);
    }
}
