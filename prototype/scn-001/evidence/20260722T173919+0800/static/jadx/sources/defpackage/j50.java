package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class j50<K, V> implements t62<K, V>, b72 {
    static final long i = TimeUnit.MINUTES.toMillis(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy
    final i50<K, d<K, V>> f22942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy
    final i50<K, d<K, V>> f22943b;
    private final e64<V> d;
    private final c e;
    private final er3<u62> f;

    @GuardedBy
    protected u62 g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy
    final Map<Bitmap, Object> f22944c = new WeakHashMap();

    @GuardedBy
    private long h = SystemClock.uptimeMillis();

    class a implements e64<d<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e64 f22945a;

        a(e64 e64Var) {
            this.f22945a = e64Var;
        }

        @Override // defpackage.e64
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(d<K, V> dVar) {
            return this.f22945a.a(dVar.f22950b.A());
        }
    }

    class b implements p73<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f22947a;

        b(d dVar) {
            this.f22947a = dVar;
        }

        @Override // defpackage.p73
        public void release(V v) {
            j50.this.t(this.f22947a);
        }
    }

    public interface c {
    }

    static class d<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f22949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final yx<V> f22950b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22951c = 0;
        public boolean d = false;

        private d(K k, yx<V> yxVar, @Nullable e<K> eVar) {
            this.f22949a = (K) kz2.g(k);
            this.f22950b = (yx) kz2.g(yx.r(yxVar));
        }

        static <K, V> d<K, V> a(K k, yx<V> yxVar, @Nullable e<K> eVar) {
            return new d<>(k, yxVar, eVar);
        }
    }

    public interface e<K> {
    }

    public j50(e64<V> e64Var, c cVar, er3<u62> er3Var) {
        this.d = e64Var;
        this.f22942a = new i50<>(v(e64Var));
        this.f22943b = new i50<>(v(e64Var));
        this.e = cVar;
        this.f = er3Var;
        this.g = er3Var.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized boolean d(V r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            e64<V> r0 = r3.d     // Catch: java.lang.Throwable -> L28
            int r4 = r0.a(r4)     // Catch: java.lang.Throwable -> L28
            u62 r0 = r3.g     // Catch: java.lang.Throwable -> L28
            int r0 = r0.e     // Catch: java.lang.Throwable -> L28
            if (r4 > r0) goto L25
            int r0 = r3.f()     // Catch: java.lang.Throwable -> L28
            u62 r1 = r3.g     // Catch: java.lang.Throwable -> L28
            int r1 = r1.f26717b     // Catch: java.lang.Throwable -> L28
            r2 = 1
            int r1 = r1 - r2
            if (r0 > r1) goto L25
            int r0 = r3.g()     // Catch: java.lang.Throwable -> L28
            u62 r1 = r3.g     // Catch: java.lang.Throwable -> L28
            int r1 = r1.f26716a     // Catch: java.lang.Throwable -> L28
            int r1 = r1 - r4
            if (r0 > r1) goto L25
            goto L26
        L25:
            r2 = 0
        L26:
            monitor-exit(r3)
            return r2
        L28:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j50.d(java.lang.Object):boolean");
    }

    private synchronized void e(d<K, V> dVar) {
        kz2.g(dVar);
        kz2.i(dVar.f22951c > 0);
        dVar.f22951c--;
    }

    private synchronized void h(d<K, V> dVar) {
        kz2.g(dVar);
        kz2.i(!dVar.d);
        dVar.f22951c++;
    }

    private synchronized void i(d<K, V> dVar) {
        kz2.g(dVar);
        kz2.i(!dVar.d);
        dVar.d = true;
    }

    private synchronized void j(@Nullable ArrayList<d<K, V>> arrayList) {
        if (arrayList != null) {
            Iterator<d<K, V>> it = arrayList.iterator();
            while (it.hasNext()) {
                i(it.next());
            }
        }
    }

    private synchronized boolean k(d<K, V> dVar) {
        if (dVar.d || dVar.f22951c != 0) {
            return false;
        }
        this.f22942a.f(dVar.f22949a, dVar);
        return true;
    }

    private void l(@Nullable ArrayList<d<K, V>> arrayList) {
        if (arrayList != null) {
            Iterator<d<K, V>> it = arrayList.iterator();
            while (it.hasNext()) {
                yx.w(s(it.next()));
            }
        }
    }

    private void m() {
        ArrayList<d<K, V>> arrayListU;
        synchronized (this) {
            u62 u62Var = this.g;
            int iMin = Math.min(u62Var.d, u62Var.f26717b - f());
            u62 u62Var2 = this.g;
            arrayListU = u(iMin, Math.min(u62Var2.f26718c, u62Var2.f26716a - g()));
            j(arrayListU);
        }
        l(arrayListU);
        p(arrayListU);
    }

    private static <K, V> void n(@Nullable d<K, V> dVar) {
    }

    private static <K, V> void o(@Nullable d<K, V> dVar) {
    }

    private void p(@Nullable ArrayList<d<K, V>> arrayList) {
        if (arrayList != null) {
            Iterator<d<K, V>> it = arrayList.iterator();
            while (it.hasNext()) {
                o(it.next());
            }
        }
    }

    private synchronized void q() {
        if (this.h + i > SystemClock.uptimeMillis()) {
            return;
        }
        this.h = SystemClock.uptimeMillis();
        this.g = this.f.get();
    }

    private synchronized yx<V> r(d<K, V> dVar) {
        h(dVar);
        return yx.I(dVar.f22950b.A(), new b(dVar));
    }

    @Nullable
    private synchronized yx<V> s(d<K, V> dVar) {
        kz2.g(dVar);
        return (dVar.d && dVar.f22951c == 0) ? dVar.f22950b : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(d<K, V> dVar) {
        boolean zK;
        yx<V> yxVarS;
        kz2.g(dVar);
        synchronized (this) {
            e(dVar);
            zK = k(dVar);
            yxVarS = s(dVar);
        }
        yx.w(yxVarS);
        if (!zK) {
            dVar = null;
        }
        n(dVar);
        q();
        m();
    }

    @Nullable
    private synchronized ArrayList<d<K, V>> u(int i2, int i3) {
        int iMax = Math.max(i2, 0);
        int iMax2 = Math.max(i3, 0);
        if (this.f22942a.b() <= iMax && this.f22942a.d() <= iMax2) {
            return null;
        }
        ArrayList<d<K, V>> arrayList = new ArrayList<>();
        while (true) {
            if (this.f22942a.b() <= iMax && this.f22942a.d() <= iMax2) {
                return arrayList;
            }
            K kC = this.f22942a.c();
            this.f22942a.g(kC);
            arrayList.add(this.f22943b.g(kC));
        }
    }

    private e64<d<K, V>> v(e64<V> e64Var) {
        return new a(e64Var);
    }

    @Override // defpackage.t62
    public yx<V> a(K k, yx<V> yxVar) {
        return c(k, yxVar, null);
    }

    public yx<V> c(K k, yx<V> yxVar, e<K> eVar) {
        d<K, V> dVarG;
        yx<V> yxVarR;
        yx<V> yxVarS;
        kz2.g(k);
        kz2.g(yxVar);
        q();
        synchronized (this) {
            dVarG = this.f22942a.g(k);
            d<K, V> dVarG2 = this.f22943b.g(k);
            yxVarR = null;
            if (dVarG2 != null) {
                i(dVarG2);
                yxVarS = s(dVarG2);
            } else {
                yxVarS = null;
            }
            if (d(yxVar.A())) {
                d<K, V> dVarA = d.a(k, yxVar, eVar);
                this.f22943b.f(k, dVarA);
                yxVarR = r(dVarA);
            }
        }
        yx.w(yxVarS);
        o(dVarG);
        m();
        return yxVarR;
    }

    public synchronized int f() {
        return this.f22943b.b() - this.f22942a.b();
    }

    public synchronized int g() {
        return this.f22943b.d() - this.f22942a.d();
    }

    @Override // defpackage.t62
    @Nullable
    public yx<V> get(K k) {
        d<K, V> dVarG;
        yx<V> yxVarR;
        kz2.g(k);
        synchronized (this) {
            dVarG = this.f22942a.g(k);
            d<K, V> dVarA = this.f22943b.a(k);
            yxVarR = dVarA != null ? r(dVarA) : null;
        }
        o(dVarG);
        q();
        m();
        return yxVarR;
    }
}
