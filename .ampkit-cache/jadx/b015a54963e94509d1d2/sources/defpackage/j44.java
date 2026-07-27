package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class j44 implements uu0<i44> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f22936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<pj> f22937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<zp0> f22938c;
    private final Provider<qg4> d;
    private final Provider<Executor> e;
    private final Provider<tr3> f;
    private final Provider<ox> g;

    public j44(Provider<Context> provider, Provider<pj> provider2, Provider<zp0> provider3, Provider<qg4> provider4, Provider<Executor> provider5, Provider<tr3> provider6, Provider<ox> provider7) {
        this.f22936a = provider;
        this.f22937b = provider2;
        this.f22938c = provider3;
        this.d = provider4;
        this.e = provider5;
        this.f = provider6;
        this.g = provider7;
    }

    public static j44 a(Provider<Context> provider, Provider<pj> provider2, Provider<zp0> provider3, Provider<qg4> provider4, Provider<Executor> provider5, Provider<tr3> provider6, Provider<ox> provider7) {
        return new j44(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static i44 c(Context context, pj pjVar, zp0 zp0Var, qg4 qg4Var, Executor executor, tr3 tr3Var, ox oxVar) {
        return new i44(context, pjVar, zp0Var, qg4Var, executor, tr3Var, oxVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i44 get() {
        return c(this.f22936a.get(), this.f22937b.get(), this.f22938c.get(), this.d.get(), this.e.get(), this.f.get(), this.g.get());
    }
}
