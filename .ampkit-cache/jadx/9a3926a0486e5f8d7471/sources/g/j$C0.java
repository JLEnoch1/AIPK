package g;

/* JADX INFO: loaded from: classes2.dex */
abstract class j$C0 implements j$B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final j$B0 f10170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final j$B0 f10171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10172c;

    j$C0(j$B0 j_b0, j$B0 j_b02) {
        this.f10170a = j_b0;
        this.f10171b = j_b02;
        this.f10172c = j_b0.count() + j_b02.count();
    }

    @Override // g.j$B0
    public /* bridge */ /* synthetic */ j$A0 c(int i6) {
        return (j$A0) c(i6);
    }

    @Override // g.j$B0
    public final j$B0 c(int i6) {
        if (i6 == 0) {
            return this.f10170a;
        }
        if (i6 == 1) {
            return this.f10171b;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // g.j$B0
    public final long count() {
        return this.f10172c;
    }

    @Override // g.j$B0
    public final int t() {
        return 2;
    }
}
