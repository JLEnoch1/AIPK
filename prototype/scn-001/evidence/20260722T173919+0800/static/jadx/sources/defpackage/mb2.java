package defpackage;

import freemarker.template.l;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class mb2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f24154a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<Object, a> f24155b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ReferenceQueue<l> f24156c = null;

    private static final class a extends SoftReference<l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24157a;

        a(l lVar, Object obj, ReferenceQueue<l> referenceQueue) {
            super(lVar, referenceQueue);
            this.f24157a = obj;
        }

        l a() {
            return get();
        }
    }

    protected mb2() {
    }

    private final l e(Object obj) {
        a aVar;
        synchronized (this.f24155b) {
            aVar = this.f24155b.get(obj);
        }
        if (aVar != null) {
            return aVar.a();
        }
        return null;
    }

    private final void f(l lVar, Object obj) {
        synchronized (this.f24155b) {
            while (true) {
                a aVar = (a) this.f24156c.poll();
                if (aVar == null) {
                    this.f24155b.put(obj, new a(lVar, obj, this.f24156c));
                } else {
                    this.f24155b.remove(aVar.f24157a);
                }
            }
        }
    }

    public void a() {
        Map<Object, a> map = this.f24155b;
        if (map != null) {
            synchronized (map) {
                this.f24155b.clear();
            }
        }
    }

    protected abstract l b(Object obj);

    public l c(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj instanceof cu3) {
            return ((cu3) obj).a();
        }
        if (!this.f24154a || !d(obj)) {
            return b(obj);
        }
        l lVarE = e(obj);
        if (lVarE != null) {
            return lVarE;
        }
        l lVarB = b(obj);
        f(lVarB, obj);
        return lVarB;
    }

    protected abstract boolean d(Object obj);

    public synchronized void g(boolean z) {
        this.f24154a = z;
        if (z) {
            this.f24155b = new IdentityHashMap();
            this.f24156c = new ReferenceQueue<>();
        } else {
            this.f24155b = null;
            this.f24156c = null;
        }
    }
}
