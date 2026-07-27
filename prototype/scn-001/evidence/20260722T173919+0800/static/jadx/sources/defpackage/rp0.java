package defpackage;

import androidx.core.location.LocationRequestCompat;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public abstract class rp0 extends CoroutineDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f25971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f25972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ff<gj0<?>> f25973c;

    public static /* synthetic */ void M(rp0 rp0Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        rp0Var.J(z);
    }

    private final long P(boolean z) {
        return z ? 4294967296L : 1L;
    }

    public static /* synthetic */ void V(rp0 rp0Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        rp0Var.U(z);
    }

    public final void J(boolean z) {
        long jP = this.f25971a - P(z);
        this.f25971a = jP;
        if (jP <= 0 && this.f25972b) {
            shutdown();
        }
    }

    public final void S(gj0<?> gj0Var) {
        ff<gj0<?>> ffVar = this.f25973c;
        if (ffVar == null) {
            ffVar = new ff<>();
            this.f25973c = ffVar;
        }
        ffVar.a(gj0Var);
    }

    protected long T() {
        ff<gj0<?>> ffVar = this.f25973c;
        if (ffVar == null || ffVar.c()) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        return 0L;
    }

    public final void U(boolean z) {
        this.f25971a += P(z);
        if (z) {
            return;
        }
        this.f25972b = true;
    }

    public final boolean b0() {
        return this.f25971a >= P(true);
    }

    public final boolean k0() {
        ff<gj0<?>> ffVar = this.f25973c;
        if (ffVar != null) {
            return ffVar.c();
        }
        return true;
    }

    public long l0() {
        if (o0()) {
            return 0L;
        }
        return LocationRequestCompat.PASSIVE_INTERVAL;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final CoroutineDispatcher limitedParallelism(int i) {
        qu1.a(i);
        return this;
    }

    public final boolean o0() {
        gj0<?> gj0VarD;
        ff<gj0<?>> ffVar = this.f25973c;
        if (ffVar == null || (gj0VarD = ffVar.d()) == null) {
            return false;
        }
        gj0VarD.run();
        return true;
    }

    public boolean p0() {
        return false;
    }

    public void shutdown() {
    }
}
