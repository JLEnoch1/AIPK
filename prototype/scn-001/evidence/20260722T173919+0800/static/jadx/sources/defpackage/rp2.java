package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class rp2 implements cx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f25974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25975b;

    public rp2(Class<?> cls, String str) {
        pn1.f(cls, "jClass");
        pn1.f(str, "moduleName");
        this.f25974a = cls;
        this.f25975b = str;
    }

    @Override // defpackage.cx
    public Class<?> a() {
        return this.f25974a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof rp2) && pn1.a(a(), ((rp2) obj).a());
    }

    public int hashCode() {
        return a().hashCode();
    }

    public String toString() {
        return a().toString() + " (Kotlin reflection is not available)";
    }
}
