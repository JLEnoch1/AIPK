package defpackage;

import defpackage.b20;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b20<N extends b20<N>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f1990a = AtomicReferenceFieldUpdater.newUpdater(b20.class, Object.class, "_next");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f1991b = AtomicReferenceFieldUpdater.newUpdater(b20.class, Object.class, "_prev");
    private volatile /* synthetic */ Object _next = null;
    private volatile /* synthetic */ Object _prev;

    public b20(N n) {
        this._prev = n;
    }

    private final N c() {
        N n = (N) f();
        while (n != null && n.g()) {
            n = (N) n._prev;
        }
        return n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object e() {
        return this._next;
    }

    private final N h() {
        N n = (N) d();
        pn1.c(n);
        while (n.g()) {
            n = (N) n.d();
            pn1.c(n);
        }
        return n;
    }

    public final void b() {
        f1991b.lazySet(this, null);
    }

    public final N d() {
        Object objE = e();
        if (objE == a20.f1154a) {
            return null;
        }
        return (N) objE;
    }

    public final N f() {
        return (N) this._prev;
    }

    public abstract boolean g();

    public final boolean i() {
        return d() == null;
    }

    public final void j() {
        while (true) {
            b20 b20VarC = c();
            b20 b20VarH = h();
            b20VarH._prev = b20VarC;
            if (b20VarC != null) {
                b20VarC._next = b20VarH;
            }
            if (!b20VarH.g() && (b20VarC == null || !b20VarC.g())) {
                return;
            }
        }
    }

    public final boolean k(N n) {
        return i0.a(f1990a, this, null, n);
    }
}
