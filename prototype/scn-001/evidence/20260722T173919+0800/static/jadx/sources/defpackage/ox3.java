package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ox3 implements uu0<ox> {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ox3 f25073a = new ox3();
    }

    public static ox3 a() {
        return a.f25073a;
    }

    public static ox b() {
        return (ox) lz2.c(nx3.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ox get() {
        return b();
    }
}
