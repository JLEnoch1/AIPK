package defpackage;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;

/* JADX INFO: loaded from: classes5.dex */
public final class tj implements se1, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f26512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lf1 f26513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f26514c = 0;

    public tj(SentryOptions sentryOptions, lf1 lf1Var) {
        this.f26512a = sentryOptions;
        this.f26513b = lf1Var;
    }

    private boolean c() {
        return this.f26513b.k();
    }

    private void d(int i) {
        gg1 executorService = this.f26512a.getExecutorService();
        if (executorService.isClosed()) {
            return;
        }
        executorService.b(this, i);
    }

    @Override // defpackage.se1
    public int a() {
        return this.f26514c;
    }

    void b() {
        if (c()) {
            if (this.f26514c > 0) {
                this.f26512a.getLogger().c(SentryLevel.DEBUG, "Health check positive, reverting to normal sampling.", new Object[0]);
            }
            this.f26514c = 0;
        } else {
            int i = this.f26514c;
            if (i < 10) {
                this.f26514c = i + 1;
                this.f26512a.getLogger().c(SentryLevel.DEBUG, "Health check negative, downsampling with a factor of %d", Integer.valueOf(this.f26514c));
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        b();
        d(10000);
    }

    @Override // defpackage.se1
    public void start() {
        d(500);
    }
}
