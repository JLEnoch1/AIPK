package defpackage;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class oc3 implements uu0<SchedulerConfig> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<ox> f24800a;

    public oc3(Provider<ox> provider) {
        this.f24800a = provider;
    }

    public static SchedulerConfig a(ox oxVar) {
        return (SchedulerConfig) lz2.c(nc3.a(oxVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static oc3 b(Provider<ox> provider) {
        return new oc3(provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SchedulerConfig get() {
        return a(this.f24800a.get());
    }
}
