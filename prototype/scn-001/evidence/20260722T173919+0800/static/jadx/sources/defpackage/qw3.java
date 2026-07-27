package defpackage;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class qw3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f25731a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Deque<Runnable> f25732b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f25733c;

    public qw3(Executor executor) {
        this.f25733c = (Executor) kz2.g(executor);
    }

    public synchronized void a(Runnable runnable) {
        if (this.f25731a) {
            this.f25732b.add(runnable);
        } else {
            this.f25733c.execute(runnable);
        }
    }

    public synchronized void b(Runnable runnable) {
        this.f25732b.remove(runnable);
    }
}
