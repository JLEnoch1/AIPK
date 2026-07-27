package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class nh6 extends vh6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f24573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f24574c;

    /* synthetic */ nh6(String str, boolean z, int i, fh6 fh6Var) {
        this.f24572a = str;
        this.f24573b = z;
        this.f24574c = i;
    }

    @Override // defpackage.vh6
    public final int a() {
        return this.f24574c;
    }

    @Override // defpackage.vh6
    public final String b() {
        return this.f24572a;
    }

    @Override // defpackage.vh6
    public final boolean c() {
        return this.f24573b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vh6) {
            vh6 vh6Var = (vh6) obj;
            if (this.f24572a.equals(vh6Var.b()) && this.f24573b == vh6Var.c() && this.f24574c == vh6Var.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f24572a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f24573b ? 1237 : 1231)) * 1000003) ^ this.f24574c;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f24572a + ", enableFirelog=" + this.f24573b + ", firelogEventType=" + this.f24574c + "}";
    }
}
