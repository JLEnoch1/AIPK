package defpackage;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import defpackage.ft4;
import defpackage.ww4;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class n35 implements ww4, IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f24478a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ww4.a f24479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w35 f24480c;
    public a55 d;

    public n35(ww4.a aVar) {
        this.f24479b = aVar;
    }

    public void a() {
        Log.i("PushConnectionClient", "enter unbind");
        a55 a55Var = this.d;
        if (a55Var != null) {
            try {
                Log.i("AIDLSrvConnection", "trying to unbind service.");
                vg5.f27100c.a().unbindService(a55Var);
            } catch (Exception e) {
                Log.e("AIDLSrvConnection", "on unBind service exception:" + e.getMessage());
            }
            this.d = null;
        }
    }

    public final void b(int i) {
        Log.i("PushConnectionClient", "notifyFailed result: " + i);
        c(null);
        this.f24478a.set(1);
        ww4.a aVar = this.f24479b;
        if (aVar != null) {
            ((ft4.a) aVar).b(i);
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        Log.i("PushConnectionClient", "binder died.");
        c(null);
        b(8002002);
    }

    public final synchronized void c(w35 w35Var) {
        w35 w35Var2 = this.f24480c;
        if (w35Var2 != null) {
            w35Var2.asBinder().unlinkToDeath(this, 0);
        }
        if (w35Var != null) {
            try {
                w35Var.asBinder().linkToDeath(this, 0);
            } catch (RemoteException unused) {
                Log.e("PushConnectionClient", "link to death fail.");
            }
            this.f24480c = w35Var;
        } else {
            this.f24480c = w35Var;
        }
    }
}
