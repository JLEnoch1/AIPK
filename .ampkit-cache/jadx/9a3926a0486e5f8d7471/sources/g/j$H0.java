package g;

import f.InterfaceC0255j$c;
import java.util.concurrent.CountedCompleter;

/* JADX INFO: loaded from: classes2.dex */
class j$H0 extends AbstractC0297j$f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final AbstractC0350j$s0 f10199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final f.j$G f10200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final InterfaceC0255j$c f10201j;

    j$H0(j$H0 j_h0, e.j$J j_j) {
        super(j_h0, j_j);
        this.f10199h = j_h0.f10199h;
        this.f10200i = j_h0.f10200i;
        this.f10201j = j_h0.f10201j;
    }

    j$H0(AbstractC0350j$s0 abstractC0350j$s0, e.j$J j_j, f.j$G j_g, j$F0 j_f0) {
        super(abstractC0350j$s0, j_j);
        this.f10199h = abstractC0350j$s0;
        this.f10200i = j_g;
        this.f10201j = j_f0;
    }

    @Override // g.AbstractC0297j$f
    protected final Object a() {
        InterfaceC0366j$w0 interfaceC0366j$w0 = (InterfaceC0366j$w0) this.f10200i.t(this.f10199h.W(this.f10361b));
        this.f10199h.s0(this.f10361b, interfaceC0366j$w0);
        return interfaceC0366j$w0.a();
    }

    @Override // g.AbstractC0297j$f
    protected final AbstractC0297j$f d(e.j$J j_j) {
        return new j$H0(this, j_j);
    }

    @Override // g.AbstractC0297j$f, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        AbstractC0297j$f abstractC0297j$f = this.f10363d;
        if (!(abstractC0297j$f == null)) {
            e((j$B0) this.f10201j.p((j$B0) ((j$H0) abstractC0297j$f).b(), (j$B0) ((j$H0) this.f10364e).b()));
        }
        super.onCompletion(countedCompleter);
    }
}
