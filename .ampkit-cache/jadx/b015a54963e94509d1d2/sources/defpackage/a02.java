package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class a02 implements Iterable<Long>, os1 {
    public static final a d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f1139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f1140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f1141c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final a02 a(long j, long j2, long j3) {
            return new a02(j, j2, j3);
        }
    }

    public a02(long j, long j2, long j3) {
        if (j3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j3 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.f1139a = j;
        this.f1140b = s13.d(j, j2, j3);
        this.f1141c = j3;
    }

    public final long a() {
        return this.f1139a;
    }

    public final long c() {
        return this.f1140b;
    }

    public final long e() {
        return this.f1141c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a02) {
            if (!isEmpty() || !((a02) obj).isEmpty()) {
                a02 a02Var = (a02) obj;
                if (this.f1139a != a02Var.f1139a || this.f1140b != a02Var.f1140b || this.f1141c != a02Var.f1141c) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public zz1 iterator() {
        return new b02(this.f1139a, this.f1140b, this.f1141c);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = 31;
        long j2 = this.f1139a;
        long j3 = this.f1140b;
        long j4 = j * (((j2 ^ (j2 >>> 32)) * j) + (j3 ^ (j3 >>> 32)));
        long j5 = this.f1141c;
        return (int) (j4 + (j5 ^ (j5 >>> 32)));
    }

    public boolean isEmpty() {
        long j = this.f1141c;
        long j2 = this.f1139a;
        long j3 = this.f1140b;
        if (j > 0) {
            if (j2 > j3) {
                return true;
            }
        } else if (j2 < j3) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb;
        long j;
        if (this.f1141c > 0) {
            sb = new StringBuilder();
            sb.append(this.f1139a);
            sb.append("..");
            sb.append(this.f1140b);
            sb.append(" step ");
            j = this.f1141c;
        } else {
            sb = new StringBuilder();
            sb.append(this.f1139a);
            sb.append(" downTo ");
            sb.append(this.f1140b);
            sb.append(" step ");
            j = -this.f1141c;
        }
        sb.append(j);
        return sb.toString();
    }
}
