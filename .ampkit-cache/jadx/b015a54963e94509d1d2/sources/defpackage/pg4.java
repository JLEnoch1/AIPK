package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes5.dex */
public final class pg4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f25240b = AtomicReferenceFieldUpdater.newUpdater(pg4.class, Object.class, "lastScheduledTask");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f25241c = AtomicIntegerFieldUpdater.newUpdater(pg4.class, "producerIndex");
    private static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(pg4.class, "consumerIndex");
    private static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(pg4.class, "blockingTasksInBuffer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReferenceArray<ms3> f25242a = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ Object lastScheduledTask = null;
    private volatile /* synthetic */ int producerIndex = 0;
    private volatile /* synthetic */ int consumerIndex = 0;
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public static /* synthetic */ ms3 b(pg4 pg4Var, ms3 ms3Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return pg4Var.a(ms3Var, z);
    }

    private final ms3 c(ms3 ms3Var) {
        if (ms3Var.f24398b.b() == 1) {
            e.incrementAndGet(this);
        }
        if (e() == 127) {
            return ms3Var;
        }
        int i = this.producerIndex & 127;
        while (this.f25242a.get(i) != null) {
            Thread.yield();
        }
        this.f25242a.lazySet(i, ms3Var);
        f25241c.incrementAndGet(this);
        return null;
    }

    private final void d(ms3 ms3Var) {
        if (ms3Var != null) {
            if (ms3Var.f24398b.b() == 1) {
                e.decrementAndGet(this);
            }
        }
    }

    private final ms3 i() {
        ms3 andSet;
        while (true) {
            int i = this.consumerIndex;
            if (i - this.producerIndex == 0) {
                return null;
            }
            int i2 = i & 127;
            if (d.compareAndSet(this, i, i + 1) && (andSet = this.f25242a.getAndSet(i2, null)) != null) {
                d(andSet);
                return andSet;
            }
        }
    }

    private final boolean j(va1 va1Var) {
        ms3 ms3VarI = i();
        if (ms3VarI == null) {
            return false;
        }
        va1Var.a(ms3VarI);
        return true;
    }

    private final long m(pg4 pg4Var, boolean z) {
        ms3 ms3Var;
        do {
            ms3Var = (ms3) pg4Var.lastScheduledTask;
            if (ms3Var == null) {
                return -2L;
            }
            if (z) {
                if (!(ms3Var.f24398b.b() == 1)) {
                    return -2L;
                }
            }
            long jA = ws3.e.a() - ms3Var.f24397a;
            long j = ws3.f27543a;
            if (jA < j) {
                return j - jA;
            }
        } while (!i0.a(f25240b, pg4Var, ms3Var, null));
        b(this, ms3Var, false, 2, null);
        return -1L;
    }

    public final ms3 a(ms3 ms3Var, boolean z) {
        if (z) {
            return c(ms3Var);
        }
        ms3 ms3Var2 = (ms3) f25240b.getAndSet(this, ms3Var);
        if (ms3Var2 == null) {
            return null;
        }
        return c(ms3Var2);
    }

    public final int e() {
        return this.producerIndex - this.consumerIndex;
    }

    public final int f() {
        return this.lastScheduledTask != null ? e() + 1 : e();
    }

    public final void g(va1 va1Var) {
        ms3 ms3Var = (ms3) f25240b.getAndSet(this, null);
        if (ms3Var != null) {
            va1Var.a(ms3Var);
        }
        while (j(va1Var)) {
        }
    }

    public final ms3 h() {
        ms3 ms3Var = (ms3) f25240b.getAndSet(this, null);
        return ms3Var == null ? i() : ms3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        return m(r9, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long k(pg4 pg4Var) {
        int i = pg4Var.consumerIndex;
        int i2 = pg4Var.producerIndex;
        AtomicReferenceArray<ms3> atomicReferenceArray = pg4Var.f25242a;
        while (true) {
            if (i == i2) {
                break;
            }
            int i3 = i & 127;
            if (pg4Var.blockingTasksInBuffer == 0) {
                break;
            }
            ms3 ms3Var = atomicReferenceArray.get(i3);
            if (ms3Var != null) {
                if ((ms3Var.f24398b.b() == 1) && c20.a(atomicReferenceArray, i3, ms3Var, null)) {
                    e.decrementAndGet(pg4Var);
                    b(this, ms3Var, false, 2, null);
                    return -1L;
                }
            }
            i++;
        }
    }

    public final long l(pg4 pg4Var) {
        ms3 ms3VarI = pg4Var.i();
        if (ms3VarI == null) {
            return m(pg4Var, false);
        }
        b(this, ms3VarI, false, 2, null);
        return -1L;
    }
}
