package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class dq0 implements uu0<Integer> {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final dq0 f20238a = new dq0();
    }

    public static dq0 a() {
        return a.f20238a;
    }

    public static int c() {
        return bq0.b();
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer get() {
        return Integer.valueOf(c());
    }
}
