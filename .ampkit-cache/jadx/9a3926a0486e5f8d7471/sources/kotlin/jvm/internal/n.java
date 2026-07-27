package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes.dex */
public final class n implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f11527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11528b;

    public n(Class cls, String str) {
        l.d(cls, "jClass");
        l.d(str, "moduleName");
        this.f11527a = cls;
        this.f11528b = str;
    }

    @Override // kotlin.jvm.internal.d
    public Class b() {
        return this.f11527a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof n) && l.a(b(), ((n) obj).b());
    }

    public int hashCode() {
        return b().hashCode();
    }

    public String toString() {
        return b().toString() + " (Kotlin reflection is not available)";
    }
}
