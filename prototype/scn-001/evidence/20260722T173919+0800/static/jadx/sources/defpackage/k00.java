package defpackage;

/* JADX INFO: loaded from: classes5.dex */
final class k00 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ju f23210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e31<Throwable, k34> f23211c;
    public final Object d;
    public final Throwable e;

    /* JADX WARN: Multi-variable type inference failed */
    public k00(Object obj, ju juVar, e31<? super Throwable, k34> e31Var, Object obj2, Throwable th) {
        this.f23209a = obj;
        this.f23210b = juVar;
        this.f23211c = e31Var;
        this.d = obj2;
        this.e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ k00 b(k00 k00Var, Object obj, ju juVar, e31 e31Var, Object obj2, Throwable th, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = k00Var.f23209a;
        }
        if ((i & 2) != 0) {
            juVar = k00Var.f23210b;
        }
        ju juVar2 = juVar;
        if ((i & 4) != 0) {
            e31Var = k00Var.f23211c;
        }
        e31 e31Var2 = e31Var;
        if ((i & 8) != 0) {
            obj2 = k00Var.d;
        }
        Object obj4 = obj2;
        if ((i & 16) != 0) {
            th = k00Var.e;
        }
        return k00Var.a(obj, juVar2, e31Var2, obj4, th);
    }

    public final k00 a(Object obj, ju juVar, e31<? super Throwable, k34> e31Var, Object obj2, Throwable th) {
        return new k00(obj, juVar, e31Var, obj2, th);
    }

    public final boolean c() {
        return this.e != null;
    }

    public final void d(mu<?> muVar, Throwable th) {
        ju juVar = this.f23210b;
        if (juVar != null) {
            muVar.j(juVar, th);
        }
        e31<Throwable, k34> e31Var = this.f23211c;
        if (e31Var != null) {
            muVar.m(e31Var, th);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k00)) {
            return false;
        }
        k00 k00Var = (k00) obj;
        return pn1.a(this.f23209a, k00Var.f23209a) && pn1.a(this.f23210b, k00Var.f23210b) && pn1.a(this.f23211c, k00Var.f23211c) && pn1.a(this.d, k00Var.d) && pn1.a(this.e, k00Var.e);
    }

    public int hashCode() {
        Object obj = this.f23209a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        ju juVar = this.f23210b;
        int iHashCode2 = (iHashCode + (juVar == null ? 0 : juVar.hashCode())) * 31;
        e31<Throwable, k34> e31Var = this.f23211c;
        int iHashCode3 = (iHashCode2 + (e31Var == null ? 0 : e31Var.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f23209a + ", cancelHandler=" + this.f23210b + ", onCancellation=" + this.f23211c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ k00(Object obj, ju juVar, e31 e31Var, Object obj2, Throwable th, int i, ce0 ce0Var) {
        this(obj, (i & 2) != 0 ? null : juVar, (i & 4) != 0 ? null : e31Var, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : th);
    }
}
