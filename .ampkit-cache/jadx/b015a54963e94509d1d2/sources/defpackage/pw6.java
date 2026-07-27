package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
final class pw6 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ts3 f25363a;

    /* synthetic */ pw6(ts3 ts3Var, jv6 jv6Var) {
        this.f25363a = ts3Var;
        mz2.n(((Thread) ts3Var.d.getAndSet(Thread.currentThread())) == null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f25363a.d.set(null);
        this.f25363a.d();
    }
}
