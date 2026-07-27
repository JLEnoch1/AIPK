package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class uk1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f26818b;

    public uk1(int i, T t) {
        this.f26817a = i;
        this.f26818b = t;
    }

    public final int a() {
        return this.f26817a;
    }

    public final T b() {
        return this.f26818b;
    }

    public final int c() {
        return this.f26817a;
    }

    public final T d() {
        return this.f26818b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uk1)) {
            return false;
        }
        uk1 uk1Var = (uk1) obj;
        return this.f26817a == uk1Var.f26817a && pn1.a(this.f26818b, uk1Var.f26818b);
    }

    public int hashCode() {
        int i = this.f26817a * 31;
        T t = this.f26818b;
        return i + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        return "IndexedValue(index=" + this.f26817a + ", value=" + this.f26818b + ')';
    }
}
