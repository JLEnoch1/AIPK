package defpackage;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes5.dex */
final class yj0 implements zj0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future<?> f28428a;

    public yj0(Future<?> future) {
        this.f28428a = future;
    }

    @Override // defpackage.zj0
    public void dispose() {
        this.f28428a.cancel(false);
    }

    public String toString() {
        return "DisposableFutureHandle[" + this.f28428a + ']';
    }
}
