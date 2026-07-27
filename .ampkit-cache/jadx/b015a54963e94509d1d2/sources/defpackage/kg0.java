package defpackage;

import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class kg0 implements uu0<jg0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Executor> f23349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<pj> f23350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<qg4> f23351c;
    private final Provider<zp0> d;
    private final Provider<tr3> e;

    public kg0(Provider<Executor> provider, Provider<pj> provider2, Provider<qg4> provider3, Provider<zp0> provider4, Provider<tr3> provider5) {
        this.f23349a = provider;
        this.f23350b = provider2;
        this.f23351c = provider3;
        this.d = provider4;
        this.e = provider5;
    }

    public static kg0 a(Provider<Executor> provider, Provider<pj> provider2, Provider<qg4> provider3, Provider<zp0> provider4, Provider<tr3> provider5) {
        return new kg0(provider, provider2, provider3, provider4, provider5);
    }

    public static jg0 c(Executor executor, pj pjVar, qg4 qg4Var, zp0 zp0Var, tr3 tr3Var) {
        return new jg0(executor, pjVar, qg4Var, zp0Var, tr3Var);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public jg0 get() {
        return c(this.f23349a.get(), this.f23350b.get(), this.f23351c.get(), this.d.get(), this.e.get());
    }
}
