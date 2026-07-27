package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public class br0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f2223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f2224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f2225c;

    private static class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f2226a;

        private b() {
            this.f2226a = new Handler(Looper.getMainLooper());
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            this.f2226a.post(runnable);
        }
    }

    private br0(Executor executor, Executor executor2, Executor executor3) {
        this.f2223a = executor;
        this.f2224b = executor2;
        this.f2225c = executor3;
    }

    public Executor a() {
        return this.f2223a;
    }

    public br0() {
        this(Executors.newSingleThreadExecutor(), Executors.newFixedThreadPool(3), new b());
    }
}
