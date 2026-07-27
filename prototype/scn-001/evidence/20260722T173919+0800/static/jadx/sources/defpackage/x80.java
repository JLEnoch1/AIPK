package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class x80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f27679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f27680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f27681c;

    public x80(long j, long j2, boolean z) {
        this.f27679a = j;
        this.f27680b = j2;
        this.f27681c = z;
    }

    public final boolean a() {
        return this.f27681c;
    }

    public final long b() {
        return this.f27680b;
    }

    public final long c() {
        return this.f27679a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x80)) {
            return false;
        }
        x80 x80Var = (x80) obj;
        return this.f27679a == x80Var.f27679a && this.f27680b == x80Var.f27680b && this.f27681c == x80Var.f27681c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iA = ((lr4.a(this.f27679a) * 31) + lr4.a(this.f27680b)) * 31;
        boolean z = this.f27681c;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iA + r1;
    }

    public String toString() {
        return "DateCond(minMs=" + this.f27679a + ", maxMs=" + this.f27680b + ", ignore=" + this.f27681c + ')';
    }
}
