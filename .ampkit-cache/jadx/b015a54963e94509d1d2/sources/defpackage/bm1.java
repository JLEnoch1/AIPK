package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class bm1 implements Iterable<Integer>, os1 {
    public static final a d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2183c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final bm1 a(int i, int i2, int i3) {
            return new bm1(i, i2, i3);
        }
    }

    public bm1(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f2181a = i;
        this.f2182b = s13.c(i, i2, i3);
        this.f2183c = i3;
    }

    public final int a() {
        return this.f2181a;
    }

    public final int c() {
        return this.f2182b;
    }

    public final int e() {
        return this.f2183c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof bm1) {
            if (!isEmpty() || !((bm1) obj).isEmpty()) {
                bm1 bm1Var = (bm1) obj;
                if (this.f2181a != bm1Var.f2181a || this.f2182b != bm1Var.f2182b || this.f2183c != bm1Var.f2183c) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public am1 iterator() {
        return new cm1(this.f2181a, this.f2182b, this.f2183c);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f2181a * 31) + this.f2182b) * 31) + this.f2183c;
    }

    public boolean isEmpty() {
        if (this.f2183c > 0) {
            if (this.f2181a > this.f2182b) {
                return true;
            }
        } else if (this.f2181a < this.f2182b) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb;
        int i;
        if (this.f2183c > 0) {
            sb = new StringBuilder();
            sb.append(this.f2181a);
            sb.append("..");
            sb.append(this.f2182b);
            sb.append(" step ");
            i = this.f2183c;
        } else {
            sb = new StringBuilder();
            sb.append(this.f2181a);
            sb.append(" downTo ");
            sb.append(this.f2182b);
            sb.append(" step ");
            i = -this.f2183c;
        }
        sb.append(i);
        return sb.toString();
    }
}
