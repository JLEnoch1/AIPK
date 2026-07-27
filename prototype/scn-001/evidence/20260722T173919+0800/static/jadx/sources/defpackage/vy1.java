package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes5.dex */
public class vy1<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f27245a = AtomicReferenceFieldUpdater.newUpdater(vy1.class, Object.class, "_cur");
    private volatile /* synthetic */ Object _cur;

    public vy1(boolean z) {
        this._cur = new wy1(8, z);
    }

    public final boolean a(E e) {
        while (true) {
            wy1 wy1Var = (wy1) this._cur;
            int iA = wy1Var.a(e);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                i0.a(f27245a, this, wy1Var, wy1Var.i());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            wy1 wy1Var = (wy1) this._cur;
            if (wy1Var.d()) {
                return;
            } else {
                i0.a(f27245a, this, wy1Var, wy1Var.i());
            }
        }
    }

    public final int c() {
        return ((wy1) this._cur).f();
    }

    public final E d() {
        while (true) {
            wy1 wy1Var = (wy1) this._cur;
            E e = (E) wy1Var.j();
            if (e != wy1.h) {
                return e;
            }
            i0.a(f27245a, this, wy1Var, wy1Var.i());
        }
    }
}
