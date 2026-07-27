package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class qj5 {
    public static final qj5 d = new qj5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Executor f25597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile ExecutorService f25598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f25599c = new Object();

    public static Executor a() {
        qj5 qj5Var = d;
        if (qj5Var.f25597a == null) {
            synchronized (qj5Var.f25599c) {
                if (qj5Var.f25597a == null) {
                    qj5Var.f25597a = new hb5(new Handler(Looper.getMainLooper()));
                }
            }
        }
        return qj5Var.f25597a;
    }

    public static Executor b() {
        qj5 qj5Var = d;
        if (qj5Var.f25598b == null) {
            synchronized (qj5Var.f25599c) {
                if (qj5Var.f25598b == null) {
                    qj5Var.f25598b = qj5Var.c();
                }
            }
        }
        return qj5Var.f25598b;
    }

    public static ExecutorService d() {
        return d.c();
    }

    public final ExecutorService c() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 10, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
