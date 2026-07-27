package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class pp6 extends gq6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f25305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f25306c;

    /* synthetic */ pp6(String str, boolean z, int i, np6 np6Var) {
        this.f25304a = str;
        this.f25305b = z;
        this.f25306c = i;
    }

    @Override // defpackage.gq6
    public final int a() {
        return this.f25306c;
    }

    @Override // defpackage.gq6
    public final String b() {
        return this.f25304a;
    }

    @Override // defpackage.gq6
    public final boolean c() {
        return this.f25305b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gq6) {
            gq6 gq6Var = (gq6) obj;
            if (this.f25304a.equals(gq6Var.b()) && this.f25305b == gq6Var.c() && this.f25306c == gq6Var.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f25304a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f25305b ? 1237 : 1231)) * 1000003) ^ this.f25306c;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f25304a + ", enableFirelog=" + this.f25305b + ", firelogEventType=" + this.f25306c + "}";
    }
}
