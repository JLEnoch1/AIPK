package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
final class zx6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ hv6 f28811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Callable f28812b;

    zx6(hv6 hv6Var, Callable callable) {
        this.f28811a = hv6Var;
        this.f28812b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f28811a.q(this.f28812b.call());
        } catch (Exception e) {
            this.f28811a.p(e);
        } catch (Throwable th) {
            this.f28811a.p(new RuntimeException(th));
        }
    }
}
