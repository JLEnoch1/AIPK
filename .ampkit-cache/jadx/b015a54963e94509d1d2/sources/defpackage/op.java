package defpackage;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
final class op {
    private static final op d = new op();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f24886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f24887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f24888c;

    private static class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ThreadLocal<Integer> f24889a;

        private b() {
            this.f24889a = new ThreadLocal<>();
        }

        private int a() {
            Integer num = this.f24889a.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() - 1;
            if (iIntValue == 0) {
                this.f24889a.remove();
            } else {
                this.f24889a.set(Integer.valueOf(iIntValue));
            }
            return iIntValue;
        }

        private int b() {
            Integer num = this.f24889a.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() + 1;
            this.f24889a.set(Integer.valueOf(iIntValue));
            return iIntValue;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                if (b() <= 15) {
                    runnable.run();
                } else {
                    op.a().execute(runnable);
                }
            } finally {
                a();
            }
        }
    }

    private op() {
        this.f24886a = !c() ? Executors.newCachedThreadPool() : f8.b();
        this.f24887b = Executors.newSingleThreadScheduledExecutor();
        this.f24888c = new b();
    }

    public static ExecutorService a() {
        return d.f24886a;
    }

    static Executor b() {
        return d.f24888c;
    }

    private static boolean c() {
        String property = System.getProperty("java.runtime.name");
        if (property == null) {
            return false;
        }
        return property.toLowerCase(Locale.US).contains("android");
    }
}
