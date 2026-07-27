package g;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: g.j$r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0346j$r0 extends AbstractC0289j$d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C0342j$q0 f10460j;

    C0346j$r0(C0342j$q0 c0342j$q0, AbstractC0350j$s0 abstractC0350j$s0, e.j$J j_j) {
        super(abstractC0350j$s0, j_j);
        this.f10460j = c0342j$q0;
    }

    C0346j$r0(C0346j$r0 c0346j$r0, e.j$J j_j) {
        super(c0346j$r0, j_j);
        this.f10460j = c0346j$r0.f10460j;
    }

    @Override // g.AbstractC0297j$f
    protected final Object a() {
        Boolean boolValueOf;
        AbstractC0350j$s0 abstractC0350j$s0 = this.f10360a;
        AbstractC0334j$o0 abstractC0334j$o0 = (AbstractC0334j$o0) this.f10460j.f10453b.get();
        abstractC0350j$s0.s0(this.f10361b, abstractC0334j$o0);
        boolean z5 = abstractC0334j$o0.f10434b;
        if (z5 == this.f10460j.f10452a.f10445b && (boolValueOf = Boolean.valueOf(z5)) != null) {
            AtomicReference atomicReference = this.f10339h;
            while (!atomicReference.compareAndSet(null, boolValueOf) && atomicReference.get() == null) {
            }
        }
        return null;
    }

    @Override // g.AbstractC0297j$f
    protected final AbstractC0297j$f d(e.j$J j_j) {
        return new C0346j$r0(this, j_j);
    }

    @Override // g.AbstractC0289j$d
    protected final Object i() {
        return Boolean.valueOf(!this.f10460j.f10452a.f10445b);
    }
}
