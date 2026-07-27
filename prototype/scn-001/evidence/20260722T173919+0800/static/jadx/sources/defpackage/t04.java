package defpackage;

import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class t04 implements uu0<r04> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<ox> f26363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<ox> f26364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<kc3> f26365c;
    private final Provider<i44> d;
    private final Provider<ng4> e;

    public t04(Provider<ox> provider, Provider<ox> provider2, Provider<kc3> provider3, Provider<i44> provider4, Provider<ng4> provider5) {
        this.f26363a = provider;
        this.f26364b = provider2;
        this.f26365c = provider3;
        this.d = provider4;
        this.e = provider5;
    }

    public static t04 a(Provider<ox> provider, Provider<ox> provider2, Provider<kc3> provider3, Provider<i44> provider4, Provider<ng4> provider5) {
        return new t04(provider, provider2, provider3, provider4, provider5);
    }

    public static r04 c(ox oxVar, ox oxVar2, kc3 kc3Var, i44 i44Var, ng4 ng4Var) {
        return new r04(oxVar, oxVar2, kc3Var, i44Var, ng4Var);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r04 get() {
        return c(this.f26363a.get(), this.f26364b.get(), this.f26365c.get(), this.d.get(), this.e.get());
    }
}
