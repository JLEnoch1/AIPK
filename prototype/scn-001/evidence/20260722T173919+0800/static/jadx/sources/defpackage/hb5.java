package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class hb5 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f21823a;

    public hb5(Handler handler) {
        this.f21823a = handler;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f21823a.post(runnable);
    }
}
