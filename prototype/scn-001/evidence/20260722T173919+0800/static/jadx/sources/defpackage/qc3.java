package defpackage;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class qc3 implements uu0<qg4> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f25516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<zp0> f25517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<SchedulerConfig> f25518c;
    private final Provider<ox> d;

    public qc3(Provider<Context> provider, Provider<zp0> provider2, Provider<SchedulerConfig> provider3, Provider<ox> provider4) {
        this.f25516a = provider;
        this.f25517b = provider2;
        this.f25518c = provider3;
        this.d = provider4;
    }

    public static qc3 a(Provider<Context> provider, Provider<zp0> provider2, Provider<SchedulerConfig> provider3, Provider<ox> provider4) {
        return new qc3(provider, provider2, provider3, provider4);
    }

    public static qg4 c(Context context, zp0 zp0Var, SchedulerConfig schedulerConfig, ox oxVar) {
        return (qg4) lz2.c(pc3.a(context, zp0Var, schedulerConfig, oxVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qg4 get() {
        return c(this.f25516a.get(), this.f25517b.get(), this.f25518c.get(), this.d.get());
    }
}
