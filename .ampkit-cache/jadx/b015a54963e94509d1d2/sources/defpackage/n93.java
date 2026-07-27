package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class n93 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final n93 f24525c = new n93(-1, false);
    private static final n93 d = new n93(-2, false);
    private static final n93 e = new n93(-1, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f24527b;

    private n93(int i, boolean z) {
        this.f24526a = i;
        this.f24527b = z;
    }

    public static n93 a() {
        return f24525c;
    }

    public static n93 b() {
        return e;
    }

    public boolean c() {
        return this.f24527b;
    }

    public int d() {
        if (f()) {
            throw new IllegalStateException("Rotation is set to use EXIF");
        }
        return this.f24526a;
    }

    public boolean e() {
        return this.f24526a != -2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n93)) {
            return false;
        }
        n93 n93Var = (n93) obj;
        return this.f24526a == n93Var.f24526a && this.f24527b == n93Var.f24527b;
    }

    public boolean f() {
        return this.f24526a == -1;
    }

    public int hashCode() {
        return uc1.c(Integer.valueOf(this.f24526a), Boolean.valueOf(this.f24527b));
    }

    public String toString() {
        return String.format(null, "%d defer:%b", Integer.valueOf(this.f24526a), Boolean.valueOf(this.f24527b));
    }
}
