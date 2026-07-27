package g;

import f.InterfaceC0274j$v;
import java.util.concurrent.CountedCompleter;

/* JADX INFO: renamed from: g.j$k2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0320j$k2 extends AbstractC0289j$d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AbstractC0285j$c f10397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final InterfaceC0274j$v f10398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f10399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f10400m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f10401n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile boolean f10402o;

    C0320j$k2(AbstractC0285j$c abstractC0285j$c, AbstractC0285j$c abstractC0285j$c2, e.j$J j_j, InterfaceC0274j$v interfaceC0274j$v, long j6, long j7) {
        super(abstractC0285j$c2, j_j);
        this.f10397j = abstractC0285j$c;
        this.f10398k = interfaceC0274j$v;
        this.f10399l = j6;
        this.f10400m = j7;
    }

    C0320j$k2(C0320j$k2 c0320j$k2, e.j$J j_j) {
        super(c0320j$k2, j_j);
        this.f10397j = c0320j$k2.f10397j;
        this.f10398k = c0320j$k2.f10398k;
        this.f10399l = c0320j$k2.f10399l;
        this.f10400m = c0320j$k2.f10400m;
    }

    private long j(long j6) {
        if (this.f10402o) {
            return this.f10401n;
        }
        C0320j$k2 c0320j$k2 = (C0320j$k2) this.f10363d;
        C0320j$k2 c0320j$k22 = (C0320j$k2) this.f10364e;
        if (c0320j$k2 == null || c0320j$k22 == null) {
            return this.f10401n;
        }
        long j7 = c0320j$k2.j(j6);
        return j7 >= j6 ? j7 : j7 + c0320j$k22.j(j6);
    }

    @Override // g.AbstractC0297j$f
    protected final Object a() {
        if (c() == null) {
            InterfaceC0366j$w0 interfaceC0366j$w0N0 = this.f10397j.n0(j$P2.f10255i.e(this.f10397j.f10325j) ? this.f10397j.W(this.f10361b) : -1L, this.f10398k);
            InterfaceC0284j$b2 interfaceC0284j$b2H0 = this.f10397j.H0(this.f10360a.c0(), interfaceC0366j$w0N0);
            AbstractC0350j$s0 abstractC0350j$s0 = this.f10360a;
            abstractC0350j$s0.S(this.f10361b, abstractC0350j$s0.t0(interfaceC0284j$b2H0));
            return interfaceC0366j$w0N0.a();
        }
        AbstractC0350j$s0 abstractC0350j$s02 = this.f10360a;
        InterfaceC0366j$w0 interfaceC0366j$w0N02 = abstractC0350j$s02.n0(-1L, this.f10398k);
        abstractC0350j$s02.s0(this.f10361b, interfaceC0366j$w0N02);
        j$B0 j_b0A = interfaceC0366j$w0N02.a();
        this.f10401n = j_b0A.count();
        this.f10402o = true;
        this.f10361b = null;
        return j_b0A;
    }

    @Override // g.AbstractC0297j$f
    protected final AbstractC0297j$f d(e.j$J j_j) {
        return new C0320j$k2(this, j_j);
    }

    @Override // g.AbstractC0289j$d
    protected final void g() {
        this.f10340i = true;
        if (this.f10402o) {
            e(i());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // g.AbstractC0289j$d
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final j$U0 i() {
        return AbstractC0350j$s0.V(this.f10397j.z0());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    @Override // g.AbstractC0297j$f, java.util.concurrent.CountedCompleter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCompletion(CountedCompleter countedCompleter) {
        C0320j$k2 c0320j$k2;
        j$B0 j_b0Q;
        AbstractC0297j$f abstractC0297j$f = this.f10363d;
        boolean z5 = true;
        if (!(abstractC0297j$f == null)) {
            this.f10401n = ((C0320j$k2) abstractC0297j$f).f10401n + ((C0320j$k2) this.f10364e).f10401n;
            if (this.f10340i) {
                this.f10401n = 0L;
            } else {
                if (this.f10401n != 0) {
                    j_b0Q = ((C0320j$k2) this.f10363d).f10401n == 0 ? (j$B0) ((C0320j$k2) this.f10364e).b() : AbstractC0350j$s0.Q(this.f10397j.z0(), (j$B0) ((C0320j$k2) this.f10363d).b(), (j$B0) ((C0320j$k2) this.f10364e).b());
                }
                j$B0 j_b0R = j_b0Q;
                if (c() != null) {
                    j_b0R = j_b0R.r(this.f10399l, this.f10400m >= 0 ? Math.min(j_b0R.count(), this.f10399l + this.f10400m) : this.f10401n, this.f10398k);
                }
                e(j_b0R);
                this.f10402o = true;
            }
            j_b0Q = i();
            j$B0 j_b0R2 = j_b0Q;
            if (c() != null) {
            }
            e(j_b0R2);
            this.f10402o = true;
        }
        if (this.f10400m >= 0) {
            if (!(c() == null)) {
                long j6 = this.f10399l + this.f10400m;
                long j7 = this.f10402o ? this.f10401n : j(j6);
                if (j7 < j6) {
                    C0320j$k2 c0320j$k22 = (C0320j$k2) c();
                    Object obj = this;
                    while (true) {
                        if (c0320j$k22 != null) {
                            if (obj == c0320j$k22.f10364e && (c0320j$k2 = (C0320j$k2) c0320j$k22.f10363d) != null) {
                                j7 += c0320j$k2.j(j6);
                                if (j7 >= j6) {
                                    break;
                                }
                            }
                            obj = c0320j$k22;
                            c0320j$k22 = (C0320j$k2) c0320j$k22.c();
                        } else if (j7 < j6) {
                            z5 = false;
                        }
                    }
                }
                if (z5) {
                    h();
                }
            }
        }
        super.onCompletion(countedCompleter);
    }
}
