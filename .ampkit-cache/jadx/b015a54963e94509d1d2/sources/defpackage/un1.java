package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes5.dex */
final class un1 extends xp1 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(un1.class, "_invoked");
    private volatile /* synthetic */ int _invoked = 0;
    private final e31<Throwable, k34> e;

    /* JADX WARN: Multi-variable type inference failed */
    public un1(e31<? super Throwable, k34> e31Var) {
        this.e = e31Var;
    }

    @Override // defpackage.o00
    public void P(Throwable th) {
        if (f.compareAndSet(this, 0, 1)) {
            this.e.invoke(th);
        }
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
        P(th);
        return k34.f23233a;
    }
}
