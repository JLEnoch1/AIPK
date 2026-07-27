package kotlinx.coroutines.scheduling;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.location.LocationRequestCompat;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import defpackage.a73;
import defpackage.ce0;
import defpackage.k34;
import defpackage.ms3;
import defpackage.n90;
import defpackage.pg4;
import defpackage.pn1;
import defpackage.ps3;
import defpackage.q0;
import defpackage.sr3;
import defpackage.ss3;
import defpackage.va1;
import defpackage.ws3;
import defpackage.z33;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes5.dex */
public final class CoroutineScheduler implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23667c;
    volatile /* synthetic */ long controlState;
    public final String d;
    public final va1 e;
    public final va1 f;
    public final a73<c> g;
    private volatile /* synthetic */ long parkedWorkersStack;
    public static final a h = new a(null);
    public static final sr3 l = new sr3("NOT_IN_STACK");
    private static final /* synthetic */ AtomicLongFieldUpdater i = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");
    static final /* synthetic */ AtomicLongFieldUpdater j = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");
    private static final /* synthetic */ AtomicIntegerFieldUpdater k = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");

    public enum WorkerState {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23668a;

        static {
            int[] iArr = new int[WorkerState.values().length];
            iArr[WorkerState.PARKING.ordinal()] = 1;
            iArr[WorkerState.BLOCKING.ordinal()] = 2;
            iArr[WorkerState.CPU_ACQUIRED.ordinal()] = 3;
            iArr[WorkerState.DORMANT.ordinal()] = 4;
            iArr[WorkerState.TERMINATED.ordinal()] = 5;
            f23668a = iArr;
        }
    }

    public CoroutineScheduler(int i2, int i3, long j2, String str) {
        this.f23665a = i2;
        this.f23666b = i3;
        this.f23667c = j2;
        this.d = str;
        if (!(i2 >= 1)) {
            throw new IllegalArgumentException(("Core pool size " + i2 + " should be at least 1").toString());
        }
        if (!(i3 >= i2)) {
            throw new IllegalArgumentException(("Max pool size " + i3 + " should be greater than or equals to core pool size " + i2).toString());
        }
        if (!(i3 <= 2097150)) {
            throw new IllegalArgumentException(("Max pool size " + i3 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (!(j2 > 0)) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
        }
        this.e = new va1();
        this.f = new va1();
        this.parkedWorkersStack = 0L;
        this.g = new a73<>(i2 + 1);
        this.controlState = ((long) i2) << 42;
        this._isTerminated = 0;
    }

    private final int A(c cVar) {
        Object objH = cVar.h();
        while (objH != l) {
            if (objH == null) {
                return 0;
            }
            c cVar2 = (c) objH;
            int iG = cVar2.g();
            if (iG != 0) {
                return iG;
            }
            objH = cVar2.h();
        }
        return -1;
    }

    private final c D() {
        while (true) {
            long j2 = this.parkedWorkersStack;
            c cVarB = this.g.b((int) (2097151 & j2));
            if (cVarB == null) {
                return null;
            }
            long j3 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j2) & (-2097152);
            int iA = A(cVarB);
            if (iA >= 0 && i.compareAndSet(this, j2, ((long) iA) | j3)) {
                cVarB.p(l);
                return cVarB;
            }
        }
    }

    private final void J(boolean z) {
        long jAddAndGet = j.addAndGet(this, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
        if (z || U() || S(jAddAndGet)) {
            return;
        }
        U();
    }

    private final ms3 P(c cVar, ms3 ms3Var, boolean z) {
        if (cVar == null || cVar.f23670b == WorkerState.TERMINATED) {
            return ms3Var;
        }
        if (ms3Var.f24398b.b() == 0 && cVar.f23670b == WorkerState.BLOCKING) {
            return ms3Var;
        }
        cVar.f = true;
        return cVar.f23669a.a(ms3Var, z);
    }

    private final boolean S(long j2) {
        if (z33.b(((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21)), 0) < this.f23665a) {
            int iH = h();
            if (iH == 1 && this.f23665a > 1) {
                h();
            }
            if (iH > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean T(CoroutineScheduler coroutineScheduler, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = coroutineScheduler.controlState;
        }
        return coroutineScheduler.S(j2);
    }

    private final boolean U() {
        c cVarD;
        do {
            cVarD = D();
            if (cVarD == null) {
                return false;
            }
        } while (!c.h.compareAndSet(cVarD, -1, 0));
        LockSupport.unpark(cVarD);
        return true;
    }

    private final boolean b(ms3 ms3Var) {
        return ms3Var.f24398b.b() == 1 ? this.f.a(ms3Var) : this.e.a(ms3Var);
    }

    private final int h() {
        synchronized (this.g) {
            if (isTerminated()) {
                return -1;
            }
            long j2 = this.controlState;
            int i2 = (int) (j2 & 2097151);
            int iB = z33.b(i2 - ((int) ((j2 & 4398044413952L) >> 21)), 0);
            if (iB >= this.f23665a) {
                return 0;
            }
            if (i2 >= this.f23666b) {
                return 0;
            }
            int i3 = ((int) (this.controlState & 2097151)) + 1;
            if (!(i3 > 0 && this.g.b(i3) == null)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            c cVar = new c(this, i3);
            this.g.c(i3, cVar);
            if (!(i3 == ((int) (2097151 & j.incrementAndGet(this))))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            cVar.start();
            return iB + 1;
        }
    }

    private final c q() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !pn1.a(CoroutineScheduler.this, this)) {
            return null;
        }
        return cVar;
    }

    public static /* synthetic */ void w(CoroutineScheduler coroutineScheduler, Runnable runnable, ps3 ps3Var, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            ps3Var = ws3.f;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        coroutineScheduler.r(runnable, ps3Var, z);
    }

    public final boolean E(c cVar) {
        long j2;
        long j3;
        int iG;
        if (cVar.h() != l) {
            return false;
        }
        do {
            j2 = this.parkedWorkersStack;
            j3 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j2) & (-2097152);
            iG = cVar.g();
            cVar.p(this.g.b((int) (2097151 & j2)));
        } while (!i.compareAndSet(this, j2, j3 | ((long) iG)));
        return true;
    }

    public final void F(c cVar, int i2, int i3) {
        while (true) {
            long j2 = this.parkedWorkersStack;
            int iA = (int) (2097151 & j2);
            long j3 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j2) & (-2097152);
            if (iA == i2) {
                iA = i3 == 0 ? A(cVar) : i3;
            }
            if (iA >= 0 && i.compareAndSet(this, j2, j3 | ((long) iA))) {
                return;
            }
        }
    }

    public final void H(ms3 ms3Var) {
        try {
            ms3Var.run();
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I(long r8) throws java.lang.InterruptedException {
        /*
            r7 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.k
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r7, r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            kotlinx.coroutines.scheduling.CoroutineScheduler$c r0 = r7.q()
            a73<kotlinx.coroutines.scheduling.CoroutineScheduler$c> r1 = r7.g
            monitor-enter(r1)
            long r3 = r7.controlState     // Catch: java.lang.Throwable -> L7b
            r5 = 2097151(0x1fffff, double:1.0361303E-317)
            long r3 = r3 & r5
            int r4 = (int) r3
            monitor-exit(r1)
            if (r2 > r4) goto L43
            r1 = 1
        L1d:
            a73<kotlinx.coroutines.scheduling.CoroutineScheduler$c> r3 = r7.g
            java.lang.Object r3 = r3.b(r1)
            defpackage.pn1.c(r3)
            kotlinx.coroutines.scheduling.CoroutineScheduler$c r3 = (kotlinx.coroutines.scheduling.CoroutineScheduler.c) r3
            if (r3 == r0) goto L3e
        L2a:
            boolean r5 = r3.isAlive()
            if (r5 == 0) goto L37
            java.util.concurrent.locks.LockSupport.unpark(r3)
            r3.join(r8)
            goto L2a
        L37:
            pg4 r3 = r3.f23669a
            va1 r5 = r7.f
            r3.g(r5)
        L3e:
            if (r1 == r4) goto L43
            int r1 = r1 + 1
            goto L1d
        L43:
            va1 r8 = r7.f
            r8.b()
            va1 r8 = r7.e
            r8.b()
        L4d:
            if (r0 == 0) goto L55
            ms3 r8 = r0.f(r2)
            if (r8 != 0) goto L77
        L55:
            va1 r8 = r7.e
            java.lang.Object r8 = r8.d()
            ms3 r8 = (defpackage.ms3) r8
            if (r8 != 0) goto L77
            va1 r8 = r7.f
            java.lang.Object r8 = r8.d()
            ms3 r8 = (defpackage.ms3) r8
            if (r8 != 0) goto L77
            if (r0 == 0) goto L70
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r8 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
            r0.s(r8)
        L70:
            r8 = 0
            r7.parkedWorkersStack = r8
            r7.controlState = r8
            return
        L77:
            r7.H(r8)
            goto L4d
        L7b:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.CoroutineScheduler.I(long):void");
    }

    public final void M() {
        if (U() || T(this, 0L, 1, null)) {
            return;
        }
        U();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        I(ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        w(this, runnable, null, false, 6, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public final ms3 m(Runnable runnable, ps3 ps3Var) {
        long jA = ws3.e.a();
        if (!(runnable instanceof ms3)) {
            return new ss3(runnable, jA, ps3Var);
        }
        ms3 ms3Var = (ms3) runnable;
        ms3Var.f24397a = jA;
        ms3Var.f24398b = ps3Var;
        return ms3Var;
    }

    public final void r(Runnable runnable, ps3 ps3Var, boolean z) {
        q0.a();
        ms3 ms3VarM = m(runnable, ps3Var);
        c cVarQ = q();
        ms3 ms3VarP = P(cVarQ, ms3VarM, z);
        if (ms3VarP != null && !b(ms3VarP)) {
            throw new RejectedExecutionException(this.d + " was terminated");
        }
        boolean z2 = z && cVarQ != null;
        if (ms3VarM.f24398b.b() != 0) {
            J(z2);
        } else {
            if (z2) {
                return;
            }
            M();
        }
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.g.a();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < iA; i7++) {
            c cVarB = this.g.b(i7);
            if (cVarB != null) {
                int iF = cVarB.f23669a.f();
                int i8 = b.f23668a[cVarB.f23670b.ordinal()];
                if (i8 == 1) {
                    i4++;
                } else if (i8 == 2) {
                    i3++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iF);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i8 == 3) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iF);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i8 == 4) {
                    i5++;
                    if (iF > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iF);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (i8 == 5) {
                    i6++;
                }
            }
        }
        long j2 = this.controlState;
        return this.d + '@' + n90.b(this) + "[Pool Size {core = " + this.f23665a + ", max = " + this.f23666b + "}, Worker States {CPU = " + i2 + ", blocking = " + i3 + ", parked = " + i4 + ", dormant = " + i5 + ", terminated = " + i6 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.e.c() + ", global blocking queue size = " + this.f.c() + ", Control State {created workers= " + ((int) (2097151 & j2)) + ", blocking tasks = " + ((int) ((4398044413952L & j2) >> 21)) + ", CPUs acquired = " + (this.f23665a - ((int) ((9223367638808264704L & j2) >> 42))) + "}]";
    }

    public final class c extends Thread {
        static final /* synthetic */ AtomicIntegerFieldUpdater h = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final pg4 f23669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WorkerState f23670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f23671c;
        private long d;
        private int e;
        public boolean f;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        volatile /* synthetic */ int workerCtl;

        private c() {
            setDaemon(true);
            this.f23669a = new pg4();
            this.f23670b = WorkerState.DORMANT;
            this.workerCtl = 0;
            this.nextParkedWorker = CoroutineScheduler.l;
            this.e = Random.Default.nextInt();
        }

        private final void b(int i) {
            if (i == 0) {
                return;
            }
            CoroutineScheduler.j.addAndGet(CoroutineScheduler.this, -2097152L);
            if (this.f23670b != WorkerState.TERMINATED) {
                this.f23670b = WorkerState.DORMANT;
            }
        }

        private final void c(int i) {
            if (i != 0 && s(WorkerState.BLOCKING)) {
                CoroutineScheduler.this.M();
            }
        }

        private final void d(ms3 ms3Var) {
            int iB = ms3Var.f24398b.b();
            i(iB);
            c(iB);
            CoroutineScheduler.this.H(ms3Var);
            b(iB);
        }

        private final ms3 e(boolean z) {
            ms3 ms3VarM;
            ms3 ms3VarM2;
            if (z) {
                boolean z2 = k(CoroutineScheduler.this.f23665a * 2) == 0;
                if (z2 && (ms3VarM2 = m()) != null) {
                    return ms3VarM2;
                }
                ms3 ms3VarH = this.f23669a.h();
                if (ms3VarH != null) {
                    return ms3VarH;
                }
                if (!z2 && (ms3VarM = m()) != null) {
                    return ms3VarM;
                }
            } else {
                ms3 ms3VarM3 = m();
                if (ms3VarM3 != null) {
                    return ms3VarM3;
                }
            }
            return t(false);
        }

        private final void i(int i) {
            this.f23671c = 0L;
            if (this.f23670b == WorkerState.PARKING) {
                this.f23670b = WorkerState.BLOCKING;
            }
        }

        private final boolean j() {
            return this.nextParkedWorker != CoroutineScheduler.l;
        }

        private final void l() {
            if (this.f23671c == 0) {
                this.f23671c = System.nanoTime() + CoroutineScheduler.this.f23667c;
            }
            LockSupport.parkNanos(CoroutineScheduler.this.f23667c);
            if (System.nanoTime() - this.f23671c >= 0) {
                this.f23671c = 0L;
                u();
            }
        }

        private final ms3 m() {
            if (k(2) == 0) {
                ms3 ms3VarD = CoroutineScheduler.this.e.d();
                return ms3VarD != null ? ms3VarD : CoroutineScheduler.this.f.d();
            }
            ms3 ms3VarD2 = CoroutineScheduler.this.f.d();
            return ms3VarD2 != null ? ms3VarD2 : CoroutineScheduler.this.e.d();
        }

        private final void n() {
            loop0: while (true) {
                boolean z = false;
                while (!CoroutineScheduler.this.isTerminated() && this.f23670b != WorkerState.TERMINATED) {
                    ms3 ms3VarF = f(this.f);
                    if (ms3VarF != null) {
                        this.d = 0L;
                        d(ms3VarF);
                    } else {
                        this.f = false;
                        if (this.d == 0) {
                            r();
                        } else if (z) {
                            s(WorkerState.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.d);
                            this.d = 0L;
                        } else {
                            z = true;
                        }
                    }
                }
                break loop0;
            }
            s(WorkerState.TERMINATED);
        }

        private final boolean q() {
            boolean z;
            if (this.f23670b == WorkerState.CPU_ACQUIRED) {
                return true;
            }
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            while (true) {
                long j = coroutineScheduler.controlState;
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    z = false;
                    break;
                }
                if (CoroutineScheduler.j.compareAndSet(coroutineScheduler, j, j - 4398046511104L)) {
                    z = true;
                    break;
                }
            }
            if (!z) {
                return false;
            }
            this.f23670b = WorkerState.CPU_ACQUIRED;
            return true;
        }

        private final void r() {
            if (!j()) {
                CoroutineScheduler.this.E(this);
                return;
            }
            this.workerCtl = -1;
            while (j() && this.workerCtl == -1 && !CoroutineScheduler.this.isTerminated() && this.f23670b != WorkerState.TERMINATED) {
                s(WorkerState.PARKING);
                Thread.interrupted();
                l();
            }
        }

        private final ms3 t(boolean z) {
            int i = (int) (CoroutineScheduler.this.controlState & 2097151);
            if (i < 2) {
                return null;
            }
            int iK = k(i);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            long jMin = Long.MAX_VALUE;
            for (int i2 = 0; i2 < i; i2++) {
                iK++;
                if (iK > i) {
                    iK = 1;
                }
                c cVarB = coroutineScheduler.g.b(iK);
                if (cVarB != null && cVarB != this) {
                    long jK = z ? this.f23669a.k(cVarB.f23669a) : this.f23669a.l(cVarB.f23669a);
                    if (jK == -1) {
                        return this.f23669a.h();
                    }
                    if (jK > 0) {
                        jMin = Math.min(jMin, jK);
                    }
                }
            }
            if (jMin == LocationRequestCompat.PASSIVE_INTERVAL) {
                jMin = 0;
            }
            this.d = jMin;
            return null;
        }

        private final void u() {
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            synchronized (coroutineScheduler.g) {
                if (coroutineScheduler.isTerminated()) {
                    return;
                }
                if (((int) (coroutineScheduler.controlState & 2097151)) <= coroutineScheduler.f23665a) {
                    return;
                }
                if (h.compareAndSet(this, -1, 1)) {
                    int i = this.indexInArray;
                    o(0);
                    coroutineScheduler.F(this, i, 0);
                    int andDecrement = (int) (CoroutineScheduler.j.getAndDecrement(coroutineScheduler) & 2097151);
                    if (andDecrement != i) {
                        c cVarB = coroutineScheduler.g.b(andDecrement);
                        pn1.c(cVarB);
                        c cVar = cVarB;
                        coroutineScheduler.g.c(i, cVar);
                        cVar.o(i);
                        coroutineScheduler.F(cVar, andDecrement, i);
                    }
                    coroutineScheduler.g.c(andDecrement, null);
                    k34 k34Var = k34.f23233a;
                    this.f23670b = WorkerState.TERMINATED;
                }
            }
        }

        public final ms3 f(boolean z) {
            ms3 ms3VarD;
            if (q()) {
                return e(z);
            }
            if (!z || (ms3VarD = this.f23669a.h()) == null) {
                ms3VarD = CoroutineScheduler.this.f.d();
            }
            return ms3VarD == null ? t(true) : ms3VarD;
        }

        public final int g() {
            return this.indexInArray;
        }

        public final Object h() {
            return this.nextParkedWorker;
        }

        public final int k(int i) {
            int i2 = this.e;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >> 17);
            int i5 = i4 ^ (i4 << 5);
            this.e = i5;
            int i6 = i - 1;
            return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
        }

        public final void o(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(CoroutineScheduler.this.d);
            sb.append("-worker-");
            sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
            setName(sb.toString());
            this.indexInArray = i;
        }

        public final void p(Object obj) {
            this.nextParkedWorker = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            n();
        }

        public final boolean s(WorkerState workerState) {
            WorkerState workerState2 = this.f23670b;
            boolean z = workerState2 == WorkerState.CPU_ACQUIRED;
            if (z) {
                CoroutineScheduler.j.addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState2 != workerState) {
                this.f23670b = workerState;
            }
            return z;
        }

        public c(CoroutineScheduler coroutineScheduler, int i) {
            this();
            o(i);
        }
    }
}
