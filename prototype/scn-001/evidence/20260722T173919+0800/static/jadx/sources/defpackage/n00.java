package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class n00 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f24453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e31<Throwable, k34> f24454b;

    /* JADX WARN: Multi-variable type inference failed */
    public n00(Object obj, e31<? super Throwable, k34> e31Var) {
        this.f24453a = obj;
        this.f24454b = e31Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n00)) {
            return false;
        }
        n00 n00Var = (n00) obj;
        return pn1.a(this.f24453a, n00Var.f24453a) && pn1.a(this.f24454b, n00Var.f24454b);
    }

    public int hashCode() {
        Object obj = this.f24453a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f24454b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.f24453a + ", onCancellation=" + this.f24454b + ')';
    }
}
