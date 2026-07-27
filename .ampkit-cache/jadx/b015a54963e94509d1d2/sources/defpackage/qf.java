package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class qf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25539c;
    private final int d;
    private boolean e;
    private Long f;

    public qf(String str, String str2, int i, int i2, boolean z, Long l) {
        pn1.f(str, "id");
        pn1.f(str2, "name");
        this.f25537a = str;
        this.f25538b = str2;
        this.f25539c = i;
        this.d = i2;
        this.e = z;
        this.f = l;
    }

    public final int a() {
        return this.f25539c;
    }

    public final String b() {
        return this.f25537a;
    }

    public final Long c() {
        return this.f;
    }

    public final String d() {
        return this.f25538b;
    }

    public final boolean e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qf)) {
            return false;
        }
        qf qfVar = (qf) obj;
        return pn1.a(this.f25537a, qfVar.f25537a) && pn1.a(this.f25538b, qfVar.f25538b) && this.f25539c == qfVar.f25539c && this.d == qfVar.d && this.e == qfVar.e && pn1.a(this.f, qfVar.f);
    }

    public final void f(Long l) {
        this.f = l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    public int hashCode() {
        int iHashCode = ((((((this.f25537a.hashCode() * 31) + this.f25538b.hashCode()) * 31) + this.f25539c) * 31) + this.d) * 31;
        boolean z = this.e;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        Long l = this.f;
        return i + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        return "AssetPathEntity(id=" + this.f25537a + ", name=" + this.f25538b + ", assetCount=" + this.f25539c + ", typeInt=" + this.d + ", isAll=" + this.e + ", modifiedDate=" + this.f + ')';
    }

    public /* synthetic */ qf(String str, String str2, int i, int i2, boolean z, Long l, int i3, ce0 ce0Var) {
        this(str, str2, i, i2, (i3 & 16) != 0 ? false : z, (i3 & 32) != 0 ? null : l);
    }
}
