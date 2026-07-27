package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class xp5 implements bn2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cn2 f27836a;

    xp5(vt5 vt5Var, cn2 cn2Var) {
        this.f27836a = cn2Var;
    }

    @Override // defpackage.bn2
    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        this.f27836a.onCanceled();
    }
}
