package defpackage;

import defpackage.aq0;

/* JADX INFO: loaded from: classes3.dex */
final class bj extends aq0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2129c;
    private final int d;
    private final long e;
    private final int f;

    static final class b extends aq0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f2130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f2131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f2132c;
        private Long d;
        private Integer e;

        b() {
        }

        @Override // aq0.a
        aq0 a() {
            String str = "";
            if (this.f2130a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f2131b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f2132c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new bj(this.f2130a.longValue(), this.f2131b.intValue(), this.f2132c.intValue(), this.d.longValue(), this.e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // aq0.a
        aq0.a b(int i) {
            this.f2132c = Integer.valueOf(i);
            return this;
        }

        @Override // aq0.a
        aq0.a c(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // aq0.a
        aq0.a d(int i) {
            this.f2131b = Integer.valueOf(i);
            return this;
        }

        @Override // aq0.a
        aq0.a e(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // aq0.a
        aq0.a f(long j) {
            this.f2130a = Long.valueOf(j);
            return this;
        }
    }

    @Override // defpackage.aq0
    int b() {
        return this.d;
    }

    @Override // defpackage.aq0
    long c() {
        return this.e;
    }

    @Override // defpackage.aq0
    int d() {
        return this.f2129c;
    }

    @Override // defpackage.aq0
    int e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aq0)) {
            return false;
        }
        aq0 aq0Var = (aq0) obj;
        return this.f2128b == aq0Var.f() && this.f2129c == aq0Var.d() && this.d == aq0Var.b() && this.e == aq0Var.c() && this.f == aq0Var.e();
    }

    @Override // defpackage.aq0
    long f() {
        return this.f2128b;
    }

    public int hashCode() {
        long j = this.f2128b;
        int i = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f2129c) * 1000003) ^ this.d) * 1000003;
        long j2 = this.e;
        return this.f ^ ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f2128b + ", loadBatchSize=" + this.f2129c + ", criticalSectionEnterTimeoutMs=" + this.d + ", eventCleanUpAge=" + this.e + ", maxBlobByteSizePerRow=" + this.f + "}";
    }

    private bj(long j, int i, int i2, long j2, int i3) {
        this.f2128b = j;
        this.f2129c = i;
        this.d = i2;
        this.e = j2;
        this.f = i3;
    }
}
