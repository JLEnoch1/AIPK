package kotlinx.coroutines;

import defpackage.o40;
import defpackage.yc3;

/* JADX INFO: loaded from: classes5.dex */
final class d<U, T extends U> extends yc3<T> implements Runnable {
    public final long d;

    public d(long j, o40<? super U> o40Var) {
        super(o40Var.getContext(), o40Var);
        this.d = j;
    }

    @Override // defpackage.s, defpackage.iq1
    public String k0() {
        return super.k0() + "(timeMillis=" + this.d + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        G(TimeoutKt.a(this.d, this));
    }
}
