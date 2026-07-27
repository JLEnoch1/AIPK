package g;

import f.InterfaceC0274j$v;

/* JADX INFO: loaded from: classes2.dex */
abstract class j$L0 extends j$C0 implements j$A0 {
    j$L0(j$A0 j_a0, j$A0 j_a02) {
        super(j_a0, j_a02);
    }

    @Override // g.j$A0
    public final Object k() {
        long jCount = count();
        if (jCount >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object objG = g((int) jCount);
        u(0, objG);
        return objG;
    }

    @Override // g.j$A0
    public final void l(Object obj) {
        ((j$A0) this.f10170a).l(obj);
        ((j$A0) this.f10171b).l(obj);
    }

    @Override // g.j$B0
    public final /* synthetic */ Object[] n(InterfaceC0274j$v interfaceC0274j$v) {
        return AbstractC0350j$s0.u(this, interfaceC0274j$v);
    }

    public final String toString() {
        return count() < 32 ? String.format("%s[%s.%s]", getClass().getName(), this.f10170a, this.f10171b) : String.format("%s[size=%d]", getClass().getName(), Long.valueOf(count()));
    }

    @Override // g.j$A0
    public final void u(int i6, Object obj) {
        j$B0 j_b0 = this.f10170a;
        ((j$A0) j_b0).u(i6, obj);
        ((j$A0) this.f10171b).u(i6 + ((int) ((j$A0) j_b0).count()), obj);
    }
}
