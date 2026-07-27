package defpackage;

import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class og4 implements uu0<ng4> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Executor> f24823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<zp0> f24824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<qg4> f24825c;
    private final Provider<tr3> d;

    public og4(Provider<Executor> provider, Provider<zp0> provider2, Provider<qg4> provider3, Provider<tr3> provider4) {
        this.f24823a = provider;
        this.f24824b = provider2;
        this.f24825c = provider3;
        this.d = provider4;
    }

    public static og4 a(Provider<Executor> provider, Provider<zp0> provider2, Provider<qg4> provider3, Provider<tr3> provider4) {
        return new og4(provider, provider2, provider3, provider4);
    }

    public static ng4 c(Executor executor, zp0 zp0Var, qg4 qg4Var, tr3 tr3Var) {
        return new ng4(executor, zp0Var, qg4Var, tr3Var);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ng4 get() {
        return c(this.f24823a.get(), this.f24824b.get(), this.f24825c.get(), this.d.get());
    }
}
