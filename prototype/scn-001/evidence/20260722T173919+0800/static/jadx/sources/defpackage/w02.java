package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes5.dex */
public final class w02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f27261a;

    public w02(Looper looper) {
        pn1.f(looper, "looper");
        this.f27261a = new Handler(looper);
    }

    public final Handler a() {
        return this.f27261a;
    }

    public final void b(Runnable runnable) {
        pn1.f(runnable, "runnable");
        this.f27261a.post(runnable);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ w02(Looper looper, int i, ce0 ce0Var) {
        if ((i & 1) != 0) {
            looper = Looper.getMainLooper();
            pn1.e(looper, "getMainLooper()");
        }
        this(looper);
    }
}
