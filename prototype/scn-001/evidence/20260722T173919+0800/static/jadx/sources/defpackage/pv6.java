package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class pv6 extends tv6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f25357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f25358c;

    /* synthetic */ pv6(String str, boolean z, int i, ov6 ov6Var) {
        this.f25356a = str;
        this.f25357b = z;
        this.f25358c = i;
    }

    @Override // defpackage.tv6
    public final int a() {
        return this.f25358c;
    }

    @Override // defpackage.tv6
    public final String b() {
        return this.f25356a;
    }

    @Override // defpackage.tv6
    public final boolean c() {
        return this.f25357b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tv6) {
            tv6 tv6Var = (tv6) obj;
            if (this.f25356a.equals(tv6Var.b()) && this.f25357b == tv6Var.c() && this.f25358c == tv6Var.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f25356a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f25357b ? 1237 : 1231)) * 1000003) ^ this.f25358c;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f25356a + ", enableFirelog=" + this.f25357b + ", firelogEventType=" + this.f25358c + "}";
    }
}
