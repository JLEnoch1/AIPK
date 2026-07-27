package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.annotation.BinderThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class rn5 extends fn5 implements c.a, c.b {
    private static final a.AbstractC0442a h = zn5.f28748c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f25963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.AbstractC0442a f25964c;
    private final Set d;
    private final mx e;
    private fo5 f;
    private qn5 g;

    @WorkerThread
    public rn5(Context context, Handler handler, @NonNull mx mxVar) {
        a.AbstractC0442a abstractC0442a = h;
        this.f25962a = context;
        this.f25963b = handler;
        this.e = (mx) mz2.l(mxVar, "ClientSettings must not be null");
        this.d = mxVar.e();
        this.f25964c = abstractC0442a;
    }

    static /* bridge */ /* synthetic */ void f(rn5 rn5Var, zak zakVar) {
        ConnectionResult connectionResultQ = zakVar.q();
        if (connectionResultQ.E()) {
            zav zavVar = (zav) mz2.k(zakVar.w());
            ConnectionResult connectionResultQ2 = zavVar.q();
            if (!connectionResultQ2.E()) {
                String strValueOf = String.valueOf(connectionResultQ2);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                rn5Var.g.c(connectionResultQ2);
                rn5Var.f.disconnect();
                return;
            }
            rn5Var.g.b(zavVar.w(), rn5Var.d);
        } else {
            rn5Var.g.c(connectionResultQ);
        }
        rn5Var.f.disconnect();
    }

    @Override // defpackage.j20
    @WorkerThread
    public final void a(@Nullable Bundle bundle) {
        this.f.b(this);
    }

    @Override // defpackage.jm2
    @WorkerThread
    public final void b(@NonNull ConnectionResult connectionResult) {
        this.g.c(connectionResult);
    }

    @Override // defpackage.go5
    @BinderThread
    public final void g(zak zakVar) {
        this.f25963b.post(new pn5(this, zakVar));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.common.api.a$f, fo5] */
    @WorkerThread
    public final void i(qn5 qn5Var) {
        fo5 fo5Var = this.f;
        if (fo5Var != null) {
            fo5Var.disconnect();
        }
        this.e.i(Integer.valueOf(System.identityHashCode(this)));
        a.AbstractC0442a abstractC0442a = this.f25964c;
        Context context = this.f25962a;
        Handler handler = this.f25963b;
        mx mxVar = this.e;
        this.f = abstractC0442a.b(context, handler.getLooper(), mxVar, mxVar.f(), this, this);
        this.g = qn5Var;
        Set set = this.d;
        if (set == null || set.isEmpty()) {
            this.f25963b.post(new on5(this));
        } else {
            this.f.g();
        }
    }

    public final void k() {
        fo5 fo5Var = this.f;
        if (fo5Var != null) {
            fo5Var.disconnect();
        }
    }

    @Override // defpackage.j20
    @WorkerThread
    public final void onConnectionSuspended(int i) {
        this.g.d(i);
    }
}
