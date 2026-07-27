package defpackage;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class r50 implements uu0<q50> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f25807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<ox> f25808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<ox> f25809c;

    public r50(Provider<Context> provider, Provider<ox> provider2, Provider<ox> provider3) {
        this.f25807a = provider;
        this.f25808b = provider2;
        this.f25809c = provider3;
    }

    public static r50 a(Provider<Context> provider, Provider<ox> provider2, Provider<ox> provider3) {
        return new r50(provider, provider2, provider3);
    }

    public static q50 c(Context context, ox oxVar, ox oxVar2) {
        return new q50(context, oxVar, oxVar2);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q50 get() {
        return c(this.f25807a.get(), this.f25808b.get(), this.f25809c.get());
    }
}
