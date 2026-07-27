package defpackage;

import android.content.Context;
import android.os.Looper;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.hihonor.push.sdk.l;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public class vg5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final vg5 f27100c = new vg5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gk5 f27101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public dh5 f27102b;

    public vg5() {
        qj5.b();
        qj5.a();
        Executor executorB = qj5.b();
        Executor executorA = qj5.a();
        gk5 gk5Var = new gk5();
        gk5Var.f21595a = executorB;
        gk5Var.f21596b = executorA;
        this.f27101a = gk5Var;
    }

    public static Object b(vg5 vg5Var, cj5 cj5Var) throws ExecutionException, TimeoutException {
        boolean z;
        Exception exc;
        vg5Var.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("await must not be called on the UI thread");
        }
        synchronized (cj5Var.f2509a) {
            z = cj5Var.f2510b;
        }
        if (!z) {
            yg5 yg5Var = new yg5();
            cj5Var.a(new nf5(yg5Var));
            if (!yg5Var.f28410a.await(ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT, timeUnit)) {
                throw new TimeoutException("Timed out waiting for Task");
            }
        }
        if (cj5Var.d()) {
            return cj5Var.c();
        }
        synchronized (cj5Var.f2509a) {
            exc = cj5Var.d;
        }
        throw new ExecutionException(exc);
    }

    public Context a() {
        dh5 dh5Var;
        synchronized (f27100c) {
            dh5Var = this.f27102b;
            if (dh5Var == null) {
                qa5.a("verifySdkInitialized sdk not initialized");
                throw new RuntimeException(l.ERROR_NOT_INITIALIZED.a());
            }
        }
        return dh5Var.f20176a;
    }

    public boolean c(Context context) {
        if (context == null) {
            throw new NullPointerException("context must not be null.");
        }
        vn4 vn4VarO = i55.o(context);
        l lVar = l.SUCCESS;
        return i55.a(context, vn4VarO) == 0;
    }
}
