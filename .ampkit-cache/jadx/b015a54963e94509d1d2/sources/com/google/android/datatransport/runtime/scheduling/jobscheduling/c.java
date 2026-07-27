package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class c extends SchedulerConfig.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<SchedulerConfig.Flag> f9258c;

    static final class b extends SchedulerConfig.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f9259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f9260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<SchedulerConfig.Flag> f9261c;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b.a
        public SchedulerConfig.b a() {
            String str = "";
            if (this.f9259a == null) {
                str = " delta";
            }
            if (this.f9260b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f9261c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new c(this.f9259a.longValue(), this.f9260b.longValue(), this.f9261c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b.a
        public SchedulerConfig.b.a b(long j) {
            this.f9259a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b.a
        public SchedulerConfig.b.a c(Set<SchedulerConfig.Flag> set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f9261c = set;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b.a
        public SchedulerConfig.b.a d(long j) {
            this.f9260b = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b
    long b() {
        return this.f9256a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b
    Set<SchedulerConfig.Flag> c() {
        return this.f9258c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.b
    long d() {
        return this.f9257b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig.b)) {
            return false;
        }
        SchedulerConfig.b bVar = (SchedulerConfig.b) obj;
        return this.f9256a == bVar.b() && this.f9257b == bVar.d() && this.f9258c.equals(bVar.c());
    }

    public int hashCode() {
        long j = this.f9256a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.f9257b;
        return this.f9258c.hashCode() ^ ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f9256a + ", maxAllowedDelay=" + this.f9257b + ", flags=" + this.f9258c + "}";
    }

    private c(long j, long j2, Set<SchedulerConfig.Flag> set) {
        this.f9256a = j;
        this.f9257b = j2;
        this.f9258c = set;
    }
}
