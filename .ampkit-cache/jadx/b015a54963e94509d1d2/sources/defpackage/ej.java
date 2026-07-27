package defpackage;

import defpackage.te3;

/* JADX INFO: loaded from: classes3.dex */
final class ej extends te3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k04 f20501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kp0<?> f20503c;
    private final d04<?, byte[]> d;
    private final qo0 e;

    static final class b extends te3.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private k04 f20504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f20505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private kp0<?> f20506c;
        private d04<?, byte[]> d;
        private qo0 e;

        b() {
        }

        @Override // te3.a
        public te3 a() {
            String str = "";
            if (this.f20504a == null) {
                str = " transportContext";
            }
            if (this.f20505b == null) {
                str = str + " transportName";
            }
            if (this.f20506c == null) {
                str = str + " event";
            }
            if (this.d == null) {
                str = str + " transformer";
            }
            if (this.e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new ej(this.f20504a, this.f20505b, this.f20506c, this.d, this.e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // te3.a
        te3.a b(qo0 qo0Var) {
            if (qo0Var == null) {
                throw new NullPointerException("Null encoding");
            }
            this.e = qo0Var;
            return this;
        }

        @Override // te3.a
        te3.a c(kp0<?> kp0Var) {
            if (kp0Var == null) {
                throw new NullPointerException("Null event");
            }
            this.f20506c = kp0Var;
            return this;
        }

        @Override // te3.a
        te3.a d(d04<?, byte[]> d04Var) {
            if (d04Var == null) {
                throw new NullPointerException("Null transformer");
            }
            this.d = d04Var;
            return this;
        }

        @Override // te3.a
        public te3.a e(k04 k04Var) {
            if (k04Var == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f20504a = k04Var;
            return this;
        }

        @Override // te3.a
        public te3.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f20505b = str;
            return this;
        }
    }

    @Override // defpackage.te3
    public qo0 b() {
        return this.e;
    }

    @Override // defpackage.te3
    kp0<?> c() {
        return this.f20503c;
    }

    @Override // defpackage.te3
    d04<?, byte[]> e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof te3)) {
            return false;
        }
        te3 te3Var = (te3) obj;
        return this.f20501a.equals(te3Var.f()) && this.f20502b.equals(te3Var.g()) && this.f20503c.equals(te3Var.c()) && this.d.equals(te3Var.e()) && this.e.equals(te3Var.b());
    }

    @Override // defpackage.te3
    public k04 f() {
        return this.f20501a;
    }

    @Override // defpackage.te3
    public String g() {
        return this.f20502b;
    }

    public int hashCode() {
        return ((((((((this.f20501a.hashCode() ^ 1000003) * 1000003) ^ this.f20502b.hashCode()) * 1000003) ^ this.f20503c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f20501a + ", transportName=" + this.f20502b + ", event=" + this.f20503c + ", transformer=" + this.d + ", encoding=" + this.e + "}";
    }

    private ej(k04 k04Var, String str, kp0<?> kp0Var, d04<?, byte[]> d04Var, qo0 qo0Var) {
        this.f20501a = k04Var;
        this.f20502b = str;
        this.f20503c = kp0Var;
        this.d = d04Var;
        this.e = qo0Var;
    }
}
