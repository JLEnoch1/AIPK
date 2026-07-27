package g;

/* JADX INFO: renamed from: g.j$l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0323j$l1 extends AbstractC0327j$m1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object[] f10408h;

    C0323j$l1(e.j$J j_j, AbstractC0350j$s0 abstractC0350j$s0, Object[] objArr) {
        super(objArr.length, j_j, abstractC0350j$s0);
        this.f10408h = objArr;
    }

    C0323j$l1(C0323j$l1 c0323j$l1, e.j$J j_j, long j6, long j7) {
        super(c0323j$l1, j_j, j6, j7, c0323j$l1.f10408h.length);
        this.f10408h = c0323j$l1.f10408h;
    }

    @Override // g.AbstractC0327j$m1
    final AbstractC0327j$m1 b(e.j$J j_j, long j6, long j7) {
        return new C0323j$l1(this, j_j, j6, j7);
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final void s(Object obj) {
        int i6 = this.f10419f;
        if (i6 >= this.f10420g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f10419f));
        }
        Object[] objArr = this.f10408h;
        this.f10419f = i6 + 1;
        objArr[i6] = obj;
    }
}
