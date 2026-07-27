package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class cj5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2511c;
    public Exception d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2509a = new Object();
    public List<n95<Object>> e = new ArrayList();

    public final cj5 a(n95 n95Var) {
        synchronized (this.f2509a) {
            if (this.f2510b) {
                n95Var.a(this);
            } else {
                this.e.add(n95Var);
            }
        }
        return this;
    }

    public final void b() {
        synchronized (this.f2509a) {
            Iterator<n95<Object>> it = this.e.iterator();
            while (it.hasNext()) {
                try {
                    it.next().a(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.e = null;
        }
    }

    public final Object c() {
        Object obj;
        synchronized (this.f2509a) {
            if (this.d != null) {
                throw new RuntimeException(this.d);
            }
            obj = this.f2511c;
        }
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        boolean z;
        synchronized (this.f2509a) {
            if (this.f2510b) {
                synchronized (this.f2509a) {
                }
                z = this.d == null;
            }
        }
        return z;
    }
}
