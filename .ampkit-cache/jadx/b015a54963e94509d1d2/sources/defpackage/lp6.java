package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class lp6 extends eq6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f23982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23983c;
    private byte d;

    lp6() {
    }

    @Override // defpackage.eq6
    public final eq6 a(boolean z) {
        this.f23982b = true;
        this.d = (byte) (1 | this.d);
        return this;
    }

    @Override // defpackage.eq6
    public final eq6 b(int i) {
        this.f23983c = 1;
        this.d = (byte) (this.d | 2);
        return this;
    }

    @Override // defpackage.eq6
    public final gq6 c() {
        String str;
        if (this.d == 3 && (str = this.f23981a) != null) {
            return new pp6(str, this.f23982b, this.f23983c, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f23981a == null) {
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

    public final eq6 d(String str) {
        this.f23981a = "common";
        return this;
    }
}
