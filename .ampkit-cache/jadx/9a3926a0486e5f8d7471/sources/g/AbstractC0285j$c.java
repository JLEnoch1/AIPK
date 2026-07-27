package g;

import f.InterfaceC0274j$v;

/* JADX INFO: renamed from: g.j$c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0285j$c extends AbstractC0350j$s0 implements InterfaceC0305j$h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AbstractC0285j$c f10323h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AbstractC0285j$c f10324i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final int f10325j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AbstractC0285j$c f10326k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f10327l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f10328m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private e.j$J f10329n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f10330o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f10331p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Runnable f10332q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f10333r;

    AbstractC0285j$c(e.j$J j_j, int i6, boolean z5) {
        this.f10324i = null;
        this.f10329n = j_j;
        this.f10323h = this;
        int i7 = j$P2.f10258l & i6;
        this.f10325j = i7;
        this.f10328m = (~(i7 << 1)) & j$P2.f10263q;
        this.f10327l = 0;
        this.f10333r = z5;
    }

    AbstractC0285j$c(AbstractC0285j$c abstractC0285j$c, int i6) {
        if (abstractC0285j$c.f10330o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        abstractC0285j$c.f10330o = true;
        abstractC0285j$c.f10326k = this;
        this.f10324i = abstractC0285j$c;
        this.f10325j = j$P2.f10259m & i6;
        this.f10328m = j$P2.a(i6, abstractC0285j$c.f10328m);
        AbstractC0285j$c abstractC0285j$c2 = abstractC0285j$c.f10323h;
        this.f10323h = abstractC0285j$c2;
        if (G0()) {
            abstractC0285j$c2.f10331p = true;
        }
        this.f10327l = abstractC0285j$c.f10327l + 1;
    }

    private e.j$J K0(int i6) {
        int i7;
        int i8;
        AbstractC0285j$c abstractC0285j$c = this.f10323h;
        e.j$J j_jF0 = abstractC0285j$c.f10329n;
        if (j_jF0 == null) {
            throw new IllegalStateException("source already consumed or closed");
        }
        abstractC0285j$c.f10329n = null;
        if (abstractC0285j$c.f10333r && abstractC0285j$c.f10331p) {
            AbstractC0285j$c abstractC0285j$c2 = abstractC0285j$c.f10326k;
            int i9 = 1;
            while (abstractC0285j$c != this) {
                int i10 = abstractC0285j$c2.f10325j;
                if (abstractC0285j$c2.G0()) {
                    if (j$P2.f10256j.d(i10)) {
                        i10 &= ~j$P2.f10272z;
                    }
                    j_jF0 = abstractC0285j$c2.F0(abstractC0285j$c, j_jF0);
                    if (j_jF0.hasCharacteristics(64)) {
                        i7 = (~j$P2.f10271y) & i10;
                        i8 = j$P2.f10270x;
                    } else {
                        i7 = (~j$P2.f10270x) & i10;
                        i8 = j$P2.f10271y;
                    }
                    i10 = i8 | i7;
                    i9 = 0;
                }
                abstractC0285j$c2.f10327l = i9;
                abstractC0285j$c2.f10328m = j$P2.a(i10, abstractC0285j$c.f10328m);
                i9++;
                AbstractC0285j$c abstractC0285j$c3 = abstractC0285j$c2;
                abstractC0285j$c2 = abstractC0285j$c2.f10326k;
                abstractC0285j$c = abstractC0285j$c3;
            }
        }
        if (i6 != 0) {
            this.f10328m = j$P2.a(i6, this.f10328m);
        }
        return j_jF0;
    }

    final int A0() {
        AbstractC0285j$c abstractC0285j$c = this;
        while (abstractC0285j$c.f10327l > 0) {
            abstractC0285j$c = abstractC0285j$c.f10324i;
        }
        return abstractC0285j$c.z0();
    }

    final boolean B0() {
        return j$P2.f10254h.d(this.f10328m);
    }

    final /* synthetic */ e.j$J C0() {
        return K0(0);
    }

    public final InterfaceC0305j$h D0(final Runnable runnable) {
        AbstractC0285j$c abstractC0285j$c = this.f10323h;
        final Runnable runnable2 = abstractC0285j$c.f10332q;
        if (runnable2 != null) {
            runnable = new Runnable() { // from class: g.j$w3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        runnable2.run();
                        runnable.run();
                    } catch (Throwable th) {
                        try {
                            runnable.run();
                        } catch (Throwable th2) {
                            try {
                                th.addSuppressed(th2);
                            } catch (Throwable unused) {
                            }
                        }
                        throw th;
                    }
                }
            };
        }
        abstractC0285j$c.f10332q = runnable;
        return this;
    }

    j$B0 E0(e.j$J j_j, InterfaceC0274j$v interfaceC0274j$v, AbstractC0285j$c abstractC0285j$c) {
        throw new UnsupportedOperationException("Parallel evaluation is not supported");
    }

    e.j$J F0(AbstractC0285j$c abstractC0285j$c, e.j$J j_j) {
        return E0(j_j, new C0281j$b(0), abstractC0285j$c).spliterator();
    }

    abstract boolean G0();

    abstract InterfaceC0284j$b2 H0(int i6, InterfaceC0284j$b2 interfaceC0284j$b2);

    public final InterfaceC0305j$h I0() {
        this.f10323h.f10333r = true;
        return this;
    }

    public final InterfaceC0305j$h J0() {
        this.f10323h.f10333r = false;
        return this;
    }

    final e.j$J L0() {
        AbstractC0285j$c abstractC0285j$c = this.f10323h;
        if (this != abstractC0285j$c) {
            throw new IllegalStateException();
        }
        if (this.f10330o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f10330o = true;
        e.j$J j_j = abstractC0285j$c.f10329n;
        if (j_j == null) {
            throw new IllegalStateException("source already consumed or closed");
        }
        abstractC0285j$c.f10329n = null;
        return j_j;
    }

    abstract e.j$J M0(AbstractC0350j$s0 abstractC0350j$s0, C0276j$a c0276j$a, boolean z5);

    final e.j$J N0(e.j$J j_j) {
        return this.f10327l == 0 ? j_j : M0(this, new C0276j$a(0, j_j), this.f10323h.f10333r);
    }

    @Override // g.AbstractC0350j$s0
    final void R(e.j$J j_j, InterfaceC0284j$b2 interfaceC0284j$b2) {
        interfaceC0284j$b2.getClass();
        if (j$P2.f10256j.d(this.f10328m)) {
            S(j_j, interfaceC0284j$b2);
            return;
        }
        interfaceC0284j$b2.i(j_j.getExactSizeIfKnown());
        j_j.b(interfaceC0284j$b2);
        interfaceC0284j$b2.h();
    }

    @Override // g.AbstractC0350j$s0
    final void S(e.j$J j_j, InterfaceC0284j$b2 interfaceC0284j$b2) {
        AbstractC0285j$c abstractC0285j$c = this;
        while (abstractC0285j$c.f10327l > 0) {
            abstractC0285j$c = abstractC0285j$c.f10324i;
        }
        interfaceC0284j$b2.i(j_j.getExactSizeIfKnown());
        abstractC0285j$c.y0(j_j, interfaceC0284j$b2);
        interfaceC0284j$b2.h();
    }

    @Override // g.AbstractC0350j$s0
    final long W(e.j$J j_j) {
        if (j$P2.f10255i.d(this.f10328m)) {
            return j_j.getExactSizeIfKnown();
        }
        return -1L;
    }

    @Override // g.AbstractC0350j$s0
    final int c0() {
        return this.f10328m;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f10330o = true;
        this.f10329n = null;
        AbstractC0285j$c abstractC0285j$c = this.f10323h;
        Runnable runnable = abstractC0285j$c.f10332q;
        if (runnable != null) {
            abstractC0285j$c.f10332q = null;
            runnable.run();
        }
    }

    public final boolean isParallel() {
        return this.f10323h.f10333r;
    }

    @Override // g.AbstractC0350j$s0
    final InterfaceC0284j$b2 s0(e.j$J j_j, InterfaceC0284j$b2 interfaceC0284j$b2) {
        interfaceC0284j$b2.getClass();
        R(j_j, t0(interfaceC0284j$b2));
        return interfaceC0284j$b2;
    }

    public e.j$J spliterator() {
        if (this.f10330o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        int i6 = 1;
        this.f10330o = true;
        AbstractC0285j$c abstractC0285j$c = this.f10323h;
        if (this != abstractC0285j$c) {
            return M0(this, new C0276j$a(i6, this), abstractC0285j$c.f10333r);
        }
        e.j$J j_j = abstractC0285j$c.f10329n;
        if (j_j == null) {
            throw new IllegalStateException("source already consumed or closed");
        }
        abstractC0285j$c.f10329n = null;
        return j_j;
    }

    @Override // g.AbstractC0350j$s0
    final InterfaceC0284j$b2 t0(InterfaceC0284j$b2 interfaceC0284j$b2) {
        interfaceC0284j$b2.getClass();
        for (AbstractC0285j$c abstractC0285j$c = this; abstractC0285j$c.f10327l > 0; abstractC0285j$c = abstractC0285j$c.f10324i) {
            interfaceC0284j$b2 = abstractC0285j$c.H0(abstractC0285j$c.f10324i.f10328m, interfaceC0284j$b2);
        }
        return interfaceC0284j$b2;
    }

    final j$B0 u0(e.j$J j_j, boolean z5, InterfaceC0274j$v interfaceC0274j$v) {
        if (this.f10323h.f10333r) {
            return x0(this, j_j, z5, interfaceC0274j$v);
        }
        InterfaceC0366j$w0 interfaceC0366j$w0N0 = n0(W(j_j), interfaceC0274j$v);
        s0(j_j, interfaceC0366j$w0N0);
        return interfaceC0366j$w0N0.a();
    }

    final Object v0(j$x3 j_x3) {
        if (this.f10330o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f10330o = true;
        return this.f10323h.f10333r ? j_x3.l(this, K0(j_x3.k())) : j_x3.g(this, K0(j_x3.k()));
    }

    final j$B0 w0(InterfaceC0274j$v interfaceC0274j$v) {
        if (this.f10330o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f10330o = true;
        if (!this.f10323h.f10333r || this.f10324i == null || !G0()) {
            return u0(K0(0), true, interfaceC0274j$v);
        }
        this.f10327l = 0;
        AbstractC0285j$c abstractC0285j$c = this.f10324i;
        return E0(abstractC0285j$c.K0(0), interfaceC0274j$v, abstractC0285j$c);
    }

    abstract j$B0 x0(AbstractC0350j$s0 abstractC0350j$s0, e.j$J j_j, boolean z5, InterfaceC0274j$v interfaceC0274j$v);

    abstract void y0(e.j$J j_j, InterfaceC0284j$b2 interfaceC0284j$b2);

    abstract int z0();
}
