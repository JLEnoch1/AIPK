package defpackage;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class x63 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<n63> f27659a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<n63> f27660b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27661c;

    public boolean a(@Nullable n63 n63Var) {
        boolean z = true;
        if (n63Var == null) {
            return true;
        }
        boolean zRemove = this.f27659a.remove(n63Var);
        if (!this.f27660b.remove(n63Var) && !zRemove) {
            z = false;
        }
        if (z) {
            n63Var.clear();
        }
        return z;
    }

    public void b() {
        Iterator it = o54.j(this.f27659a).iterator();
        while (it.hasNext()) {
            a((n63) it.next());
        }
        this.f27660b.clear();
    }

    public void c() {
        this.f27661c = true;
        for (n63 n63Var : o54.j(this.f27659a)) {
            if (n63Var.isRunning() || n63Var.g()) {
                n63Var.clear();
                this.f27660b.add(n63Var);
            }
        }
    }

    public void d() {
        this.f27661c = true;
        for (n63 n63Var : o54.j(this.f27659a)) {
            if (n63Var.isRunning()) {
                n63Var.pause();
                this.f27660b.add(n63Var);
            }
        }
    }

    public void e() {
        for (n63 n63Var : o54.j(this.f27659a)) {
            if (!n63Var.g() && !n63Var.e()) {
                n63Var.clear();
                if (this.f27661c) {
                    this.f27660b.add(n63Var);
                } else {
                    n63Var.j();
                }
            }
        }
    }

    public void f() {
        this.f27661c = false;
        for (n63 n63Var : o54.j(this.f27659a)) {
            if (!n63Var.g() && !n63Var.isRunning()) {
                n63Var.j();
            }
        }
        this.f27660b.clear();
    }

    public void g(@NonNull n63 n63Var) {
        this.f27659a.add(n63Var);
        if (!this.f27661c) {
            n63Var.j();
            return;
        }
        n63Var.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f27660b.add(n63Var);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f27659a.size() + ", isPaused=" + this.f27661c + "}";
    }
}
