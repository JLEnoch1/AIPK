package defpackage;

import io.sentry.SentryLevel;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public abstract class np implements ti0, b01 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f24619a = new CountDownLatch(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f24620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mf1 f24621c;

    public np(long j, mf1 mf1Var) {
        this.f24620b = j;
        this.f24621c = mf1Var;
    }

    @Override // defpackage.ti0
    public void d() {
        this.f24619a.countDown();
    }

    @Override // defpackage.b01
    public boolean g() {
        try {
            return this.f24619a.await(this.f24620b, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.f24621c.b(SentryLevel.ERROR, "Exception while awaiting for flush in BlockingFlushHint", e);
            return false;
        }
    }
}
