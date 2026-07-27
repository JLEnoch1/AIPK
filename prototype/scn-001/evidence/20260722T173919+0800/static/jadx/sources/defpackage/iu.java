package defpackage;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes5.dex */
final class iu extends ju {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future<?> f22863a;

    public iu(Future<?> future) {
        this.f22863a = future;
    }

    @Override // defpackage.ku
    public void a(Throwable th) {
        if (th != null) {
            this.f22863a.cancel(false);
        }
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
        a(th);
        return k34.f23233a;
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.f22863a + ']';
    }
}
