package kotlinx.coroutines;

import androidx.core.location.LocationRequestCompat;
import defpackage.i0;
import defpackage.k34;
import defpackage.lh0;
import defpackage.lu;
import defpackage.ou;
import defpackage.pn1;
import defpackage.q0;
import defpackage.qf2;
import defpackage.rw3;
import defpackage.sp0;
import defpackage.sw3;
import defpackage.tw3;
import defpackage.up0;
import defpackage.wy1;
import defpackage.z33;
import defpackage.zj0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends sp0 implements lh0 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_queue");
    private static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_delayed");
    private volatile /* synthetic */ Object _queue = null;
    private volatile /* synthetic */ Object _delayed = null;
    private volatile /* synthetic */ int _isCompleted = 0;

    private final class a extends AbstractRunnableC0700c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final lu<k34> f23515c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j, lu<? super k34> luVar) {
            super(j);
            this.f23515c = luVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f23515c.p(c.this, k34.f23233a);
        }

        @Override // kotlinx.coroutines.c.AbstractRunnableC0700c
        public String toString() {
            return super.toString() + this.f23515c;
        }
    }

    private static final class b extends AbstractRunnableC0700c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f23516c;

        public b(long j, Runnable runnable) {
            super(j);
            this.f23516c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f23516c.run();
        }

        @Override // kotlinx.coroutines.c.AbstractRunnableC0700c
        public String toString() {
            return super.toString() + this.f23516c;
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.c$c, reason: collision with other inner class name */
    public static abstract class AbstractRunnableC0700c implements Runnable, Comparable<AbstractRunnableC0700c>, zj0, tw3 {
        private volatile Object _heap;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f23517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23518b = -1;

        public AbstractRunnableC0700c(long j) {
            this.f23517a = j;
        }

        @Override // defpackage.tw3
        public sw3<?> a() {
            Object obj = this._heap;
            if (obj instanceof sw3) {
                return (sw3) obj;
            }
            return null;
        }

        @Override // defpackage.tw3
        public void c(sw3<?> sw3Var) {
            if (!(this._heap != up0.f26857a)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this._heap = sw3Var;
        }

        @Override // defpackage.zj0
        public final synchronized void dispose() {
            Object obj = this._heap;
            if (obj == up0.f26857a) {
                return;
            }
            d dVar = obj instanceof d ? (d) obj : null;
            if (dVar != null) {
                dVar.g(this);
            }
            this._heap = up0.f26857a;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(AbstractRunnableC0700c abstractRunnableC0700c) {
            long j = this.f23517a - abstractRunnableC0700c.f23517a;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }

        public final synchronized int f(long j, d dVar, c cVar) {
            if (this._heap == up0.f26857a) {
                return 2;
            }
            synchronized (dVar) {
                AbstractRunnableC0700c abstractRunnableC0700cB = dVar.b();
                if (cVar.isCompleted()) {
                    return 1;
                }
                if (abstractRunnableC0700cB == null) {
                    dVar.f23519b = j;
                } else {
                    long j2 = abstractRunnableC0700cB.f23517a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    if (j - dVar.f23519b > 0) {
                        dVar.f23519b = j;
                    }
                }
                long j3 = this.f23517a;
                long j4 = dVar.f23519b;
                if (j3 - j4 < 0) {
                    this.f23517a = j4;
                }
                dVar.a(this);
                return 0;
            }
        }

        public final boolean g(long j) {
            return j - this.f23517a >= 0;
        }

        @Override // defpackage.tw3
        public int getIndex() {
            return this.f23518b;
        }

        @Override // defpackage.tw3
        public void setIndex(int i) {
            this.f23518b = i;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f23517a + ']';
        }
    }

    public static final class d extends sw3<AbstractRunnableC0700c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f23519b;

        public d(long j) {
            this.f23519b = j;
        }
    }

    private final void C0() {
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                if (i0.a(d, this, null, up0.f26858b)) {
                    return;
                }
            } else if (obj instanceof wy1) {
                ((wy1) obj).d();
                return;
            } else {
                if (obj == up0.f26858b) {
                    return;
                }
                wy1 wy1Var = new wy1(8, true);
                wy1Var.a((Runnable) obj);
                if (i0.a(d, this, obj, wy1Var)) {
                    return;
                }
            }
        }
    }

    private final Runnable F0() {
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (obj instanceof wy1) {
                wy1 wy1Var = (wy1) obj;
                Object objJ = wy1Var.j();
                if (objJ != wy1.h) {
                    return (Runnable) objJ;
                }
                i0.a(d, this, obj, wy1Var.i());
            } else {
                if (obj == up0.f26858b) {
                    return null;
                }
                if (i0.a(d, this, obj, null)) {
                    return (Runnable) obj;
                }
            }
        }
    }

    private final boolean J0(Runnable runnable) {
        while (true) {
            Object obj = this._queue;
            if (isCompleted()) {
                return false;
            }
            if (obj == null) {
                if (i0.a(d, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof wy1) {
                wy1 wy1Var = (wy1) obj;
                int iA = wy1Var.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    i0.a(d, this, obj, wy1Var.i());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == up0.f26858b) {
                    return false;
                }
                wy1 wy1Var2 = new wy1(8, true);
                wy1Var2.a((Runnable) obj);
                wy1Var2.a(runnable);
                if (i0.a(d, this, obj, wy1Var2)) {
                    return true;
                }
            }
        }
    }

    private final void L0() {
        AbstractRunnableC0700c abstractRunnableC0700cI;
        q0.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) this._delayed;
            if (dVar == null || (abstractRunnableC0700cI = dVar.i()) == null) {
                return;
            } else {
                v0(jNanoTime, abstractRunnableC0700cI);
            }
        }
    }

    private final int O0(long j, AbstractRunnableC0700c abstractRunnableC0700c) {
        if (isCompleted()) {
            return 1;
        }
        d dVar = (d) this._delayed;
        if (dVar == null) {
            i0.a(e, this, null, new d(j));
            Object obj = this._delayed;
            pn1.c(obj);
            dVar = (d) obj;
        }
        return abstractRunnableC0700c.f(j, dVar, this);
    }

    private final void Q0(boolean z) {
        this._isCompleted = z ? 1 : 0;
    }

    private final boolean R0(AbstractRunnableC0700c abstractRunnableC0700c) {
        d dVar = (d) this._delayed;
        return (dVar != null ? dVar.e() : null) == abstractRunnableC0700c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isCompleted() {
        return this._isCompleted;
    }

    public void I0(Runnable runnable) {
        if (J0(runnable)) {
            y0();
        } else {
            kotlinx.coroutines.b.f.I0(runnable);
        }
    }

    protected boolean K0() {
        if (!k0()) {
            return false;
        }
        d dVar = (d) this._delayed;
        if (dVar != null && !dVar.d()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof wy1) {
                return ((wy1) obj).g();
            }
            if (obj != up0.f26858b) {
                return false;
            }
        }
        return true;
    }

    protected final void M0() {
        this._queue = null;
        this._delayed = null;
    }

    public final void N0(long j, AbstractRunnableC0700c abstractRunnableC0700c) {
        int iO0 = O0(j, abstractRunnableC0700c);
        if (iO0 == 0) {
            if (R0(abstractRunnableC0700c)) {
                y0();
            }
        } else if (iO0 == 1) {
            v0(j, abstractRunnableC0700c);
        } else if (iO0 != 2) {
            throw new IllegalStateException("unexpected result".toString());
        }
    }

    protected final zj0 P0(long j, Runnable runnable) {
        long jD = up0.d(j);
        if (jD >= 4611686018427387903L) {
            return qf2.f25541a;
        }
        q0.a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jD + jNanoTime, runnable);
        N0(jNanoTime, bVar);
        return bVar;
    }

    @Override // defpackage.rp0
    protected long T() {
        AbstractRunnableC0700c abstractRunnableC0700cE;
        if (super.T() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof wy1)) {
                if (obj == up0.f26858b) {
                    return LocationRequestCompat.PASSIVE_INTERVAL;
                }
                return 0L;
            }
            if (!((wy1) obj).g()) {
                return 0L;
            }
        }
        d dVar = (d) this._delayed;
        if (dVar == null || (abstractRunnableC0700cE = dVar.e()) == null) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        long j = abstractRunnableC0700cE.f23517a;
        q0.a();
        return z33.c(j - System.nanoTime(), 0L);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        I0(runnable);
    }

    @Override // defpackage.lh0
    public void h(long j, lu<? super k34> luVar) {
        long jD = up0.d(j);
        if (jD < 4611686018427387903L) {
            q0.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jD + jNanoTime, luVar);
            N0(jNanoTime, aVar);
            ou.a(luVar, aVar);
        }
    }

    @Override // defpackage.rp0
    public long l0() {
        AbstractRunnableC0700c abstractRunnableC0700cH;
        if (o0()) {
            return 0L;
        }
        d dVar = (d) this._delayed;
        if (dVar != null && !dVar.d()) {
            q0.a();
            long jNanoTime = System.nanoTime();
            do {
                synchronized (dVar) {
                    AbstractRunnableC0700c abstractRunnableC0700cB = dVar.b();
                    if (abstractRunnableC0700cB != null) {
                        AbstractRunnableC0700c abstractRunnableC0700c = abstractRunnableC0700cB;
                        abstractRunnableC0700cH = abstractRunnableC0700c.g(jNanoTime) ? J0(abstractRunnableC0700c) : false ? dVar.h(0) : null;
                    }
                }
            } while (abstractRunnableC0700cH != null);
        }
        Runnable runnableF0 = F0();
        if (runnableF0 == null) {
            return T();
        }
        runnableF0.run();
        return 0L;
    }

    public zj0 m(long j, Runnable runnable, CoroutineContext coroutineContext) {
        return lh0.a.a(this, j, runnable, coroutineContext);
    }

    @Override // defpackage.rp0
    public void shutdown() {
        rw3.f26019a.c();
        Q0(true);
        C0();
        while (l0() <= 0) {
        }
        L0();
    }
}
