package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class px3 implements uu0<ox> {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final px3 f25367a = new px3();
    }

    public static px3 a() {
        return a.f25367a;
    }

    public static ox c() {
        return (ox) lz2.c(nx3.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ox get() {
        return c();
    }
}
