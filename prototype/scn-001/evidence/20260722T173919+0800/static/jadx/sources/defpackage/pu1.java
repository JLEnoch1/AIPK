package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class pu1 extends CoroutineDispatcher implements Runnable, lh0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineDispatcher f25322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ lh0 f25324c;
    private final vy1<Runnable> d;
    private final Object e;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public pu1(CoroutineDispatcher coroutineDispatcher, int i) {
        this.f25322a = coroutineDispatcher;
        this.f25323b = i;
        lh0 lh0Var = coroutineDispatcher instanceof lh0 ? (lh0) coroutineDispatcher : null;
        this.f25324c = lh0Var == null ? re0.a() : lh0Var;
        this.d = new vy1<>(false);
        this.e = new Object();
    }

    private final boolean J(Runnable runnable) {
        this.d.a(runnable);
        return this.runningWorkers >= this.f25323b;
    }

    private final boolean M() {
        synchronized (this.e) {
            if (this.runningWorkers >= this.f25323b) {
                return false;
            }
            this.runningWorkers++;
            return true;
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        if (J(runnable) || !M()) {
            return;
        }
        this.f25322a.dispatch(this, this);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        if (J(runnable) || !M()) {
            return;
        }
        this.f25322a.dispatchYield(this, this);
    }

    @Override // defpackage.lh0
    public void h(long j, lu<? super k34> luVar) {
        this.f25324c.h(j, luVar);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int i) {
        qu1.a(i);
        return i >= this.f25323b ? this : super.limitedParallelism(i);
    }

    @Override // defpackage.lh0
    public zj0 m(long j, Runnable runnable, CoroutineContext coroutineContext) {
        return this.f25324c.m(j, runnable, coroutineContext);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        r1 = r4.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        r4.runningWorkers--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
        if (r4.d.c() != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        monitor-exit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        r4.runningWorkers++;
        r2 = defpackage.k34.f23233a;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            r4 = this;
            r0 = 0
        L1:
            r1 = 0
        L2:
            vy1<java.lang.Runnable> r2 = r4.d
            java.lang.Object r2 = r2.d()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            if (r2 == 0) goto L2a
            r2.run()     // Catch: java.lang.Throwable -> L10
            goto L16
        L10:
            r2 = move-exception
            kotlin.coroutines.EmptyCoroutineContext r3 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            defpackage.b50.a(r3, r2)
        L16:
            int r1 = r1 + 1
            r2 = 16
            if (r1 < r2) goto L2
            kotlinx.coroutines.CoroutineDispatcher r2 = r4.f25322a
            boolean r2 = r2.isDispatchNeeded(r4)
            if (r2 == 0) goto L2
            kotlinx.coroutines.CoroutineDispatcher r0 = r4.f25322a
            r0.dispatch(r4, r4)
            return
        L2a:
            java.lang.Object r1 = r4.e
            monitor-enter(r1)
            int r2 = r4.runningWorkers     // Catch: java.lang.Throwable -> L47
            int r2 = r2 + (-1)
            r4.runningWorkers = r2     // Catch: java.lang.Throwable -> L47
            vy1<java.lang.Runnable> r2 = r4.d     // Catch: java.lang.Throwable -> L47
            int r2 = r2.c()     // Catch: java.lang.Throwable -> L47
            if (r2 != 0) goto L3d
            monitor-exit(r1)
            return
        L3d:
            int r2 = r4.runningWorkers     // Catch: java.lang.Throwable -> L47
            int r2 = r2 + 1
            r4.runningWorkers = r2     // Catch: java.lang.Throwable -> L47
            k34 r2 = defpackage.k34.f23233a     // Catch: java.lang.Throwable -> L47
            monitor-exit(r1)
            goto L1
        L47:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.run():void");
    }
}
