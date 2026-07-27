package kotlin.text;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r4.c f11552b;

    public g(String str, r4.c cVar) {
        kotlin.jvm.internal.l.d(str, "value");
        kotlin.jvm.internal.l.d(cVar, "range");
        this.f11551a = str;
        this.f11552b = cVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.l.a(this.f11551a, gVar.f11551a) && kotlin.jvm.internal.l.a(this.f11552b, gVar.f11552b);
    }

    public int hashCode() {
        return (this.f11551a.hashCode() * 31) + this.f11552b.hashCode();
    }

    public String toString() {
        return "MatchGroup(value=" + this.f11551a + ", range=" + this.f11552b + ')';
    }
}
