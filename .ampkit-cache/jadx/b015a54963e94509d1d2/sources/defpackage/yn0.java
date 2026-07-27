package defpackage;

/* JADX INFO: loaded from: classes5.dex */
final class yn0 implements qk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f28462a;

    public yn0(boolean z) {
        this.f28462a = z;
    }

    @Override // defpackage.qk1
    public of2 e() {
        return null;
    }

    @Override // defpackage.qk1
    public boolean isActive() {
        return this.f28462a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(isActive() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
