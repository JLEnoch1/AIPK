package defpackage;

import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class eb3 implements uu0<db3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<ox> f20441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<ox> f20442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<aq0> f20443c;
    private final Provider<vc3> d;

    public eb3(Provider<ox> provider, Provider<ox> provider2, Provider<aq0> provider3, Provider<vc3> provider4) {
        this.f20441a = provider;
        this.f20442b = provider2;
        this.f20443c = provider3;
        this.d = provider4;
    }

    public static eb3 a(Provider<ox> provider, Provider<ox> provider2, Provider<aq0> provider3, Provider<vc3> provider4) {
        return new eb3(provider, provider2, provider3, provider4);
    }

    public static db3 c(ox oxVar, ox oxVar2, Object obj, Object obj2) {
        return new db3(oxVar, oxVar2, (aq0) obj, (vc3) obj2);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public db3 get() {
        return c(this.f20441a.get(), this.f20442b.get(), this.f20443c.get(), this.d.get());
    }
}
