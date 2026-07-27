package defpackage;

/* JADX INFO: loaded from: classes5.dex */
final class ak0 extends ju {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zj0 f1307a;

    public ak0(zj0 zj0Var) {
        this.f1307a = zj0Var;
    }

    @Override // defpackage.ku
    public void a(Throwable th) {
        this.f1307a.dispose();
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
        a(th);
        return k34.f23233a;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f1307a + ']';
    }
}
