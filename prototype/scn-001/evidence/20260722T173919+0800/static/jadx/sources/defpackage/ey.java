package defpackage;

/* JADX INFO: loaded from: classes5.dex */
final class ey implements fy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f20632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f20633b;

    @Override // defpackage.fy
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float getEndInclusive() {
        return Float.valueOf(this.f20633b);
    }

    @Override // defpackage.fy
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float getStart() {
        return Float.valueOf(this.f20632a);
    }

    public boolean c() {
        return this.f20632a > this.f20633b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ey)) {
            return false;
        }
        if (!c() || !((ey) obj).c()) {
            ey eyVar = (ey) obj;
            if (!(this.f20632a == eyVar.f20632a)) {
                return false;
            }
            if (!(this.f20633b == eyVar.f20633b)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (c()) {
            return -1;
        }
        return (Float.floatToIntBits(this.f20632a) * 31) + Float.floatToIntBits(this.f20633b);
    }

    public String toString() {
        return this.f20632a + ".." + this.f20633b;
    }
}
