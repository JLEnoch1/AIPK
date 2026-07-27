package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class bk0 extends hq1 {
    private final zj0 e;

    public bk0(zj0 zj0Var) {
        this.e = zj0Var;
    }

    @Override // defpackage.o00
    public void P(Throwable th) {
        this.e.dispose();
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
        P(th);
        return k34.f23233a;
    }
}
