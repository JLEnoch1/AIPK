package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ip3<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final AtomicInteger f22827a = new AtomicInteger(0);

    public void a() {
        if (this.f22827a.compareAndSet(0, 2)) {
            d();
        }
    }

    protected abstract void b(T t);

    protected abstract T c() throws Exception;

    protected abstract void d();

    protected abstract void e(Exception exc);

    protected abstract void f(T t);

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f22827a.compareAndSet(0, 1)) {
            try {
                T tC = c();
                this.f22827a.set(3);
                try {
                    f(tC);
                } finally {
                    b(tC);
                }
            } catch (Exception e) {
                this.f22827a.set(4);
                e(e);
            }
        }
    }
}
