package freemarker.ext.beans;

import defpackage.gj4;

/* JADX INFO: loaded from: classes5.dex */
final class t extends z {
    static final t d = new t("No compatible overloaded variation was found; wrong number of arguments.", true, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f21269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f21270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f21271c;

    private t(Object obj, boolean z, Object[] objArr) {
        this.f21269a = obj;
        this.f21270b = z;
        this.f21271c = objArr;
    }

    static t a(Object[] objArr) {
        return new t("Multiple compatible overloaded variations were found with the same priority.", false, objArr);
    }

    static z b(s sVar, Object[] objArr) {
        if (sVar == s.f21264a) {
            return g(objArr);
        }
        if (sVar == s.f21265b) {
            return a(objArr);
        }
        throw new IllegalArgumentException("Unrecognized constant: " + sVar);
    }

    static t f(int i) {
        return new t(new Object[]{"No compatible overloaded variation was found; can't convert (unwrap) the ", new gj4(Integer.valueOf(i)), " argument to the desired Java type."}, false, null);
    }

    static t g(Object[] objArr) {
        return new t("No compatible overloaded variation was found; declared parameter types and argument value types mismatch.", false, objArr);
    }

    Object c() {
        return this.f21269a;
    }

    Object[] d() {
        return this.f21271c;
    }

    public boolean e() {
        return this.f21270b;
    }
}
