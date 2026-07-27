package defpackage;

import defpackage.e0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.greenrobot.greendao.a;

/* JADX INFO: loaded from: classes4.dex */
abstract class f0<T, Q extends e0<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f20654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a<T, ?> f20655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String[] f20656c;
    final Map<Long, WeakReference<Q>> d = new HashMap();

    f0(a<T, ?> aVar, String str, String[] strArr) {
        this.f20655b = aVar;
        this.f20654a = str;
        this.f20656c = strArr;
    }

    protected abstract Q a();

    Q b() {
        Q q;
        long id = Thread.currentThread().getId();
        synchronized (this.d) {
            WeakReference<Q> weakReference = this.d.get(Long.valueOf(id));
            q = weakReference != null ? weakReference.get() : null;
            if (q == null) {
                d();
                q = (Q) a();
                this.d.put(Long.valueOf(id), new WeakReference<>(q));
            } else {
                String[] strArr = this.f20656c;
                System.arraycopy(strArr, 0, q.d, 0, strArr.length);
            }
        }
        return q;
    }

    Q c(Q q) {
        if (Thread.currentThread() != q.e) {
            return (Q) b();
        }
        String[] strArr = this.f20656c;
        System.arraycopy(strArr, 0, q.d, 0, strArr.length);
        return q;
    }

    void d() {
        synchronized (this.d) {
            Iterator<Map.Entry<Long, WeakReference<Q>>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().get() == null) {
                    it.remove();
                }
            }
        }
    }
}
