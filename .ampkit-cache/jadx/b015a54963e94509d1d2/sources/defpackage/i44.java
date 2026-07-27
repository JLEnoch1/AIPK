package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class i44 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pj f22098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zp0 f22099c;
    private final qg4 d;
    private final Executor e;
    private final tr3 f;
    private final ox g;

    @Inject
    public i44(Context context, pj pjVar, zp0 zp0Var, qg4 qg4Var, Executor executor, tr3 tr3Var, ox oxVar) {
        this.f22097a = context;
        this.f22098b = pjVar;
        this.f22099c = zp0Var;
        this.d = qg4Var;
        this.e = executor;
        this.f = tr3Var;
        this.g = oxVar;
    }

    static /* synthetic */ Object c(i44 i44Var, BackendResponse backendResponse, Iterable iterable, k04 k04Var, int i) {
        if (backendResponse.c() == BackendResponse.Status.TRANSIENT_ERROR) {
            i44Var.f22099c.K(iterable);
            i44Var.d.a(k04Var, i + 1);
            return null;
        }
        i44Var.f22099c.e(iterable);
        if (backendResponse.c() == BackendResponse.Status.OK) {
            i44Var.f22099c.D0(k04Var, i44Var.g.getTime() + backendResponse.b());
        }
        if (!i44Var.f22099c.C(k04Var)) {
            return null;
        }
        i44Var.d.b(k04Var, 1, true);
        return null;
    }

    static /* synthetic */ Object d(i44 i44Var, k04 k04Var, int i) {
        i44Var.d.a(k04Var, i + 1);
        return null;
    }

    static /* synthetic */ void e(i44 i44Var, k04 k04Var, int i, Runnable runnable) {
        try {
            try {
                tr3 tr3Var = i44Var.f;
                zp0 zp0Var = i44Var.f22099c;
                zp0Var.getClass();
                tr3Var.b(g44.a(zp0Var));
                if (i44Var.a()) {
                    i44Var.f(k04Var, i);
                } else {
                    i44Var.f.b(h44.a(i44Var, k04Var, i));
                }
            } catch (SynchronizationException unused) {
                i44Var.d.a(k04Var, i + 1);
            }
        } finally {
            runnable.run();
        }
    }

    boolean a() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f22097a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    void f(k04 k04Var, int i) {
        BackendResponse backendResponseB;
        j04 j04Var = this.f22098b.get(k04Var.b());
        Iterable iterable = (Iterable) this.f.b(e44.a(this, k04Var));
        if (iterable.iterator().hasNext()) {
            if (j04Var == null) {
                tz1.a("Uploader", "Unknown backend for %s, deleting event batch for it...", k04Var);
                backendResponseB = BackendResponse.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((rs2) it.next()).b());
                }
                backendResponseB = j04Var.b(qj.a().b(arrayList).c(k04Var.c()).a());
            }
            this.f.b(f44.a(this, backendResponseB, iterable, k04Var, i));
        }
    }

    public void g(k04 k04Var, int i, Runnable runnable) {
        this.e.execute(d44.a(this, k04Var, i, runnable));
    }
}
