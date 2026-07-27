package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
class hb3 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f21819a;

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f21820a;

        a(Runnable runnable) {
            this.f21820a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f21820a.run();
            } catch (Exception e) {
                tz1.c("Executor", "Background execution failure.", e);
            }
        }
    }

    hb3(Executor executor) {
        this.f21819a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f21819a.execute(new a(runnable));
    }
}
