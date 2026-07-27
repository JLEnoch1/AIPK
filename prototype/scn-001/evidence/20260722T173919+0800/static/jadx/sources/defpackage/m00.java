package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes5.dex */
public class m00 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f24063b = AtomicIntegerFieldUpdater.newUpdater(m00.class, "_handled");
    private volatile /* synthetic */ int _handled;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f24064a;

    public m00(Throwable th, boolean z) {
        this.f24064a = th;
        this._handled = z ? 1 : 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean a() {
        return this._handled;
    }

    public final boolean b() {
        return f24063b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return n90.a(this) + '[' + this.f24064a + ']';
    }

    public /* synthetic */ m00(Throwable th, boolean z, int i, ce0 ce0Var) {
        this(th, (i & 2) != 0 ? false : z);
    }
}
