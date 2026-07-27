package b0;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
abstract class g {

    private static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3010b;

        /* JADX INFO: renamed from: b0.g$a$a, reason: collision with other inner class name */
        private static class C0030a extends Thread {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f3011a;

            C0030a(Runnable runnable, String str, int i6) {
                super(runnable, str);
                this.f3011a = i6;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f3011a);
                super.run();
            }
        }

        a(String str, int i6) {
            this.f3009a = str;
            this.f3010b = i6;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0030a(runnable, this.f3009a, this.f3010b);
        }
    }

    private static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Callable f3012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d0.a f3013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f3014c;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d0.a f3015a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f3016b;

            a(d0.a aVar, Object obj) {
                this.f3015a = aVar;
                this.f3016b = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f3015a.a(this.f3016b);
            }
        }

        b(Handler handler, Callable callable, d0.a aVar) {
            this.f3012a = callable;
            this.f3013b = aVar;
            this.f3014c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object objCall;
            try {
                objCall = this.f3012a.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.f3014c.post(new a(this.f3013b, objCall));
        }
    }

    static ThreadPoolExecutor a(String str, int i6, int i7) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i7, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i6));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static void b(Executor executor, Callable callable, d0.a aVar) {
        executor.execute(new b(b0.b.a(), callable, aVar));
    }

    static Object c(ExecutorService executorService, Callable callable, int i6) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i6, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e6) {
            throw e6;
        } catch (ExecutionException e7) {
            throw new RuntimeException(e7);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
