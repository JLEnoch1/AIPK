package defpackage;

/* JADX INFO: loaded from: classes4.dex */
final class ds0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f20263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m70 f20264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m70 f20265c;
    private final cx0 d;

    ds0(m70 m70Var, m70 m70Var2, cx0 cx0Var, boolean z) {
        this.f20264b = m70Var;
        this.f20265c = m70Var2;
        this.d = cx0Var;
        this.f20263a = z;
    }

    private static boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    private static int e(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    cx0 b() {
        return this.d;
    }

    m70 c() {
        return this.f20264b;
    }

    m70 d() {
        return this.f20265c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ds0)) {
            return false;
        }
        ds0 ds0Var = (ds0) obj;
        return a(this.f20264b, ds0Var.f20264b) && a(this.f20265c, ds0Var.f20265c) && a(this.d, ds0Var.d);
    }

    public boolean f() {
        return this.f20265c == null;
    }

    public int hashCode() {
        return (e(this.f20264b) ^ e(this.f20265c)) ^ e(this.d);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.f20264b);
        sb.append(" , ");
        sb.append(this.f20265c);
        sb.append(" : ");
        cx0 cx0Var = this.d;
        sb.append(cx0Var == null ? "null" : Integer.valueOf(cx0Var.c()));
        sb.append(" ]");
        return sb.toString();
    }
}
