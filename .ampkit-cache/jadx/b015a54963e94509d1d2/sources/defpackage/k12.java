package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class k12 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final em1 f23213b;

    public k12(String str, em1 em1Var) {
        pn1.f(str, "value");
        pn1.f(em1Var, "range");
        this.f23212a = str;
        this.f23213b = em1Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k12)) {
            return false;
        }
        k12 k12Var = (k12) obj;
        return pn1.a(this.f23212a, k12Var.f23212a) && pn1.a(this.f23213b, k12Var.f23213b);
    }

    public int hashCode() {
        return (this.f23212a.hashCode() * 31) + this.f23213b.hashCode();
    }

    public String toString() {
        return "MatchGroup(value=" + this.f23212a + ", range=" + this.f23213b + ')';
    }
}
