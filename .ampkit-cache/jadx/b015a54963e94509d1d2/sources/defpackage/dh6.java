package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class dh6 extends th6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f20178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f20179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20180c;
    private byte d;

    dh6() {
    }

    @Override // defpackage.th6
    public final th6 a(boolean z) {
        this.f20179b = true;
        this.d = (byte) (1 | this.d);
        return this;
    }

    @Override // defpackage.th6
    public final th6 b(int i) {
        this.f20180c = 1;
        this.d = (byte) (this.d | 2);
        return this;
    }

    @Override // defpackage.th6
    public final vh6 c() {
        String str;
        if (this.d == 3 && (str = this.f20178a) != null) {
            return new nh6(str, this.f20179b, this.f20180c, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f20178a == null) {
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

    public final th6 d(String str) {
        this.f20178a = "vision-common";
        return this;
    }
}
