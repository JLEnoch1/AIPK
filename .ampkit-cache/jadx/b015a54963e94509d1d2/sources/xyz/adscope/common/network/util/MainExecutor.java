package xyz.adscope.common.network.util;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public class MainExecutor implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f28201a = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f28201a.post(runnable);
    }
}
