package defpackage;

/* JADX INFO: loaded from: classes5.dex */
final class tn1 extends ju {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e31<Throwable, k34> f26541a;

    /* JADX WARN: Multi-variable type inference failed */
    public tn1(e31<? super Throwable, k34> e31Var) {
        this.f26541a = e31Var;
    }

    @Override // defpackage.ku
    public void a(Throwable th) {
        this.f26541a.invoke(th);
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
        a(th);
        return k34.f23233a;
    }

    public String toString() {
        return "InvokeOnCancel[" + n90.a(this.f26541a) + '@' + n90.b(this) + ']';
    }
}
