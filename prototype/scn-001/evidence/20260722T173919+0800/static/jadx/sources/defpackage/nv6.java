package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class nv6 extends sv6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24670c;
    private byte d;

    nv6() {
    }

    @Override // defpackage.sv6
    public final sv6 a(boolean z) {
        this.f24669b = true;
        this.d = (byte) (1 | this.d);
        return this;
    }

    @Override // defpackage.sv6
    public final sv6 b(int i) {
        this.f24670c = 1;
        this.d = (byte) (this.d | 2);
        return this;
    }

    @Override // defpackage.sv6
    public final tv6 c() {
        String str;
        if (this.d == 3 && (str = this.f24668a) != null) {
            return new pv6(str, this.f24669b, this.f24670c, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f24668a == null) {
            sb.append(" libraryName");
        }
        if ((this.d & 1) == 0) {
            sb.append(" enableFirelog");
        }
        if ((this.d & 2) == 0) {
            sb.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final sv6 d(String str) {
        this.f24668a = str;
        return this;
    }
}
