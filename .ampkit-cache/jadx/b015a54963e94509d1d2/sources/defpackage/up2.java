package defpackage;

/* JADX INFO: loaded from: classes4.dex */
final class up2<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A f26859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f26860b;

    private up2(A a2, B b2) {
        this.f26859a = a2;
        this.f26860b = b2;
    }

    public static <A, B> up2<A, B> b(A a2, B b2) {
        return new up2<>(a2, b2);
    }

    public A a() {
        return this.f26859a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || up2.class != obj.getClass()) {
            return false;
        }
        up2 up2Var = (up2) obj;
        A a2 = this.f26859a;
        if (a2 == null) {
            if (up2Var.f26859a != null) {
                return false;
            }
        } else if (!a2.equals(up2Var.f26859a)) {
            return false;
        }
        B b2 = this.f26860b;
        if (b2 == null) {
            if (up2Var.f26860b != null) {
                return false;
            }
        } else if (!b2.equals(up2Var.f26860b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        A a2 = this.f26859a;
        int iHashCode = ((a2 == null ? 0 : a2.hashCode()) + 31) * 31;
        B b2 = this.f26860b;
        return iHashCode + (b2 != null ? b2.hashCode() : 0);
    }
}
