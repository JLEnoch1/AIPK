package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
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
    */
    public void run() {
        Object obj;
        while (true) {
            int i = 0;
            while (true) {
                Runnable runnableD = this.d.d();
                if (runnableD == null) {
                    break;
                }
                try {
                    runnableD.run();
                } catch (Throwable th) {
                    b50.a(EmptyCoroutineContext.INSTANCE, th);
                }
                i++;
                if (i >= 16 && this.f25322a.isDispatchNeeded(this)) {
                    this.f25322a.dispatch(this, this);
                    return;
                }
            }
        }
    }
}
