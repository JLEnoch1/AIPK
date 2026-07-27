package defpackage;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class wc3 implements uu0<vc3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f27375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<String> f27376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<Integer> f27377c;

    public wc3(Provider<Context> provider, Provider<String> provider2, Provider<Integer> provider3) {
        this.f27375a = provider;
        this.f27376b = provider2;
        this.f27377c = provider3;
    }

    public static wc3 a(Provider<Context> provider, Provider<String> provider2, Provider<Integer> provider3) {
        return new wc3(provider, provider2, provider3);
    }

    public static vc3 c(Context context, String str, int i) {
        return new vc3(context, str, i);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public vc3 get() {
        return c(this.f27375a.get(), this.f27376b.get(), this.f27377c.get().intValue());
    }
}
