package defpackage;

import androidx.annotation.Nullable;
import defpackage.pp0;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class aj extends pp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f1291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mo0 f1292c;
    private final long d;
    private final long e;
    private final Map<String, String> f;

    static final class b extends pp0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f1294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private mo0 f1295c;
        private Long d;
        private Long e;
        private Map<String, String> f;

        b() {
        }

        @Override // pp0.a
        public pp0 d() {
            String str = "";
            if (this.f1293a == null) {
                str = " transportName";
            }
            if (this.f1295c == null) {
                str = str + " encodedPayload";
            }
            if (this.d == null) {
                str = str + " eventMillis";
            }
            if (this.e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new aj(this.f1293a, this.f1294b, this.f1295c, this.d.longValue(), this.e.longValue(), this.f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // pp0.a
        protected Map<String, String> e() {
            Map<String, String> map = this.f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // pp0.a
        protected pp0.a f(Map<String, String> map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f = map;
            return this;
        }

        @Override // pp0.a
        public pp0.a g(Integer num) {
            this.f1294b = num;
            return this;
        }

        @Override // pp0.a
        public pp0.a h(mo0 mo0Var) {
            if (mo0Var == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f1295c = mo0Var;
            return this;
        }

        @Override // pp0.a
        public pp0.a i(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // pp0.a
        public pp0.a j(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f1293a = str;
            return this;
        }

        @Override // pp0.a
        public pp0.a k(long j) {
            this.e = Long.valueOf(j);
            return this;
        }
    }

    @Override // defpackage.pp0
    protected Map<String, String> c() {
        return this.f;
    }

    @Override // defpackage.pp0
    @Nullable
    public Integer d() {
        return this.f1291b;
    }

    @Override // defpackage.pp0
    public mo0 e() {
        return this.f1292c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pp0)) {
            return false;
        }
        pp0 pp0Var = (pp0) obj;
        return this.f1290a.equals(pp0Var.j()) && ((num = this.f1291b) != null ? num.equals(pp0Var.d()) : pp0Var.d() == null) && this.f1292c.equals(pp0Var.e()) && this.d == pp0Var.f() && this.e == pp0Var.k() && this.f.equals(pp0Var.c());
    }

    @Override // defpackage.pp0
    public long f() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (this.f1290a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f1291b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f1292c.hashCode()) * 1000003;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f.hashCode();
    }

    @Override // defpackage.pp0
    public String j() {
        return this.f1290a;
    }

    @Override // defpackage.pp0
    public long k() {
        return this.e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f1290a + ", code=" + this.f1291b + ", encodedPayload=" + this.f1292c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }

    private aj(String str, @Nullable Integer num, mo0 mo0Var, long j, long j2, Map<String, String> map) {
        this.f1290a = str;
        this.f1291b = num;
        this.f1292c = mo0Var;
        this.d = j;
        this.e = j2;
        this.f = map;
    }
}
