package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class h55 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExecutorService f21748a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Handler f21749b = new Handler(Looper.getMainLooper());

    public static void a(Runnable runnable) {
        f21748a.execute(runnable);
    }

    public static void b(Runnable runnable) {
        f21749b.post(runnable);
    }
}
