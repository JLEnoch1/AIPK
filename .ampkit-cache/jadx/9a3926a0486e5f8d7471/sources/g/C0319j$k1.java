package g;

/* JADX INFO: renamed from: g.j$k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0319j$k1 extends AbstractC0327j$m1 implements InterfaceC0279j$a2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long[] f10396h;

    C0319j$k1(e.j$J j_j, AbstractC0350j$s0 abstractC0350j$s0, long[] jArr) {
        super(jArr.length, j_j, abstractC0350j$s0);
        this.f10396h = jArr;
    }

    C0319j$k1(C0319j$k1 c0319j$k1, e.j$J j_j, long j6, long j7) {
        super(c0319j$k1, j_j, j6, j7, c0319j$k1.f10396h.length);
        this.f10396h = c0319j$k1.f10396h;
    }

    @Override // g.AbstractC0327j$m1
    final AbstractC0327j$m1 b(e.j$J j_j, long j6, long j7) {
        return new C0319j$k1(this, j_j, j6, j7);
    }

    @Override // g.AbstractC0327j$m1, g.InterfaceC0284j$b2
    public final void f(long j6) {
        int i6 = this.f10419f;
        if (i6 >= this.f10420g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f10419f));
        }
        long[] jArr = this.f10396h;
        this.f10419f = i6 + 1;
        jArr[i6] = j6;
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ void s(Object obj) {
        q((Long) obj);
    }

    @Override // g.InterfaceC0279j$a2
    public final /* synthetic */ void q(Long l6) {
        AbstractC0350j$s0.q(this, l6);
    }
}
