package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.scheduling.CoroutineScheduler;

/* JADX INFO: loaded from: classes5.dex */
public class lc3 extends ExecutorCoroutineDispatcher {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23877c;
    private final long d;
    private final String e;
    private CoroutineScheduler f = J();

    public lc3(int i, int i2, long j, String str) {
        this.f23876b = i;
        this.f23877c = i2;
        this.d = j;
        this.e = str;
    }

    private final CoroutineScheduler J() {
        return new CoroutineScheduler(this.f23876b, this.f23877c, this.d, this.e);
    }

    public final void M(Runnable runnable, ps3 ps3Var, boolean z) {
        this.f.r(runnable, ps3Var, z);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        CoroutineScheduler.w(this.f, runnable, null, false, 6, null);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        CoroutineScheduler.w(this.f, runnable, null, true, 2, null);
    }
}
