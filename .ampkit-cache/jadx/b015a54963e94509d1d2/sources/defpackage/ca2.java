package defpackage;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ca2 implements uu0<ba2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f2445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<q50> f2446b;

    public ca2(Provider<Context> provider, Provider<q50> provider2) {
        this.f2445a = provider;
        this.f2446b = provider2;
    }

    public static ca2 a(Provider<Context> provider, Provider<q50> provider2) {
        return new ca2(provider, provider2);
    }

    public static ba2 c(Context context, Object obj) {
        return new ba2(context, (q50) obj);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ba2 get() {
        return c(this.f2445a.get(), this.f2446b.get());
    }
}
