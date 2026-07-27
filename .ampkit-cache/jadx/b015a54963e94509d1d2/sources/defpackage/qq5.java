package defpackage;

import androidx.annotation.NonNull;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes3.dex */
final class qq5<T> implements vq5<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f25674a = new CountDownLatch(1);

    /* synthetic */ qq5(kq5 kq5Var) {
    }

    public final void a() throws InterruptedException {
        this.f25674a.await();
    }

    @Override // defpackage.gm2
    public final void onCanceled() {
        this.f25674a.countDown();
    }

    @Override // defpackage.lm2
    public final void onFailure(@NonNull Exception exc) {
        this.f25674a.countDown();
    }

    @Override // defpackage.bn2
    public final void onSuccess(T t) {
        this.f25674a.countDown();
    }
}
