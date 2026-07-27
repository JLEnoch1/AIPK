package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class cq0 implements uu0<String> {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final cq0 f19907a = new cq0();
    }

    public static cq0 a() {
        return a.f19907a;
    }

    public static String b() {
        return (String) lz2.c(bq0.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return b();
    }
}
