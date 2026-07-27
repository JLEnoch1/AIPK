package anet.channel.thread;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class a extends ThreadPoolExecutor {
    public a(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected <T> RunnableFuture<T> newTaskFor(Runnable runnable, T t) {
        return new C0018a(runnable, t);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected <T> RunnableFuture<T> newTaskFor(Callable<T> callable) {
        return new C0018a(callable);
    }

    /* JADX INFO: renamed from: anet.channel.thread.a$a, reason: collision with other inner class name */
    class C0018a<V> extends FutureTask<V> implements Comparable<C0018a<V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f1746b;

        public C0018a(Callable<V> callable) {
            super(callable);
            this.f1746b = callable;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C0018a<V> c0018a) {
            if (this == c0018a) {
                return 0;
            }
            if (c0018a == null) {
                return -1;
            }
            Object obj = this.f1746b;
            if (obj != null && c0018a.f1746b != null && obj.getClass().equals(c0018a.f1746b.getClass())) {
                Object obj2 = this.f1746b;
                if (obj2 instanceof Comparable) {
                    return ((Comparable) obj2).compareTo(c0018a.f1746b);
                }
            }
            return 0;
        }

        public C0018a(Runnable runnable, V v) {
            super(runnable, v);
            this.f1746b = runnable;
        }
    }
}
