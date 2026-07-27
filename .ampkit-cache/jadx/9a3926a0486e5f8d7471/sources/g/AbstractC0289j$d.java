package g;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: g.j$d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0289j$d extends AbstractC0297j$f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final AtomicReference f10339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected volatile boolean f10340i;

    protected AbstractC0289j$d(AbstractC0289j$d abstractC0289j$d, e.j$J j_j) {
        super(abstractC0289j$d, j_j);
        this.f10339h = abstractC0289j$d.f10339h;
    }

    protected AbstractC0289j$d(AbstractC0350j$s0 abstractC0350j$s0, e.j$J j_j) {
        super(abstractC0350j$s0, j_j);
        this.f10339h = new AtomicReference(null);
    }

    @Override // g.AbstractC0297j$f
    public final Object b() {
        if (!(c() == null)) {
            return super.b();
        }
        Object obj = this.f10339h.get();
        return obj == null ? i() : obj;
    }

    @Override // g.AbstractC0297j$f, java.util.concurrent.CountedCompleter
    public final void compute() {
        Object objI;
        e.j$J j_jTrySplit;
        e.j$J j_j = this.f10361b;
        long jEstimateSize = j_j.estimateSize();
        long jF = this.f10362c;
        if (jF == 0) {
            jF = AbstractC0297j$f.f(jEstimateSize);
            this.f10362c = jF;
        }
        AtomicReference atomicReference = this.f10339h;
        boolean z5 = false;
        AbstractC0289j$d abstractC0289j$d = this;
        while (true) {
            objI = atomicReference.get();
            if (objI != null) {
                break;
            }
            boolean z6 = abstractC0289j$d.f10340i;
            if (!z6) {
                AbstractC0297j$f abstractC0297j$fC = abstractC0289j$d.c();
                while (true) {
                    AbstractC0289j$d abstractC0289j$d2 = (AbstractC0289j$d) abstractC0297j$fC;
                    if (z6 || abstractC0289j$d2 == null) {
                        break;
                    }
                    z6 = abstractC0289j$d2.f10340i;
                    abstractC0297j$fC = abstractC0289j$d2.c();
                }
            }
            if (z6) {
                objI = abstractC0289j$d.i();
                break;
            }
            if (jEstimateSize <= jF || (j_jTrySplit = j_j.trySplit()) == null) {
                break;
            }
            AbstractC0289j$d abstractC0289j$d3 = (AbstractC0289j$d) abstractC0289j$d.d(j_jTrySplit);
            abstractC0289j$d.f10363d = abstractC0289j$d3;
            AbstractC0289j$d abstractC0289j$d4 = (AbstractC0289j$d) abstractC0289j$d.d(j_j);
            abstractC0289j$d.f10364e = abstractC0289j$d4;
            abstractC0289j$d.setPendingCount(1);
            if (z5) {
                j_j = j_jTrySplit;
                abstractC0289j$d = abstractC0289j$d3;
                abstractC0289j$d3 = abstractC0289j$d4;
            } else {
                abstractC0289j$d = abstractC0289j$d4;
            }
            z5 = !z5;
            abstractC0289j$d3.fork();
            jEstimateSize = j_j.estimateSize();
        }
        objI = abstractC0289j$d.a();
        abstractC0289j$d.e(objI);
        abstractC0289j$d.tryComplete();
    }

    @Override // g.AbstractC0297j$f
    protected final void e(Object obj) {
        if (!(c() == null)) {
            super.e(obj);
        } else if (obj != null) {
            AtomicReference atomicReference = this.f10339h;
            while (!atomicReference.compareAndSet(null, obj) && atomicReference.get() == null) {
            }
        }
    }

    protected void g() {
        this.f10340i = true;
    }

    @Override // g.AbstractC0297j$f, java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public final Object getRawResult() {
        return b();
    }

    protected final void h() {
        AbstractC0289j$d abstractC0289j$d = this;
        for (AbstractC0289j$d abstractC0289j$d2 = (AbstractC0289j$d) c(); abstractC0289j$d2 != null; abstractC0289j$d2 = (AbstractC0289j$d) abstractC0289j$d2.c()) {
            if (abstractC0289j$d2.f10363d == abstractC0289j$d) {
                AbstractC0289j$d abstractC0289j$d3 = (AbstractC0289j$d) abstractC0289j$d2.f10364e;
                if (!abstractC0289j$d3.f10340i) {
                    abstractC0289j$d3.g();
                }
            }
            abstractC0289j$d = abstractC0289j$d2;
        }
    }

    protected abstract Object i();
}
