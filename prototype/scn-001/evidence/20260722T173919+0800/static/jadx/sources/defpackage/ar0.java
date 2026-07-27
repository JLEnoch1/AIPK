package defpackage;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class ar0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Executor f1898a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Executor f1899b = new b();

    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            o54.u(runnable);
        }
    }

    class b implements Executor {
        b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            runnable.run();
        }
    }

    public static Executor a() {
        return f1899b;
    }

    public static Executor b() {
        return f1898a;
    }
}
