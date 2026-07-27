package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public class e34 extends qc1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static e34 f20368b;

    private e34() {
        super(new Handler(Looper.getMainLooper()));
    }

    public static e34 g() {
        if (f20368b == null) {
            f20368b = new e34();
        }
        return f20368b;
    }

    @Override // defpackage.qc1, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (a()) {
            runnable.run();
        } else {
            super.execute(runnable);
        }
    }
}
