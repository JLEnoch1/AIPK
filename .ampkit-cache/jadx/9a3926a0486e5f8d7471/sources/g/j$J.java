package g;

import java.util.concurrent.CountedCompleter;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class j$J extends AbstractC0289j$d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final j$D f10215j;

    j$J(j$D j_d, AbstractC0350j$s0 abstractC0350j$s0, e.j$J j_j) {
        super(abstractC0350j$s0, j_j);
        this.f10215j = j_d;
    }

    j$J(j$J j_j, e.j$J j_j2) {
        super(j_j, j_j2);
        this.f10215j = j_j.f10215j;
    }

    @Override // g.AbstractC0297j$f
    protected final Object a() {
        boolean z5;
        AbstractC0350j$s0 abstractC0350j$s0 = this.f10360a;
        j$y3 j_y3 = (j$y3) this.f10215j.f10180d.get();
        abstractC0350j$s0.s0(this.f10361b, j_y3);
        Object obj = j_y3.get();
        if (!this.f10215j.f10177a) {
            if (obj != null) {
                AtomicReference atomicReference = this.f10339h;
                while (!atomicReference.compareAndSet(null, obj) && atomicReference.get() == null) {
                }
            }
            return null;
        }
        if (obj == null) {
            return null;
        }
        AbstractC0297j$f abstractC0297j$f = this;
        while (true) {
            if (abstractC0297j$f != null) {
                AbstractC0297j$f abstractC0297j$fC = abstractC0297j$f.c();
                if (abstractC0297j$fC != null && abstractC0297j$fC.f10363d != abstractC0297j$f) {
                    z5 = false;
                    break;
                }
                abstractC0297j$f = abstractC0297j$fC;
            } else {
                z5 = true;
                break;
            }
        }
        if (z5) {
            AtomicReference atomicReference2 = this.f10339h;
            while (!atomicReference2.compareAndSet(null, obj) && atomicReference2.get() == null) {
            }
        } else {
            h();
        }
        return obj;
    }

    @Override // g.AbstractC0297j$f
    protected final AbstractC0297j$f d(e.j$J j_j) {
        return new j$J(this, j_j);
    }

    @Override // g.AbstractC0289j$d
    protected final Object i() {
        return this.f10215j.f10178b;
    }

    @Override // g.AbstractC0297j$f, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        boolean z5;
        if (this.f10215j.f10177a) {
            j$J j_j = (j$J) this.f10363d;
            j$J j_j2 = null;
            while (true) {
                if (j_j == j_j2) {
                    break;
                }
                Object objB = j_j.b();
                if (objB == null || !this.f10215j.f10179c.l(objB)) {
                    j_j2 = j_j;
                    j_j = (j$J) this.f10364e;
                } else {
                    e(objB);
                    AbstractC0297j$f abstractC0297j$f = this;
                    while (true) {
                        if (abstractC0297j$f != null) {
                            AbstractC0297j$f abstractC0297j$fC = abstractC0297j$f.c();
                            if (abstractC0297j$fC != null && abstractC0297j$fC.f10363d != abstractC0297j$f) {
                                z5 = false;
                                break;
                            }
                            abstractC0297j$f = abstractC0297j$fC;
                        } else {
                            z5 = true;
                            break;
                        }
                    }
                    if (z5) {
                        AtomicReference atomicReference = this.f10339h;
                        while (!atomicReference.compareAndSet(null, objB) && atomicReference.get() == null) {
                        }
                    } else {
                        h();
                    }
                }
            }
        }
        super.onCompletion(countedCompleter);
    }
}
