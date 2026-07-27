package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class pc1 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f25210a;

    public pc1(@NonNull Looper looper) {
        this.f25210a = new n86(looper);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        this.f25210a.post(runnable);
    }
}
