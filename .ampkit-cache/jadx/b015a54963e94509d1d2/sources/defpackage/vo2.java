package defpackage;

import xyz.adscope.common.v2.persistent.db.IBaseDBOperator;

/* JADX INFO: loaded from: classes3.dex */
public final class vo2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f27171b;

    public vo2(String str, boolean z) {
        pn1.f(str, "key");
        this.f27170a = str;
        this.f27171b = z;
    }

    public final String a() {
        return this.f27170a + ' ' + (this.f27171b ? IBaseDBOperator.ORDER_BY_ASC : IBaseDBOperator.ORDER_BY_DESC);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vo2)) {
            return false;
        }
        vo2 vo2Var = (vo2) obj;
        return pn1.a(this.f27170a, vo2Var.f27170a) && this.f27171b == vo2Var.f27171b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int iHashCode = this.f27170a.hashCode() * 31;
        boolean z = this.f27171b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public String toString() {
        return "OrderByCond(key=" + this.f27170a + ", asc=" + this.f27171b + ')';
    }
}
