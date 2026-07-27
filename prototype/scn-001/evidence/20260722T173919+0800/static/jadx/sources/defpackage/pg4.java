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
        To view partially-correct add '--show-bad-code' argument
    */
    public final long k(defpackage.pg4 r9) {
        /*
            r8 = this;
            int r0 = r9.consumerIndex
            int r1 = r9.producerIndex
            java.util.concurrent.atomic.AtomicReferenceArray<ms3> r2 = r9.f25242a
        L6:
            r3 = 1
            if (r0 == r1) goto L3a
            r4 = r0 & 127(0x7f, float:1.78E-43)
            int r5 = r9.blockingTasksInBuffer
            if (r5 == 0) goto L3a
            java.lang.Object r5 = r2.get(r4)
            ms3 r5 = (defpackage.ms3) r5
            if (r5 == 0) goto L37
            ps3 r6 = r5.f24398b
            int r6 = r6.b()
            r7 = 0
            if (r6 != r3) goto L21
            goto L22
        L21:
            r3 = 0
        L22:
            if (r3 == 0) goto L37
            r3 = 0
            boolean r4 = defpackage.c20.a(r2, r4, r5, r3)
            if (r4 == 0) goto L37
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = defpackage.pg4.e
            r0.decrementAndGet(r9)
            r9 = 2
            b(r8, r5, r7, r9, r3)
            r0 = -1
            return r0
        L37:
            int r0 = r0 + 1
            goto L6
        L3a:
            long r0 = r8.m(r9, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg4.k(pg4):long");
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
