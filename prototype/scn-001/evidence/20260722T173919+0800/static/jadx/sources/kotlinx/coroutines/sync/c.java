package kotlinx.coroutines.sync;

import defpackage.a20;
import defpackage.ae3;
import defpackage.b20;
import defpackage.c20;
import defpackage.e31;
import defpackage.i0;
import defpackage.k34;
import defpackage.le3;
import defpackage.lu;
import defpackage.m90;
import defpackage.mu;
import defpackage.o40;
import defpackage.ou;
import defpackage.yd3;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: loaded from: classes5.dex */
final class c implements le3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f23688c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "head");
    private static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(c.class, "deqIdx");
    private static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "tail");
    private static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(c.class, "enqIdx");
    static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(c.class, "_availablePermits");
    volatile /* synthetic */ int _availablePermits;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e31<Throwable, k34> f23690b;
    private volatile /* synthetic */ long deqIdx;
    private volatile /* synthetic */ long enqIdx;
    private volatile /* synthetic */ Object head;
    private volatile /* synthetic */ Object tail;

    private final Object d(o40<? super k34> o40Var) {
        mu muVarB = ou.b(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var));
        while (true) {
            if (e(muVarB)) {
                break;
            }
            if (g.getAndDecrement(this) > 0) {
                muVarB.o(k34.f23233a, this.f23690b);
                break;
            }
        }
        Object objX = muVarB.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX == kotlin.coroutines.intrinsics.b.d() ? objX : k34.f23233a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e(lu<? super k34> luVar) {
        Object objA;
        boolean z;
        d dVar = (d) this.tail;
        long andIncrement = f.getAndIncrement(this);
        long j = andIncrement / ((long) SemaphoreKt.f);
        do {
            yd3 yd3Var = dVar;
            while (true) {
                if (yd3Var.m() >= j && !yd3Var.g()) {
                    objA = ae3.a(yd3Var);
                    break;
                }
                Object objE = yd3Var.e();
                if (objE == a20.f1154a) {
                    objA = ae3.a(a20.f1154a);
                    break;
                }
                yd3 yd3VarH = (yd3) ((b20) objE);
                if (yd3VarH == null) {
                    yd3VarH = SemaphoreKt.h(yd3Var.m() + 1, (d) yd3Var);
                    if (yd3Var.k(yd3VarH)) {
                        if (yd3Var.g()) {
                            yd3Var.j();
                        }
                    }
                }
                yd3Var = yd3VarH;
            }
            if (ae3.c(objA)) {
                break;
            }
            yd3 yd3VarB = ae3.b(objA);
            while (true) {
                yd3 yd3Var2 = (yd3) this.tail;
                if (yd3Var2.m() >= yd3VarB.m()) {
                    break;
                }
                if (!yd3VarB.p()) {
                    z = false;
                    break;
                }
                if (i0.a(e, this, yd3Var2, yd3VarB)) {
                    if (yd3Var2.l()) {
                        yd3Var2.j();
                    }
                } else if (yd3VarB.l()) {
                    yd3VarB.j();
                }
            }
            z = true;
        } while (!z);
        d dVar2 = (d) ae3.b(objA);
        int i = (int) (andIncrement % ((long) SemaphoreKt.f));
        if (c20.a(dVar2.e, i, null, luVar)) {
            luVar.l(new a(dVar2, i));
            return true;
        }
        if (!c20.a(dVar2.e, i, SemaphoreKt.f23683b, SemaphoreKt.f23684c)) {
            return false;
        }
        luVar.o(k34.f23233a, this.f23690b);
        return true;
    }

    private final boolean f(lu<? super k34> luVar) {
        Object objS = luVar.s(k34.f23233a, null, this.f23690b);
        if (objS == null) {
            return false;
        }
        luVar.v(objS);
        return true;
    }

    private final boolean g() {
        Object objA;
        int i;
        boolean z;
        d dVar = (d) this.head;
        long andIncrement = d.getAndIncrement(this);
        long j = andIncrement / ((long) SemaphoreKt.f);
        do {
            yd3 yd3Var = dVar;
            while (true) {
                if (yd3Var.m() >= j && !yd3Var.g()) {
                    objA = ae3.a(yd3Var);
                    break;
                }
                Object objE = yd3Var.e();
                if (objE == a20.f1154a) {
                    objA = ae3.a(a20.f1154a);
                    break;
                }
                yd3 yd3VarH = (yd3) ((b20) objE);
                if (yd3VarH == null) {
                    yd3VarH = SemaphoreKt.h(yd3Var.m() + 1, (d) yd3Var);
                    if (yd3Var.k(yd3VarH)) {
                        if (yd3Var.g()) {
                            yd3Var.j();
                        }
                    }
                }
                yd3Var = yd3VarH;
            }
            if (ae3.c(objA)) {
                break;
            }
            yd3 yd3VarB = ae3.b(objA);
            while (true) {
                yd3 yd3Var2 = (yd3) this.head;
                if (yd3Var2.m() >= yd3VarB.m()) {
                    break;
                }
                if (!yd3VarB.p()) {
                    z = false;
                    break;
                }
                if (i0.a(f23688c, this, yd3Var2, yd3VarB)) {
                    if (yd3Var2.l()) {
                        yd3Var2.j();
                    }
                } else if (yd3VarB.l()) {
                    yd3VarB.j();
                }
            }
            z = true;
        } while (!z);
        d dVar2 = (d) ae3.b(objA);
        dVar2.b();
        if (dVar2.m() > j) {
            return false;
        }
        int i2 = (int) (andIncrement % ((long) SemaphoreKt.f));
        Object andSet = dVar2.e.getAndSet(i2, SemaphoreKt.f23683b);
        if (andSet != null) {
            if (andSet == SemaphoreKt.e) {
                return false;
            }
            return f((lu) andSet);
        }
        int i3 = SemaphoreKt.f23682a;
        for (i = 0; i < i3; i++) {
            if (dVar2.e.get(i2) == SemaphoreKt.f23684c) {
                return true;
            }
        }
        return !c20.a(dVar2.e, i2, SemaphoreKt.f23683b, SemaphoreKt.d);
    }

    @Override // defpackage.le3
    public Object a(o40<? super k34> o40Var) {
        if (g.getAndDecrement(this) > 0) {
            return k34.f23233a;
        }
        Object objD = d(o40Var);
        return objD == kotlin.coroutines.intrinsics.b.d() ? objD : k34.f23233a;
    }

    @Override // defpackage.le3
    public void release() {
        while (true) {
            int i = this._availablePermits;
            if (!(i < this.f23689a)) {
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f23689a).toString());
            }
            if (g.compareAndSet(this, i, i + 1) && (i >= 0 || g())) {
                return;
            }
        }
    }
}
