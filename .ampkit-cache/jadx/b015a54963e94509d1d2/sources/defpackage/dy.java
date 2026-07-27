package defpackage;

/* JADX INFO: loaded from: classes5.dex */
final class dy implements fy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f20301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f20302b;

    @Override // defpackage.fy
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Double getEndInclusive() {
        return Double.valueOf(this.f20302b);
    }

    @Override // defpackage.fy
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Double getStart() {
        return Double.valueOf(this.f20301a);
    }

    public boolean c() {
        return this.f20301a > this.f20302b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof dy)) {
            return false;
        }
        if (!c() || !((dy) obj).c()) {
            dy dyVar = (dy) obj;
            if (!(this.f20301a == dyVar.f20301a)) {
                return false;
            }
            if (!(this.f20302b == dyVar.f20302b)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (c()) {
            return -1;
        }
        return (ky4.a(this.f20301a) * 31) + ky4.a(this.f20302b);
    }

    public String toString() {
        return this.f20301a + ".." + this.f20302b;
    }
}
