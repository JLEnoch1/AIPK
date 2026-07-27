package g;

import java.util.concurrent.CountedCompleter;

/* JADX INFO: loaded from: classes2.dex */
final class j$M1 extends AbstractC0297j$f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AbstractC0350j$s0 f10228h;

    j$M1(j$M1 j_m1, e.j$J j_j) {
        super(j_m1, j_j);
        this.f10228h = j_m1.f10228h;
    }

    j$M1(AbstractC0350j$s0 abstractC0350j$s0, AbstractC0350j$s0 abstractC0350j$s02, e.j$J j_j) {
        super(abstractC0350j$s02, j_j);
        this.f10228h = abstractC0350j$s0;
    }

    @Override // g.AbstractC0297j$f
    protected final Object a() {
        AbstractC0350j$s0 abstractC0350j$s0 = this.f10360a;
        j$K1 j_k1Q0 = this.f10228h.q0();
        abstractC0350j$s0.s0(this.f10361b, j_k1Q0);
        return j_k1Q0;
    }

    @Override // g.AbstractC0297j$f
    protected final AbstractC0297j$f d(e.j$J j_j) {
        return new j$M1(this, j_j);
    }

    @Override // g.AbstractC0297j$f, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        AbstractC0297j$f abstractC0297j$f = this.f10363d;
        if (!(abstractC0297j$f == null)) {
            j$K1 j_k1 = (j$K1) ((j$M1) abstractC0297j$f).b();
            j_k1.v((j$K1) ((j$M1) this.f10364e).b());
            e(j_k1);
        }
        super.onCompletion(countedCompleter);
    }
}
