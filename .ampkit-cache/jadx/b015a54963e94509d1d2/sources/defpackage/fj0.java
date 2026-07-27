package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.b;

/* JADX INFO: loaded from: classes5.dex */
public final class fj0<T> extends yc3<T> {
    private static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(fj0.class, "_decision");
    private volatile /* synthetic */ int _decision;

    public fj0(CoroutineContext coroutineContext, o40<? super T> o40Var) {
        super(coroutineContext, o40Var);
        this._decision = 0;
    }

    private final boolean L0() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!d.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean M0() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!d.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // defpackage.yc3, defpackage.iq1
    protected void C(Object obj) {
        F0(obj);
    }

    @Override // defpackage.yc3, defpackage.s
    protected void F0(Object obj) {
        if (L0()) {
            return;
        }
        ej0.c(IntrinsicsKt__IntrinsicsJvmKt.c(this.f28376c), p00.a(obj, this.f28376c), null, 2, null);
    }

    public final Object K0() {
        if (M0()) {
            return b.d();
        }
        Object objH = jq1.h(a0());
        if (objH instanceof m00) {
            throw ((m00) objH).f24064a;
        }
        return objH;
    }
}
