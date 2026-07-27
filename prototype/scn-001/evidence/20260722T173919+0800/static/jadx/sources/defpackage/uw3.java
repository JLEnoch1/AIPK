package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.KotlinNothingValueException;

/* JADX INFO: loaded from: classes5.dex */
final class uw3 implements e31<Throwable, k34> {
    private static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(uw3.class, "_state");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wp1 f26915a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zj0 f26917c;
    private volatile /* synthetic */ int _state = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Thread f26916b = Thread.currentThread();

    public uw3(wp1 wp1Var) {
        this.f26915a = wp1Var;
    }

    private final Void b(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    public final void a() {
        while (true) {
            int i = this._state;
            if (i != 0) {
                if (i != 2) {
                    if (i == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        b(i);
                        throw new KotlinNothingValueException();
                    }
                }
            } else if (d.compareAndSet(this, i, 1)) {
                zj0 zj0Var = this.f26917c;
                if (zj0Var != null) {
                    zj0Var.dispose();
                    return;
                }
                return;
            }
        }
    }

    public void c(Throwable th) {
        int i;
        do {
            i = this._state;
            if (i != 0) {
                if (i == 1 || i == 2 || i == 3) {
                    return;
                }
                b(i);
                throw new KotlinNothingValueException();
            }
        } while (!d.compareAndSet(this, i, 2));
        this.f26916b.interrupt();
        this._state = 3;
    }

    public final void d() {
        int i;
        this.f26917c = this.f26915a.E(true, true, this);
        do {
            i = this._state;
            if (i != 0) {
                if (i == 2 || i == 3) {
                    return;
                }
                b(i);
                throw new KotlinNothingValueException();
            }
        } while (!d.compareAndSet(this, i, 0));
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
        c(th);
        return k34.f23233a;
    }
}
