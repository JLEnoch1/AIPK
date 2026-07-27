package g;

/* JADX INFO: renamed from: g.j$i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0311j$i1 extends AbstractC0327j$m1 implements j$Y1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final double[] f10384h;

    C0311j$i1(e.j$J j_j, AbstractC0350j$s0 abstractC0350j$s0, double[] dArr) {
        super(dArr.length, j_j, abstractC0350j$s0);
        this.f10384h = dArr;
    }

    C0311j$i1(C0311j$i1 c0311j$i1, e.j$J j_j, long j6, long j7) {
        super(c0311j$i1, j_j, j6, j7, c0311j$i1.f10384h.length);
        this.f10384h = c0311j$i1.f10384h;
    }

    @Override // g.AbstractC0327j$m1
    final AbstractC0327j$m1 b(e.j$J j_j, long j6, long j7) {
        return new C0311j$i1(this, j_j, j6, j7);
    }

    @Override // g.AbstractC0327j$m1, g.InterfaceC0284j$b2
    public final void d(double d6) {
        int i6 = this.f10419f;
        if (i6 >= this.f10420g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f10419f));
        }
        double[] dArr = this.f10384h;
        this.f10419f = i6 + 1;
        dArr[i6] = d6;
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ void s(Object obj) {
        s((Double) obj);
    }

    @Override // g.j$Y1
    public final /* synthetic */ void s(Double d6) {
        AbstractC0350j$s0.m(this, d6);
    }
}
