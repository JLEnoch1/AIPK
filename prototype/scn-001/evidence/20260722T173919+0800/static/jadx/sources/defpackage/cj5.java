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
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f2509a
            monitor-enter(r0)
            boolean r1 = r3.f2510b     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L14
            java.lang.Object r1 = r3.f2509a     // Catch: java.lang.Throwable -> L17
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L11
            java.lang.Exception r1 = r3.d     // Catch: java.lang.Throwable -> L17
            if (r1 != 0) goto L14
            r1 = 1
            goto L15
        L11:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L11
            throw r2     // Catch: java.lang.Throwable -> L17
        L14:
            r1 = 0
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            return r1
        L17:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj5.d():boolean");
    }
}
