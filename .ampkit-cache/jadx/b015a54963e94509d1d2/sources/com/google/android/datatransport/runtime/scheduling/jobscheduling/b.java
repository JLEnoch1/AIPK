package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import defpackage.ox;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class b extends SchedulerConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ox f9254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Priority, SchedulerConfig.b> f9255b;

    b(ox oxVar, Map<Priority, SchedulerConfig.b> map) {
        if (oxVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f9254a = oxVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f9255b = map;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    ox e() {
        return this.f9254a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig)) {
            return false;
        }
        SchedulerConfig schedulerConfig = (SchedulerConfig) obj;
        return this.f9254a.equals(schedulerConfig.e()) && this.f9255b.equals(schedulerConfig.h());
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    Map<Priority, SchedulerConfig.b> h() {
        return this.f9255b;
    }

    public int hashCode() {
        return ((this.f9254a.hashCode() ^ 1000003) * 1000003) ^ this.f9255b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f9254a + ", values=" + this.f9255b + "}";
    }
}
