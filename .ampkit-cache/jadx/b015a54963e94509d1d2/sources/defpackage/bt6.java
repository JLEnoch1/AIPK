package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class bt6 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f2261a = new wp5(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        this.f2261a.post(runnable);
    }
}
