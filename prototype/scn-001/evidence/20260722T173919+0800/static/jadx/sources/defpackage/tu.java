package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes5.dex */
public final class tu extends m00 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f26586c = AtomicIntegerFieldUpdater.newUpdater(tu.class, "_resumed");
    private volatile /* synthetic */ int _resumed;

    public tu(o40<?> o40Var, Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + o40Var + " was cancelled normally");
        }
        super(th, z);
        this._resumed = 0;
    }

    public final boolean c() {
        return f26586c.compareAndSet(this, 0, 1);
    }
}
