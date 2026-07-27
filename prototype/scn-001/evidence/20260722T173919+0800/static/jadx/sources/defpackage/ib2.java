package defpackage;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class ib2 extends ys5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f22156b = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadPoolExecutor f22157a;

    public ib2() {
        final ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: sa6
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(final Runnable runnable) {
                return threadFactoryDefaultThreadFactory.newThread(new Runnable() { // from class: xc6
                    @Override // java.lang.Runnable
                    public final void run() {
                        ib2.d(runnable);
                    }
                });
            }
        });
        this.f22157a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    static /* synthetic */ void d(Runnable runnable) {
        f22156b.set(new ArrayDeque());
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Deque deque, Runnable runnable) {
        mz2.k(deque);
        deque.add(runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
                runnable = (Runnable) deque.peekFirst();
            } while (runnable != null);
        }
    }

    @Override // defpackage.rw6
    @NonNull
    protected final /* synthetic */ Object a() {
        return this.f22157a;
    }

    @Override // defpackage.ys5
    @NonNull
    protected final ExecutorService b() {
        return this.f22157a;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull final Runnable runnable) {
        Deque deque = (Deque) f22156b.get();
        if (deque == null || deque.size() > 1) {
            this.f22157a.execute(new Runnable() { // from class: r86
                @Override // java.lang.Runnable
                public final void run() {
                    ib2.e((Deque) ib2.f22156b.get(), runnable);
                }
            });
        } else {
            e(deque, runnable);
        }
    }
}
