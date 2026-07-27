package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class dj extends rs2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f20186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k04 f20187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pp0 f20188c;

    dj(long j, k04 k04Var, pp0 pp0Var) {
        this.f20186a = j;
        if (k04Var == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f20187b = k04Var;
        if (pp0Var == null) {
            throw new NullPointerException("Null event");
        }
        this.f20188c = pp0Var;
    }

    @Override // defpackage.rs2
    public pp0 b() {
        return this.f20188c;
    }

    @Override // defpackage.rs2
    public long c() {
        return this.f20186a;
    }

    @Override // defpackage.rs2
    public k04 d() {
        return this.f20187b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rs2)) {
            return false;
        }
        rs2 rs2Var = (rs2) obj;
        return this.f20186a == rs2Var.c() && this.f20187b.equals(rs2Var.d()) && this.f20188c.equals(rs2Var.b());
    }

    public int hashCode() {
        long j = this.f20186a;
        return this.f20188c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f20187b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f20186a + ", transportContext=" + this.f20187b + ", event=" + this.f20188c + "}";
    }
}
