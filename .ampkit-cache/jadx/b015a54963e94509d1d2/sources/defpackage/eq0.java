package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class eq0 implements uu0<aq0> {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final eq0 f20560a = new eq0();
    }

    public static eq0 a() {
        return a.f20560a;
    }

    public static aq0 c() {
        return (aq0) lz2.c(bq0.c(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public aq0 get() {
        return c();
    }
}
