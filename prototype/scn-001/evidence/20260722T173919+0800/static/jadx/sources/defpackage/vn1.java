package defpackage;

/* JADX INFO: loaded from: classes5.dex */
final class vn1 extends hq1 {
    private final e31<Throwable, k34> e;

    /* JADX WARN: Multi-variable type inference failed */
    public vn1(e31<? super Throwable, k34> e31Var) {
        this.e = e31Var;
    }

    @Override // defpackage.o00
    public void P(Throwable th) {
        this.e.invoke(th);
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
        P(th);
        return k34.f23233a;
    }
}
