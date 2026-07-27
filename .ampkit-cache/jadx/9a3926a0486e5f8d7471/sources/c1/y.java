package c1;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f3380c = new y(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3382b;

    public y(long j6, long j7) {
        this.f3381a = j6;
        this.f3382b = j7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y.class != obj.getClass()) {
            return false;
        }
        y yVar = (y) obj;
        return this.f3381a == yVar.f3381a && this.f3382b == yVar.f3382b;
    }

    public int hashCode() {
        return (((int) this.f3381a) * 31) + ((int) this.f3382b);
    }

    public String toString() {
        long j6 = this.f3381a;
        long j7 = this.f3382b;
        StringBuilder sb = new StringBuilder(60);
        sb.append("[timeUs=");
        sb.append(j6);
        sb.append(", position=");
        sb.append(j7);
        sb.append("]");
        return sb.toString();
    }
}
