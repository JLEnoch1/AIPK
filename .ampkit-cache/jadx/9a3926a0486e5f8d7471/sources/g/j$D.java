package g;

/* JADX INFO: loaded from: classes2.dex */
final class j$D implements j$x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f10177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f10178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final f.j$T f10179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final f.j$V f10180d;

    j$D(boolean z5, int i6, Object obj, j$F0 j_f0, C0281j$b c0281j$b) {
        this.f10177a = z5;
        this.f10178b = obj;
        this.f10179c = j_f0;
        this.f10180d = c0281j$b;
    }

    @Override // g.j$x3
    public final Object g(AbstractC0350j$s0 abstractC0350j$s0, e.j$J j_j) {
        j$y3 j_y3 = (j$y3) this.f10180d.get();
        abstractC0350j$s0.s0(j_j, j_y3);
        Object obj = j_y3.get();
        return obj != null ? obj : this.f10178b;
    }

    @Override // g.j$x3
    public final int k() {
        return j$P2.f10272z | (this.f10177a ? 0 : j$P2.f10269w);
    }

    @Override // g.j$x3
    public final Object l(AbstractC0350j$s0 abstractC0350j$s0, e.j$J j_j) {
        return new j$J(this, abstractC0350j$s0, j_j).invoke();
    }
}
