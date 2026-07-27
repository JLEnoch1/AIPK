package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class kj implements ij {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23381c;
    public final int d;

    private kj(int i, int i2, int i3, int i4) {
        this.f23379a = i;
        this.f23380b = i2;
        this.f23381c = i3;
        this.d = i4;
    }

    public static kj b(cq2 cq2Var) {
        int iS = cq2Var.s();
        cq2Var.T(8);
        int iS2 = cq2Var.s();
        int iS3 = cq2Var.s();
        cq2Var.T(4);
        int iS4 = cq2Var.s();
        cq2Var.T(12);
        return new kj(iS, iS2, iS3, iS4);
    }

    public boolean a() {
        return (this.f23380b & 16) == 16;
    }

    @Override // defpackage.ij
    public int getType() {
        return 1751742049;
    }
}
